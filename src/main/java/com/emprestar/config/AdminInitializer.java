package com.emprestar.config;

import com.emprestar.model.Suporte;
import com.emprestar.repository.SuporteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class AdminInitializer {
    @Bean
    public CommandLineRunner initAdmin(SuporteRepository suporteRepository) {
        return args -> {
            if (suporteRepository.findByUsuario("admin").isEmpty()) {
                Suporte admin = new Suporte();
                admin.setNome("Administrador");
                admin.setUsuario("admin");
                admin.setSenha(new BCryptPasswordEncoder().encode("123"));
                admin.setNivelDeAcesso("admin");
                suporteRepository.save(admin);
                System.out.println("Suporte admin criado: usuario=admin, senha=123");
            }
        };
    }
}
