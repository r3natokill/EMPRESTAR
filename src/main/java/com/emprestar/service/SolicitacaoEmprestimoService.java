
package com.emprestar.service;

import com.emprestar.model.SolicitacaoEmprestimo;
import com.emprestar.model.Emprestimo;
import com.emprestar.model.Equipamento;
import com.emprestar.model.Usuario;
import com.emprestar.repository.SolicitacaoEmprestimoRepository;
import com.emprestar.repository.EmprestimoRepository;
import com.emprestar.repository.EquipamentoRepository;
import com.emprestar.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SolicitacaoEmprestimoService {
    @Autowired
    private SolicitacaoEmprestimoRepository repository;
    @Autowired
    private EmprestimoRepository emprestimoRepository;
    @Autowired
    private EquipamentoRepository equipamentoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;

    public SolicitacaoEmprestimo solicitar(SolicitacaoEmprestimo solicitacao) {
        solicitacao.setStatus("pendente");
        solicitacao.setDataSolicitacao(LocalDateTime.now());
        return repository.save(solicitacao);
    }

    public List<SolicitacaoEmprestimo> listarPendentes() {
        return repository.findByStatus("pendente");
    }

    public void atualizarStatusAtrasado() {
        List<Emprestimo> emprestimos = emprestimoRepository.findAll();
        LocalDateTime agora = LocalDateTime.now();
        for (Emprestimo emp : emprestimos) {
            if ("ativo".equals(emp.getStatus()) && emp.getDataDevolucao() != null && emp.getDataDevolucao().isBefore(agora)) {
                emp.setStatus("atrasado");
                emprestimoRepository.save(emp);
            }
        }
    }

    public void devolverEmprestimo(Long idEmprestimo) {
        Emprestimo emp = emprestimoRepository.findById(idEmprestimo).orElseThrow();
        if (!"ativo".equals(emp.getStatus())) throw new RuntimeException("Empréstimo não está ativo");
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
        emp.setDataEmprestimo(LocalDateTime.now());
        emp.setStatus("ativo");
        emprestimoRepository.save(emp);
        // Atualiza solicitação
        s.setStatus("aprovado");
        return repository.save(s);
    }

    public SolicitacaoEmprestimo recusar(Long id) {
        SolicitacaoEmprestimo s = repository.findById(id).orElseThrow();
        s.setStatus("recusado");
        return repository.save(s);
    }
}
