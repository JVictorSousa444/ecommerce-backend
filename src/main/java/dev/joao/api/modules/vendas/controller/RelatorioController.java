package dev.joao.api.modules.vendas.controller;

import dev.joao.api.modules.vendas.service.RelatorioVendasService;
import org.springframework.format.annotation.DateTimeFormat;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@RestController
@RequestMapping("/api/vendas/relatorios")
public class RelatorioController {

    private final RelatorioVendasService relatorioService;

    public RelatorioController(RelatorioVendasService relatorioService) {
        this.relatorioService = relatorioService;
    }

    @GetMapping("/faturamento-periodo")
    public ResponseEntity<byte[]> baixarRelatorio(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {

        LocalDateTime dataInicio = inicio.atStartOfDay();
        LocalDateTime dataFim = fim.atTime(LocalTime.MAX);

        byte[] pdf = relatorioService.gerarRelatorioFaturamentoPDF(dataInicio, dataFim);

        return ResponseEntity.ok()
                .header("Content-Type", "application/pdf")
                .header("Content-Disposition", "attachment; filename=relatorio-faturamento.pdf")
                .body(pdf);
    }
}