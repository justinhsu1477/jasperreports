package com.practice.jasper.utils;

import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimplePdfReportConfiguration;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Map;

/**
 * JasperReports 工具類
 * 提供報表編譯、填充和匯出功能
 */
@Slf4j
public class ReportUtil {

    /**
     * 填充報表（使用集合資料源）
     *
     * @param parametersMap 參數 Map
     * @param templatePath  模板路徑（例如：/reports/example.jrxml）
     * @param dataCollection 資料集合（DTO List）
     * @return JasperPrint 物件
     */
    public static JasperPrint fillReport(
            Map<String, Object> parametersMap,
            String templatePath,
            Collection<?> dataCollection) {
        try (InputStream templateStream = ReportUtil.class.getResourceAsStream(templatePath)) {
            if (templateStream == null) {
                throw new RuntimeException("找不到報表模板：" + templatePath);
            }

            log.debug("開始編譯報表模板：{}", templatePath);

            // 1. 編譯 JRXML 模板
            JasperReport jasperReport = JasperCompileManager.compileReport(templateStream);

            // 2. 建立資料源
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dataCollection);

            // 3. 填充報表
            log.debug("開始填充報表，資料筆數：{}", dataCollection.size());
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametersMap, dataSource);

            log.info("報表填充成功，頁數：{}", jasperPrint.getPages().size());
            return jasperPrint;

        } catch (Exception e) {
            log.error("報表填充失敗：{}", e.getMessage(), e);
            throw new RuntimeException("報表產生失敗", e);
        }
    }

    /**
     * 填充報表（僅參數，無資料源）
     *
     * @param parametersMap 參數 Map
     * @param templatePath  模板路徑
     * @return JasperPrint 物件
     */
    public static JasperPrint fillReport(
            Map<String, Object> parametersMap,
            String templatePath) {
        try (InputStream templateStream = ReportUtil.class.getResourceAsStream(templatePath)) {
            if (templateStream == null) {
                throw new RuntimeException("找不到報表模板：" + templatePath);
            }

            log.debug("開始編譯報表模板（無資料源）：{}", templatePath);

            JasperReport jasperReport = JasperCompileManager.compileReport(templateStream);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametersMap, new JREmptyDataSource());

            log.info("報表填充成功（無資料源），頁數：{}", jasperPrint.getPages().size());
            return jasperPrint;

        } catch (Exception e) {
            log.error("報表填充失敗：{}", e.getMessage(), e);
            throw new RuntimeException("報表產生失敗", e);
        }
    }

    /**
     * 填充報表（空資料源 + 參數）
     *
     * @param parametersMap 參數 Map
     * @param templatePath  模板路徑
     * @return JasperPrint 物件
     */
    public static JasperPrint fillReportWithEmptyDataSource(
            Map<String, Object> parametersMap,
            String templatePath) {
        return fillReport(parametersMap, templatePath);
    }

    /**
     * 匯出成 PDF（標準方式）
     *
     * @param jasperPrint JasperPrint 物件
     * @return PDF 位元組陣列
     */
    public static byte[] exportToPdf(JasperPrint jasperPrint) {
        try {
            log.debug("開始匯出 PDF");
            byte[] pdfBytes = JasperExportManager.exportReportToPdf(jasperPrint);
            log.info("PDF 匯出成功，大小：{} bytes", pdfBytes.length);
            return pdfBytes;
        } catch (JRException e) {
            log.error("PDF 匯出失敗：{}", e.getMessage(), e);
            throw new RuntimeException("PDF 匯出失敗", e);
        }
    }

    /**
     * 匯出成 PDF（動態寬度調整）
     *
     * @param jasperPrint JasperPrint 物件
     * @return PDF 位元組陣列
     */
    public static byte[] exportToPdfWithDynamicWidth(JasperPrint jasperPrint) {
        try {
            log.debug("開始匯出 PDF（動態寬度）");

            JRPdfExporter exporter = new JRPdfExporter();
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));

            // 設定動態寬度
            SimplePdfReportConfiguration reportConfig = new SimplePdfReportConfiguration();
            reportConfig.setSizePageToContent(true);
            exporter.setConfiguration(reportConfig);

            exporter.exportReport();

            byte[] pdfBytes = outputStream.toByteArray();
            log.info("PDF 匯出成功（動態寬度），大小：{} bytes", pdfBytes.length);
            return pdfBytes;

        } catch (JRException e) {
            log.error("PDF 匯出失敗：{}", e.getMessage(), e);
            throw new RuntimeException("PDF 匯出失敗", e);
        }
    }
}
