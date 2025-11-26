package ru.ivanov.NauJava.controller.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.ivanov.NauJava.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportRestController {

    @Autowired
    private ReportService reportService;

    @PostMapping("/create")
    public Long createReport() {
        Long id = reportService.createReport();
        reportService.generateReportAsync(id);
        return id;
    }

    @GetMapping("/{id}")
    public String getReport(@PathVariable Long id) {
        return reportService.getReportContent(id);
    }
}