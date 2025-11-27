package com.emprestar.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EmprestimoStatusScheduler {
    private final EmprestimoService emprestimoService;

    public EmprestimoStatusScheduler(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    @Scheduled(cron = "0 * * * * *")
    public void atualizarAtrasadosPeriodicamente() {
        emprestimoService.atualizarStatusAtrasados();
    }
}
