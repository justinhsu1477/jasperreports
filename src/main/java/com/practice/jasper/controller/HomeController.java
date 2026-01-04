package com.practice.jasper.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 首頁控制器
 */
@RestController
public class HomeController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> home() {
        String html = """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="UTF-8">
                    <title>JasperReports Practice</title>
                    <style>
                        body {
                            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                            max-width: 800px;
                            margin: 50px auto;
                            padding: 30px;
                            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                        }
                        .container {
                            background: white;
                            border-radius: 10px;
                            padding: 40px;
                            box-shadow: 0 10px 40px rgba(0,0,0,0.3);
                        }
                        h1 {
                            color: #667eea;
                            text-align: center;
                            margin-bottom: 10px;
                        }
                        .subtitle {
                            text-align: center;
                            color: #666;
                            margin-bottom: 30px;
                        }
                        .btn {
                            display: block;
                            width: 100%;
                            padding: 15px;
                            margin: 10px 0;
                            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                            color: white;
                            text-decoration: none;
                            border-radius: 5px;
                            text-align: center;
                            font-weight: bold;
                            transition: transform 0.2s;
                        }
                        .btn:hover {
                            transform: translateY(-2px);
                            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
                        }
                        .features {
                            margin: 30px 0;
                        }
                        .feature {
                            padding: 15px;
                            margin: 10px 0;
                            background: #f8f9fa;
                            border-left: 4px solid #667eea;
                            border-radius: 5px;
                        }
                        .feature h3 {
                            margin: 0 0 10px 0;
                            color: #667eea;
                        }
                        .feature p {
                            margin: 0;
                            color: #666;
                        }
                        code {
                            background: #f0f0f0;
                            padding: 2px 8px;
                            border-radius: 3px;
                            font-family: 'Courier New', monospace;
                            color: #d63384;
                        }
                        .footer {
                            text-align: center;
                            margin-top: 30px;
                            padding-top: 20px;
                            border-top: 1px solid #ddd;
                            color: #999;
                        }
                    </style>
                </head>
                <body>
                    <div class="container">
                        <h1>📊 JasperReports Practice</h1>
                        <p class="subtitle">Spring Boot REST API 報表練習專案</p>

                        <a href="/api/reports/" class="btn">📖 查看 API 文件</a>
                        <a href="/api/reports/sales/pdf" class="btn">📥 下載範例報表 (PDF)</a>

                        <div class="features">
                            <div class="feature">
                                <h3>✨ 專案特色</h3>
                                <p>
                                    • Spring Boot 3.2.1<br>
                                    • JasperReports 7.0.3<br>
                                    • 完整中文支援<br>
                                    • REST API 架構
                                </p>
                            </div>

                            <div class="feature">
                                <h3>🚀 快速開始</h3>
                                <p>
                                    點擊上方按鈕即可下載 PDF 報表，或訪問 API 文件查看更多功能。
                                </p>
                            </div>

                            <div class="feature">
                                <h3>📚 專案結構</h3>
                                <p>
                                    • <code>controller/</code> - REST API 端點<br>
                                    • <code>service/</code> - 業務邏輯<br>
                                    • <code>dto/</code> - 資料傳輸物件<br>
                                    • <code>utils/</code> - 工具類（ReportUtil）<br>
                                    • <code>resources/reports/</code> - JRXML 模板
                                </p>
                            </div>

                            <div class="feature">
                                <h3>🎯 學習重點</h3>
                                <p>
                                    1. 理解 JasperReports 編譯和填充流程<br>
                                    2. 學習 JRXML 模板設計<br>
                                    3. 掌握 PDF 匯出技術<br>
                                    4. 實踐 Spring Boot REST API
                                </p>
                            </div>
                        </div>

                        <div class="footer">
                            <p>JasperReports Practice Project v1.0.0</p>
                            <p>查看 README.md 了解更多資訊</p>
                        </div>
                    </div>
                </body>
                </html>
                """;
        return ResponseEntity.ok(html);
    }
}
