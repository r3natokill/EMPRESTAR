package com.emprestar.service;

import com.emprestar.model.Suporte;
import com.emprestar.repository.SuporteRepository;
import com.emprestar.repository.UsuarioRepository;
import com.emprestar.repository.EmprestimoRepository;
import com.emprestar.repository.EquipamentoRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class SuporteService {
    private final SuporteRepository suporteRepository;
    private final UsuarioRepository usuarioRepository;
    private final EmprestimoRepository emprestimoRepository;
    private final EquipamentoRepository equipamentoRepository;
    private final PasswordEncoder passwordEncoder;

    public SuporteService(SuporteRepository suporteRepository,
                          UsuarioRepository usuarioRepository,
                          EmprestimoRepository emprestimoRepository,
                          EquipamentoRepository equipamentoRepository,
                          PasswordEncoder passwordEncoder) {
        this.suporteRepository = suporteRepository;
        this.usuarioRepository = usuarioRepository;
        this.emprestimoRepository = emprestimoRepository;
        this.equipamentoRepository = equipamentoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Suporte> listarTodos() {
        return suporteRepository.findAll();
    }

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
    public Map<String, Object> dashboardAdmin() {
        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("totalUsuarios", usuarioRepository.count());
        dashboard.put("totalEmprestimos", emprestimoRepository.count());
        dashboard.put("totalEquipamentos", equipamentoRepository.count());
        dashboard.put("emprestimosAtivos", emprestimoRepository.countByStatus("ativo"));
        dashboard.put("emprestimosAtrasados", emprestimoRepository.countByStatus("atrasado"));
        dashboard.put("emprestimosDevolvidos", emprestimoRepository.countByStatus("devolvido"));
        dashboard.put("equipamentosDisponiveis", equipamentoRepository.sumQuantidadeDisponivel());
        return dashboard;
    }
}
