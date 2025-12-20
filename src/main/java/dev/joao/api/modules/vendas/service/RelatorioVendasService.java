package dev.joao.api.modules.vendas.service;

import dev.joao.api.modules.vendas.dto.RelatorioVendasDTO;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RelatorioVendasService {

    private final PedidoService pedidoService;
    private JasperReport relatorioCompilado; // O segredo da performance está aqui

    public RelatorioVendasService(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
        this.inicializarRelatorio(); // Compila na subida do sistema
    }

    private void inicializarRelatorio() {
        try (InputStream stream = getClass().getResourceAsStream("/relatorios/relatorio_faturamento-dia.jrxml")) {
            this.relatorioCompilado = JasperCompileManager.compileReport(stream);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao compilar layout do Jasper", e);
        }
    }

    public byte[] gerarRelatorioFaturamentoPDF(LocalDateTime inicio, LocalDateTime fim) {
        try {
            RelatorioVendasDTO dados = pedidoService.obterFaturamentoPorPeriodo(inicio, fim);
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(List.of(dados));

            Map<String, Object> parametros = new HashMap<>();
            // Convertemos para Timestamp para compatibilidade com java.util.Date do Jasper
            parametros.put("DATA_INICIO", java.sql.Timestamp.valueOf(inicio));
            parametros.put("DATA_FIM", java.sql.Timestamp.valueOf(fim));

            JasperPrint print = JasperFillManager.fillReport(this.relatorioCompilado, parametros, dataSource);
            return JasperExportManager.exportReportToPdf(print);
        } catch (Exception e) {
            throw new RuntimeException("Falha ao gerar o PDF", e);
        }
    }
}