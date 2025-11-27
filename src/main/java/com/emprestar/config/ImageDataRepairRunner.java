package com.emprestar.config;

import com.emprestar.repository.EquipamentoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Configuration
public class ImageDataRepairRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(ImageDataRepairRunner.class);

    private static final String PLACEHOLDER_IMAGE = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR4nGNgYAAAAAMAASsJTYQAAAAASUVORK5CYII=";

    @Bean
    public CommandLineRunner repairEquipamentoImages(EquipamentoRepository equipamentoRepository) {
        return args -> equipamentoRepository.findAll().forEach(eq -> {
            boolean updated = false;

            String fotoUrl = eq.getFotoUrl();
            if (fotoUrl == null || fotoUrl.isBlank() || !fotoUrl.startsWith("data:image")) {
                eq.setFotoUrl(PLACEHOLDER_IMAGE);
                updated = true;
            }

            List<String> galeriaAtual = eq.getGaleria();
            List<String> galeriaSanitizada = galeriaAtual == null ? new ArrayList<>() : galeriaAtual.stream()
                    .filter(Objects::nonNull)
                    .map(String::trim)
                    .filter(img -> !img.isEmpty() && img.startsWith("data:image"))
                    .collect(Collectors.toCollection(ArrayList::new));

            if (galeriaSanitizada.isEmpty()) {
                galeriaSanitizada.add(PLACEHOLDER_IMAGE);
            }

            if (!galeriaSanitizada.equals(galeriaAtual)) {
                eq.setGaleria(galeriaSanitizada);
                updated = true;
            }

            if (updated) {
                equipamentoRepository.save(eq);
                LOGGER.info("Imagem(s) reparadas para equipamento {}", eq.getIdEquipamento());
            }
        });
    }
}
