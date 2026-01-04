package com.practice.jasper.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 銷售報表 DTO
 * 用於 JasperReports 的資料源
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SalesReportDto {

    /**
     * 產品代碼
     */
    private String productCode;

    /**
     * 產品名稱
     */
    private String productName;

    /**
     * 銷售日期
     */
    private LocalDate salesDate;

    /**
     * 銷售數量
     */
    private Integer quantity;

    /**
     * 單價
     */
    private BigDecimal unitPrice;

    /**
     * 總金額
     */
    private BigDecimal totalAmount;

    /**
     * 銷售員
     */
    private String salesperson;

    /**
     * 備註
     */
    private String remark;
}
