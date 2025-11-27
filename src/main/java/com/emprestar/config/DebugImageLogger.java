package com.emprestar.config;

import com.emprestar.repository.EmprestimoRepository;
import com.emprestar.repository.EquipamentoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;

@Configuration
public class DebugImageLogger {
    @Bean
    @DependsOn("repairEquipamentoImages")
    public CommandLineRunner logEquipamentoFotos(EquipamentoRepository equipamentoRepository,
                                                 EmprestimoRepository emprestimoRepository) {
        return args -> equipamentoRepository.findAll().forEach(eq -> {
            String foto = eq.getFotoUrl();
            long emprestimosAtivosOuAtrasados = emprestimoRepository.countByEquipamento_IdEquipamentoAndStatusIn(eq.getIdEquipamento(), java.util.List.of("ativo", "atrasado"));
            System.out.println("Equipamento " + eq.getIdEquipamento() + " fotoUrl prefixo: " + (foto != null ? foto.substring(0, Math.min(30, foto.length())) : "null") +
                " | emprestimos ativos/atrasados: " + emprestimosAtivosOuAtrasados);
        });
    }
}
