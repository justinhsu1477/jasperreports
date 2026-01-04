package com.practice.jasper.service;

import com.practice.jasper.dto.SalesReportDto;
import com.practice.jasper.utils.ReportUtil;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JasperPrint;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

/**
 * 銷售報表服務
 */
@Service
@Slf4j
public class SalesReportService {

    private static final String REPORT_TEMPLATE_PATH = "/reports/sales-report.jrxml";

    /**
     * 產生銷售報表
     *
     * @param startDate 開始日期
     * @param endDate   結束日期
     * @return JasperPrint 物件
     */
    public JasperPrint generateSalesReport(LocalDate startDate, LocalDate endDate) {
        log.info("開始產生銷售報表，期間：{} ~ {}", startDate, endDate);

        // 1. 準備報表資料（實際專案中會從資料庫查詢）
        List<SalesReportDto> salesData = getMockSalesData(startDate, endDate);

        // 2. 建立參數 Map
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("reportTitle", "銷售明細報表");
        parameters.put("startDate", startDate);
        parameters.put("endDate", endDate);
        parameters.put("printDate", LocalDate.now());
        parameters.put("printer", "系統管理員");
        parameters.put("totalRecords", salesData.size());

        // 計算總金額
        BigDecimal grandTotal = salesData.stream()
                .map(SalesReportDto::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        parameters.put("grandTotal", grandTotal);

        // 3. 呼叫 ReportUtil 填充報表
        JasperPrint jasperPrint = ReportUtil.fillReport(parameters, REPORT_TEMPLATE_PATH, salesData);

        log.info("銷售報表產生完成");
        return jasperPrint;
    }

    /**
     * 產生模擬銷售資料（練習用）
     */
    private List<SalesReportDto> getMockSalesData(LocalDate startDate, LocalDate endDate) {
        List<SalesReportDto> salesList = new ArrayList<>();
        Random random = new Random();

        // 產品清單
        String[][] products = {
                {"P001", "蘋果汁"},
                {"P002", "橙汁"},
                {"P003", "礦泉水"},
                {"P004", "綠茶"},
                {"P005", "咖啡"}
        };

        // 銷售員清單
        String[] salespeople = {"張三", "李四", "王五", "趙六", "錢七"};

        // 產生 10-20 筆資料
        int recordCount = 10 + random.nextInt(11);

        for (int i = 0; i < recordCount; i++) {
            String[] product = products[random.nextInt(products.length)];
            int quantity = 1 + random.nextInt(100);
            BigDecimal unitPrice = new BigDecimal(10 + random.nextInt(90));
            BigDecimal totalAmount = unitPrice.multiply(new BigDecimal(quantity));

            // 隨機日期（在指定範圍內）
            long daysBetween = endDate.toEpochDay() - startDate.toEpochDay();
            long randomDays = random.nextInt((int) daysBetween + 1);
            LocalDate salesDate = startDate.plusDays(randomDays);

            SalesReportDto dto = SalesReportDto.builder()
                    .productCode(product[0])
                    .productName(product[1])
                    .salesDate(salesDate)
                    .quantity(quantity)
                    .unitPrice(unitPrice)
                    .totalAmount(totalAmount)
                    .salesperson(salespeople[random.nextInt(salespeople.length)])
                    .remark(i % 3 == 0 ? "促銷活動" : "")
                    .build();

            salesList.add(dto);
        }

        // 按日期排序
        salesList.sort(Comparator.comparing(SalesReportDto::getSalesDate));

        log.debug("產生了 {} 筆模擬銷售資料", salesList.size());
        return salesList;
    }
}
