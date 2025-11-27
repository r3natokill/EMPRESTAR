
package com.emprestar.service;

import com.emprestar.model.SolicitacaoEmprestimo;
import com.emprestar.model.Emprestimo;
import com.emprestar.model.Equipamento;
import com.emprestar.model.Usuario;
import com.emprestar.repository.SolicitacaoEmprestimoRepository;
import com.emprestar.repository.EmprestimoRepository;
import com.emprestar.repository.EquipamentoRepository;
import com.emprestar.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

@Service
public class SolicitacaoEmprestimoService {
    private final SolicitacaoEmprestimoRepository repository;
    private final EmprestimoRepository emprestimoRepository;
    private final EquipamentoRepository equipamentoRepository;
    private final UsuarioRepository usuarioRepository;

    public SolicitacaoEmprestimoService(SolicitacaoEmprestimoRepository repository,
                                        EmprestimoRepository emprestimoRepository,
                                        EquipamentoRepository equipamentoRepository,
                                        UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.emprestimoRepository = emprestimoRepository;
        this.equipamentoRepository = equipamentoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    private static final int DIAS_PADRAO_DEVOLUCAO = 7;

    public SolicitacaoEmprestimo solicitar(SolicitacaoEmprestimo solicitacao) {
        if (!Boolean.TRUE.equals(solicitacao.getTermoAceito())) {
            throw new IllegalArgumentException("Termo de responsabilidade não foi aceito.");
        }
        if (solicitacao.getAssinaturaTermo() == null || solicitacao.getAssinaturaTermo().trim().isEmpty()) {
            throw new IllegalArgumentException("Assinatura do termo é obrigatória.");
        }
        solicitacao.setStatus("pendente");
        solicitacao.setDataSolicitacao(LocalDateTime.now());
        if (solicitacao.getDataAssinatura() == null) {
            solicitacao.setDataAssinatura(LocalDateTime.now());
        }
        return repository.save(solicitacao);
    }

    public List<SolicitacaoEmprestimo> listarPendentes() {
        return repository.findByStatus("pendente");
    }

    public void atualizarStatusAtrasado() {
        List<Emprestimo> emprestimos = emprestimoRepository.findAll();
        LocalDateTime agora = LocalDateTime.now();
        for (Emprestimo emp : emprestimos) {
            if ("ativo".equals(emp.getStatus())) {
                boolean atualizado = false;
                LocalDateTime prazoPrevisto = emp.getDataPrevistaDevolucao();
                if (prazoPrevisto == null && emp.getDataEmprestimo() != null) {
                    prazoPrevisto = emp.getDataEmprestimo().plusDays(DIAS_PADRAO_DEVOLUCAO);
                    emp.setDataPrevistaDevolucao(prazoPrevisto);
                    atualizado = true;
                }
                if (prazoPrevisto != null && prazoPrevisto.isBefore(agora)) {
                    emp.setStatus("atrasado");
                    atualizado = true;
                }
                if (atualizado) {
                    emprestimoRepository.save(emp);
                }
            }
        }
    }

    @Transactional
    public void devolverEmprestimo(Long idEmprestimo) {
        Emprestimo emp = emprestimoRepository.findById(idEmprestimo).orElseThrow();
        if (!"ativo".equals(emp.getStatus()) && !"atrasado".equals(emp.getStatus())) throw new RuntimeException("Empréstimo não está ativo");
        Equipamento eq = emp.getEquipamento();
        Usuario usuario = emp.getUsuario();
        // Soma quantidade e limite
        eq.setQuantidadeDisponivel(eq.getQuantidadeDisponivel() + 1);
        equipamentoRepository.save(eq);
        usuario.setLimiteEmprestimoUsuario(usuario.getLimiteEmprestimoUsuario() + 1);
        usuarioRepository.save(usuario);
        // Atualiza status e data de devolução
        emp.setStatus("devolvido");
        emp.setDataDevolucao(LocalDateTime.now());
        emprestimoRepository.save(emp);
    }

    @Transactional
    public SolicitacaoEmprestimo aprovar(Long id) {
        SolicitacaoEmprestimo s = repository.findById(id).orElseThrow();
        if (!"pendente".equals(s.getStatus())) throw new RuntimeException("Solicitação já processada");
        Equipamento eq = equipamentoRepository.findById(s.getIdEquipamento()).orElseThrow();
        Usuario usuario = usuarioRepository.findById(s.getIdUsuario()).orElseThrow();
        // Regras de negócio
        if (eq.getQuantidadeDisponivel() == null || eq.getQuantidadeDisponivel() <= 0)
            throw new RuntimeException("Sem quantidade disponível");
        if (usuario.getLimiteEmprestimoUsuario() == null || usuario.getLimiteEmprestimoUsuario() <= 0)
            throw new RuntimeException("Limite de empréstimo do usuário atingido");
        // Diminui quantidade e limite
        eq.setQuantidadeDisponivel(eq.getQuantidadeDisponivel() - 1);
        equipamentoRepository.save(eq);
        usuario.setLimiteEmprestimoUsuario(usuario.getLimiteEmprestimoUsuario() - 1);
        usuarioRepository.save(usuario);
        // Cria registro de empréstimo
    Emprestimo emp = new Emprestimo();
    emp.setUsuario(usuario);
    emp.setEquipamento(eq);
    LocalDateTime dataEmprestimo = LocalDateTime.now();
    emp.setDataEmprestimo(dataEmprestimo);
        emp.setAssinaturaTermo(s.getAssinaturaTermo());
        emp.setTextoTermo(s.getTextoTermo());
        emp.setDataAssinaturaTermo(s.getDataAssinatura());
    emp.setDataPrevistaDevolucao(calcularDataPrevista(s.getDataDesejada(), dataEmprestimo));
        emp.setStatus("ativo");
        emprestimoRepository.save(emp);
        // Atualiza solicitação
        s.setStatus("aprovado");
        return repository.save(s);
    }

    @Transactional
    public SolicitacaoEmprestimo recusar(Long id) {
        SolicitacaoEmprestimo s = repository.findById(id).orElseThrow();
        s.setStatus("recusado");
        return repository.save(s);
    }

    private LocalDateTime calcularDataPrevista(String dataDesejada, LocalDateTime referencia) {
        LocalDateTime base = referencia != null ? referencia : LocalDateTime.now();
        if (dataDesejada != null && !dataDesejada.trim().isEmpty()) {
            try {
                LocalDate data = LocalDate.parse(dataDesejada.trim());
                return data.atTime(23, 59);
            } catch (DateTimeParseException ignored) {
                // Em caso de erro, seguimos com o prazo padrão
            }
        }
        return base.plusDays(DIAS_PADRAO_DEVOLUCAO);
    }
}
