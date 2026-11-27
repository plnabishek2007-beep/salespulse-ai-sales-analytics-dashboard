package com.abishek.salesanalytics.controller;

import com.abishek.salesanalytics.entity.Sale;
import com.abishek.salesanalytics.repository.SaleRepository;
import com.abishek.salesanalytics.repository.TeamPerformanceRepository;
import com.abishek.salesanalytics.service.AnalyticsService;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

@Controller
public class ReportController {
    private final SaleRepository sales; private final TeamPerformanceRepository team; private final AnalyticsService analytics;
    public ReportController(SaleRepository sales,TeamPerformanceRepository team,AnalyticsService analytics){this.sales=sales;this.team=team;this.analytics=analytics;}
    @GetMapping("/reports") public String reports(Model model){model.addAttribute("count",sales.count());return "reports";}
    @GetMapping("/reports/excel")
    public ResponseEntity<byte[]> excel() throws Exception {
        try(XSSFWorkbook wb=new XSSFWorkbook()){XSSFSheet sh=wb.createSheet("Sales");
            String[] heads={"ID","Representative","Product","Category","Region","Quantity","Amount","Date","Status"};
            XSSFRow head=sh.createRow(0);for(int i=0;i<heads.length;i++)head.createCell(i).setCellValue(heads[i]);
            int r=1;for(Sale s:sales.findAll()){XSSFRow row=sh.createRow(r++);
                row.createCell(0).setCellValue(s.getId());row.createCell(1).setCellValue(s.getUser().getName());
                row.createCell(2).setCellValue(s.getProduct());row.createCell(3).setCellValue(s.getCategory());
                row.createCell(4).setCellValue(s.getRegion());row.createCell(5).setCellValue(s.getQuantity());
                row.createCell(6).setCellValue(s.getAmount().doubleValue());row.createCell(7).setCellValue(s.getSaleDate().toString());
                row.createCell(8).setCellValue(s.getStatus());}
            ByteArrayOutputStream out=new ByteArrayOutputStream();wb.write(out);
            return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=salespulse-report.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")).body(out.toByteArray());
        }
    }
    @GetMapping("/reports/pdf")
    public ResponseEntity<byte[]> pdf() throws Exception {
        ByteArrayOutputStream out=new ByteArrayOutputStream(); Document doc=new Document(); PdfWriter.getInstance(doc,out);doc.open();
        doc.add(new Paragraph("SalesPulse AI - Sales Analytics Report"));
        doc.add(new Paragraph("Generated: "+LocalDate.now()));
        doc.add(new Paragraph("Revenue: "+analytics.totalRevenue(LocalDate.now().minusYears(1),LocalDate.now())));
        PdfPTable table=new PdfPTable(4);table.addCell("Representative");table.addCell("Transactions");table.addCell("Revenue");table.addCell("Deals");
        team.findAll().forEach(p->{table.addCell(p.getUser().getName());table.addCell(String.valueOf(p.getSalesCount()));
            table.addCell(p.getRevenueGenerated().toPlainString());table.addCell(String.valueOf(p.getDealsClosed()));});doc.add(table);doc.close();
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=salespulse-report.pdf")
            .contentType(MediaType.APPLICATION_PDF).body(out.toByteArray());
    }
}
