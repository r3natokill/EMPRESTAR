package com.emprestar.service;

import com.emprestar.model.Suporte;
import com.emprestar.repository.SuporteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;
import com.emprestar.repository.UsuarioRepository;
import com.emprestar.repository.EmprestimoRepository;
import com.emprestar.repository.EquipamentoRepository;

@Service
public class SuporteService {
    public java.util.List<Suporte> listarTodos() {
        return suporteRepository.findAll();
    }
    @Autowired
    private SuporteRepository suporteRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private EmprestimoRepository emprestimoRepository;
    @Autowired
    private EquipamentoRepository equipamentoRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public Suporte cadastrarSuporte(Suporte suporte) {
        suporte.setSenha(passwordEncoder.encode(suporte.getSenha()));
        return suporteRepository.save(suporte);
    }

    public Optional<Suporte> buscarPorUsuario(String usuario) {
        return suporteRepository.findByUsuario(usuario);
    }

    public Suporte salvar(Suporte suporte) {
        return suporteRepository.save(suporte);
    }

        // Dashboard do admin
        public java.util.Map<String, Object> dashboardAdmin() {
            java.util.Map<String, Object> dashboard = new java.util.HashMap<>();
            dashboard.put("totalUsuarios", usuarioRepository.count());
            dashboard.put("totalEmprestimos", emprestimoRepository.count());
            dashboard.put("totalEquipamentos", equipamentoRepository.count());
            long ativos = emprestimoRepository.findAll().stream().filter(e -> "ativo".equals(e.getStatus())).count();
            long atrasados = emprestimoRepository.findAll().stream().filter(e -> "atrasado".equals(e.getStatus())).count();
            long devolvidos = emprestimoRepository.findAll().stream().filter(e -> "devolvido".equals(e.getStatus())).count();
            dashboard.put("emprestimosAtivos", ativos);
            dashboard.put("emprestimosAtrasados", atrasados);
            dashboard.put("emprestimosDevolvidos", devolvidos);
            long equipamentosDisponiveis = equipamentoRepository.findAll().stream().mapToLong(e -> e.getQuantidadeDisponivel() != null ? e.getQuantidadeDisponivel() : 0).sum();
            dashboard.put("equipamentosDisponiveis", equipamentosDisponiveis);
            return dashboard;
        }
}
