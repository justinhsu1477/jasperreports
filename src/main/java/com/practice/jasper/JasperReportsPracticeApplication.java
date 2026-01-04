package com.practice.jasper;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * JasperReports 練習專案主程式
 */
@SpringBootApplication
public class JasperReportsPracticeApplication {

    public static void main(String[] args) {
        SpringApplication.run(JasperReportsPracticeApplication.class, args);
        System.out.println("====================================");
        System.out.println("JasperReports Practice API 已啟動！");
        System.out.println("API 文件: http://localhost:8080");
        System.out.println("====================================");
    }
}
