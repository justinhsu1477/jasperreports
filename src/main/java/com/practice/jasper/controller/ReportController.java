package com.practice.jasper.controller;

import com.practice.jasper.service.SalesReportService;
import com.practice.jasper.utils.ReportUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JasperPrint;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * 報表 API Controller
 */
@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@Slf4j
public class ReportController {

    private final SalesReportService salesReportService;

    /**
     * 首頁 - API 文件
     */
    @GetMapping("/")
    public ResponseEntity<String> home() {
        String html = """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="UTF-8">
                    <title>JasperReports Practice API</title>
                    <style>
                        body { font-family: Arial, sans-serif; max-width: 900px; margin: 50px auto; padding: 20px; }
                        h1 { color: #2c3e50; }
                        h2 { color: #34495e; border-bottom: 2px solid #3498db; padding-bottom: 10px; }
                        .endpoint { background: #ecf0f1; padding: 15px; margin: 10px 0; border-radius: 5px; }
                        .method { display: inline-block; padding: 5px 10px; border-radius: 3px; font-weight: bold; }
                        .get { background: #3498db; color: white; }
                        code { background: #f39c12; color: white; padding: 2px 5px; border-radius: 3px; }
                        .params { margin-top: 10px; }
                        .param { margin-left: 20px; }
                    </style>
                </head>
                <body>
                    <h1>📊 JasperReports Practice API</h1>
                    <p>這是一個用於練習 JasperReports 的 Spring Boot REST API 專案</p>

                    <h2>可用的 API 端點</h2>

                    <div class="endpoint">
                        <span class="method get">GET</span>
                        <strong>/api/reports/sales/pdf</strong>
                        <p>產生銷售報表 PDF 並下載</p>
                        <div class="params">
                            <strong>參數：</strong>
                            <div class="param">
                                • <code>startDate</code> (選填): 開始日期，格式 yyyy-MM-dd，預設為 7 天前
                            </div>
                            <div class="param">
                                • <code>endDate</code> (選填): 結束日期，格式 yyyy-MM-dd，預設為今天
                            </div>
                        </div>
                        <div class="params">
                            <strong>範例：</strong>
                            <div class="param">
                                <a href="/api/reports/sales/pdf" target="_blank">
                                    /api/reports/sales/pdf
                                </a>
                            </div>
                            <div class="param">
                                <a href="/api/reports/sales/pdf?startDate=2024-01-01&endDate=2024-01-31" target="_blank">
                                    /api/reports/sales/pdf?startDate=2024-01-01&endDate=2024-01-31
                                </a>
                            </div>
                        </div>
                    </div>

                    <h2>快速開始</h2>
                    <ol>
                        <li>點擊上方的範例連結即可下載 PDF 報表</li>
                        <li>使用 Postman 或 curl 測試 API</li>
                        <li>查看專案程式碼學習 JasperReports 的使用</li>
                    </ol>

                    <h2>專案結構</h2>
                    <pre>
src/main/java/com/practice/jasper/
├── controller/     - REST API 控制器
├── service/        - 業務邏輯和報表生成
├── dto/            - 資料傳輸物件
└── utils/          - 工具類（ReportUtil）

src/main/resources/
└── reports/        - JasperReports 模板檔案 (.jrxml)
                    </pre>

                    <footer style="margin-top: 50px; padding-top: 20px; border-top: 1px solid #ccc; color: #7f8c8d;">
                        <p>JasperReports Practice Project v1.0.0</p>
                    </footer>
                </body>
                </html>
                """;
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(html);
    }

    /**
     * 產生銷售報表 PDF
     *
     * @param startDate 開始日期（選填，預設為 7 天前）
     * @param endDate   結束日期（選填，預設為今天）
     * @return PDF 檔案
     */
    @GetMapping("/sales/pdf")
    public ResponseEntity<byte[]> generateSalesReportPdf(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate) {

        try {
            // 預設日期範圍：過去 7 天到今天
            if (startDate == null) {
                startDate = LocalDate.now().minusDays(7);
            }
            if (endDate == null) {
                endDate = LocalDate.now();
            }

            log.info("收到銷售報表請求，期間：{} ~ {}", startDate, endDate);

            // 1. 產生報表
            JasperPrint jasperPrint = salesReportService.generateSalesReport(startDate, endDate);

            // 2. 匯出成 PDF
            byte[] pdfBytes = ReportUtil.exportToPdf(jasperPrint);

            // 3. 設定檔名（包含時間戳記）
            String timestamp = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            String filename = String.format("銷售報表_%s.pdf", timestamp);

            // 4. 設定 HTTP Headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", filename);
            headers.setContentLength(pdfBytes.length);

            log.info("銷售報表 PDF 產生成功，檔案大小：{} bytes", pdfBytes.length);

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

        } catch (Exception e) {
            log.error("銷售報表產生失敗", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(("錯誤：" + e.getMessage()).getBytes());
        }
    }

    /**
     * 健康檢查
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("JasperReports API is running!");
    }
}
