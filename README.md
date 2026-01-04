# 📊 JasperReports Practice Project

這是一個用於練習 JasperReports PDF 生成的 Spring Boot REST API 專案。

## 專案特色

✅ **Spring Boot 3.2** - 最新穩定版本
✅ **JasperReports 7.0.3** - 完整報表功能
✅ **REST API** - 簡單易用的 API 端點
✅ **中文支援** - 內建中文字型
✅ **即開即用** - 包含完整範例程式碼

## 快速開始

### 1. 系統需求

- Java 17 或以上
- Maven 3.6 或以上

### 2. 執行專案

```bash
# 進入專案目錄
cd /Users/justinhsu/Desktop/justin/jasperreports-practice

# 執行專案
mvn spring-boot:run
```

### 3. 訪問 API

啟動後，開啟瀏覽器訪問：

- **API 首頁**: http://localhost:8080/api/reports/
- **下載銷售報表**: http://localhost:8080/api/reports/sales/pdf
- **自訂日期範圍**: http://localhost:8080/api/reports/sales/pdf?startDate=2024-01-01&endDate=2024-01-31

## 專案結構

```
jasperreports-practice/
├── src/main/java/com/practice/jasper/
│   ├── JasperReportsPracticeApplication.java   # Spring Boot 主程式
│   ├── controller/
│   │   └── ReportController.java               # REST API 控制器
│   ├── service/
│   │   └── SalesReportService.java             # 報表業務邏輯
│   ├── dto/
│   │   └── SalesReportDto.java                 # 資料傳輸物件
│   └── utils/
│       └── ReportUtil.java                     # 報表工具類（核心）
│
├── src/main/resources/
│   ├── application.properties                  # Spring Boot 配置
│   └── reports/
│       └── sales-report.jrxml                  # JasperReports 模板
│
├── pom.xml                                     # Maven 依賴配置
└── README.md                                   # 本文件
```

## API 端點說明

### GET `/api/reports/`
顯示 API 文件首頁

### GET `/api/reports/sales/pdf`
產生銷售報表 PDF 並下載

**參數：**
- `startDate` (選填): 開始日期，格式 `yyyy-MM-dd`，預設為 7 天前
- `endDate` (選填): 結束日期，格式 `yyyy-MM-dd`，預設為今天

**範例：**
```bash
# 使用預設日期（過去 7 天）
curl -O http://localhost:8080/api/reports/sales/pdf

# 自訂日期範圍
curl -O "http://localhost:8080/api/reports/sales/pdf?startDate=2024-01-01&endDate=2024-01-31"
```

### GET `/api/reports/health`
健康檢查端點

## 學習重點

### 1. ReportUtil 工具類

這是整個報表系統的核心，提供三個主要方法：

```java
// 方法一：使用集合資料源（最常用）
JasperPrint jasperPrint = ReportUtil.fillReport(
    parametersMap,      // 參數 Map
    templatePath,       // 模板路徑
    dataCollection      // 資料集合
);

// 方法二：僅參數，無資料源
JasperPrint jasperPrint = ReportUtil.fillReport(
    parametersMap,
    templatePath
);

// 方法三：匯出成 PDF
byte[] pdfBytes = ReportUtil.exportToPdf(jasperPrint);
```

### 2. 報表生成流程

```
1. 準備資料
   ↓
   Service 查詢資料庫（或產生模擬資料）
   轉換成 DTO List

2. 建立參數
   ↓
   建立 Map<String, Object>
   加入報表標題、日期、列印者等參數

3. 填充報表
   ↓
   ReportUtil.fillReport(params, template, data)
   -> 編譯 JRXML
   -> 建立 DataSource
   -> 填充資料
   -> 回傳 JasperPrint

4. 匯出 PDF
   ↓
   ReportUtil.exportToPdf(jasperPrint)
   -> 回傳 byte[]

5. 回應下載
   ↓
   設定 HTTP Headers
   回傳 PDF bytes 給瀏覽器
```

### 3. JRXML 模板結構

```xml
<jasperReport>
    <!-- 1. 參數定義 -->
    <parameter name="reportTitle" class="java.lang.String"/>

    <!-- 2. 欄位定義（對應 DTO） -->
    <field name="productCode" class="java.lang.String"/>

    <!-- 3. 變數定義（計算用） -->
    <variable name="totalAmountSum" calculation="Sum">
        <variableExpression>$F{totalAmount}</variableExpression>
    </variable>

    <!-- 4. 報表區塊 -->
    <title>         <!-- 標題 -->
    <columnHeader>  <!-- 表頭 -->
    <detail>        <!-- 明細資料（會重複） -->
    <summary>       <!-- 總計 -->
</jasperReport>
```

## 練習建議

### 初學者
1. ✅ 執行專案，下載產生的 PDF，了解基本流程
2. ✅ 修改 `sales-report.jrxml` 模板，調整欄位寬度和顏色
3. ✅ 修改 `SalesReportService.getMockSalesData()` 產生不同的資料

### 進階練習
1. 📝 新增一個新的報表類型（例如：庫存報表）
   - 建立 `InventoryReportDto`
   - 建立 `InventoryReportService`
   - 建立 `inventory-report.jrxml`
   - 在 Controller 新增 API 端點

2. 📝 加入資料庫支援
   - 引入 Spring Data JPA
   - 建立 Entity 和 Repository
   - 從資料庫查詢真實資料

3. 📝 加入 Excel 匯出功能
   - 使用 `JRXlsxExporter`
   - 新增 `/api/reports/sales/excel` 端點

4. 📝 加入子報表（Subreport）功能
   - 學習主報表和子報表的整合

## 常見問題

### Q: 中文顯示為方塊？
A: 確保 JRXML 模板中有設定正確的字型。本專案已內建 `jasperreports-fonts` 依賴。

### Q: 編譯失敗？
A: 確認 Java 版本為 17 或以上，Maven 版本為 3.6 或以上。

### Q: 找不到模板檔案？
A: 確認 `.jrxml` 檔案位於 `src/main/resources/reports/` 目錄下。

### Q: 如何除錯報表？
A: 查看 Console 輸出的 Log，`ReportUtil` 會記錄詳細的執行過程。

## 技術棧

- **Spring Boot** 3.2.1
- **JasperReports** 7.0.3
- **Java** 17
- **Maven** 3.6+
- **Lombok** (自動產生 Getter/Setter)

## 參考資源

- [JasperReports 官方文檔](https://community.jaspersoft.com/documentation)
- [Spring Boot 官方文檔](https://spring.io/projects/spring-boot)
- [JRXML 語法參考](https://jasperreports.sourceforge.net/sample.reference.html)

## 授權

本專案僅供學習使用。

## 作者

練習專案 - 2026

---

**🎉 開始你的 JasperReports 學習之旅吧！**
