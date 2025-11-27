package com.emprestar.service;

import com.emprestar.model.Emprestimo;
import com.emprestar.repository.EmprestimoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.emprestar.model.Equipamento;
import com.emprestar.model.Usuario;
import com.emprestar.repository.EquipamentoRepository;
import com.emprestar.repository.UsuarioRepository;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Service
public class EmprestimoService {
    @Autowired
    private EmprestimoRepository emprestimoRepository;
    @Autowired
    private EquipamentoRepository equipamentoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    private static final int DIAS_PADRAO_DEVOLUCAO = 7;

    public List<Emprestimo> listarPendentes() {
        return emprestimoRepository.findByStatus("ativo");
    }

    // Realiza empréstimo
    public Emprestimo realizarEmprestimo(Long idUsuario, Long idEquipamento, LocalDate dataPrevista) {
        Usuario usuario = usuarioRepository.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        Equipamento equipamento = equipamentoRepository.findById(idEquipamento).orElseThrow(() -> new RuntimeException("Equipamento não encontrado"));
        if (!usuario.getStatus().equals("liberado")) throw new RuntimeException("Usuário não está liberado");
        if (usuario.getLimiteEmprestimoUsuario() == null || usuario.getLimiteEmprestimoUsuario() <= 0) throw new RuntimeException("Limite de empréstimo insuficiente");
        if (equipamento.getQuantidadeDisponivel() == null || equipamento.getQuantidadeDisponivel() <= 0) throw new RuntimeException("Equipamento sem disponibilidade");

        // Atualiza quantidade e limite
        equipamento.setQuantidadeDisponivel(equipamento.getQuantidadeDisponivel() - 1); // Obs1
        usuario.setLimiteEmprestimoUsuario(usuario.getLimiteEmprestimoUsuario() - 1); // Obs3
        equipamentoRepository.save(equipamento);
        usuarioRepository.save(usuario);

    Emprestimo emprestimo = new Emprestimo();
    emprestimo.setUsuario(usuario);
    emprestimo.setEquipamento(equipamento);
    LocalDateTime dataEmprestimo = LocalDateTime.now();
    emprestimo.setDataEmprestimo(dataEmprestimo); // Obs7
    LocalDateTime prazoPrevisto = calcularPrazoPrevisto(dataPrevista, dataEmprestimo);
        emprestimo.setDataPrevistaDevolucao(prazoPrevisto);
        emprestimo.setStatus("ativo"); // Obs9
        return emprestimoRepository.save(emprestimo);
    }

    // Realiza devolução
    public Emprestimo devolverEmprestimo(Long idEmprestimo) {
        Emprestimo emprestimo = emprestimoRepository.findById(idEmprestimo)
            .orElseThrow(() -> new RuntimeException("Empréstimo não encontrado"));
        String statusAtual = emprestimo.getStatus();
        if (!"ativo".equals(statusAtual) && !"atrasado".equals(statusAtual)) {
            throw new RuntimeException("Empréstimo não está ativo");
        }
        emprestimo.setStatus("devolvido");
        emprestimo.setDataDevolucao(LocalDateTime.now());
        Emprestimo salvo = emprestimoRepository.save(emprestimo);
        // Atualiza estoque e limite do usuário
        Equipamento equipamento = emprestimo.getEquipamento();
        Usuario usuario = emprestimo.getUsuario();
        if (equipamento != null) {
            equipamento.setQuantidadeDisponivel(equipamento.getQuantidadeDisponivel() + 1);
            equipamentoRepository.save(equipamento);
        }
        if (usuario != null) {
            usuario.setLimiteEmprestimoUsuario(usuario.getLimiteEmprestimoUsuario() + 1);
            usuarioRepository.save(usuario);
        }
        return salvo;
    }

    public List<Emprestimo> listarTodos() {
        return emprestimoRepository.findAll();
    }

    // Relatório: quantidade de empréstimos por usuário
    public java.util.Map<String, Long> relatorioEmprestimosPorUsuario() {
        List<Emprestimo> emprestimos = emprestimoRepository.findAll();
        java.util.Map<String, Long> relatorio = new java.util.HashMap<>();
        for (Emprestimo e : emprestimos) {
            String nome = e.getUsuario().getNome();
            relatorio.put(nome, relatorio.getOrDefault(nome, 0L) + 1);
        }
        return relatorio;
    }

    // Filtro: empréstimos por usuário
    public List<Emprestimo> listarPorUsuario(Long idUsuario) {
        List<Emprestimo> emprestimos = emprestimoRepository.findAll();
        List<Emprestimo> filtrados = new java.util.ArrayList<>();
        for (Emprestimo e : emprestimos) {
            if (e.getUsuario().getIdUsuario().equals(idUsuario)) {
                filtrados.add(e);
            }
        }
        return filtrados;
    }

    // Atualiza status para atrasado quando o prazo previsto expira
    public void atualizarStatusAtrasados() {
        List<Emprestimo> emprestimos = emprestimoRepository.findAll();
        LocalDateTime agora = LocalDateTime.now();
        for (Emprestimo e : emprestimos) {
            if ("ativo".equals(e.getStatus())) {
                boolean atualizado = false;
                LocalDateTime prazoPrevisto = e.getDataPrevistaDevolucao();
                if (prazoPrevisto == null && e.getDataEmprestimo() != null) {
                    prazoPrevisto = e.getDataEmprestimo().plusDays(DIAS_PADRAO_DEVOLUCAO);
                    e.setDataPrevistaDevolucao(prazoPrevisto);
                    atualizado = true;
                }
                if (prazoPrevisto != null && prazoPrevisto.isBefore(agora)) {
                    e.setStatus("atrasado"); // Obs11
                    atualizado = true;
                }
                if (atualizado) {
                    emprestimoRepository.save(e);
                }
            }
        }
    }

    private LocalDateTime calcularPrazoPrevisto(LocalDate dataPrevista, LocalDateTime referencia) {
        LocalDateTime base = referencia != null ? referencia : LocalDateTime.now();
        if (dataPrevista != null) {
            return dataPrevista.atTime(23, 59);
        }
        return base.plusDays(DIAS_PADRAO_DEVOLUCAO);
    }
}
