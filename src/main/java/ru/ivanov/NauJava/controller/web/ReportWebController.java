package ru.ivanov.NauJava.controller.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.ivanov.NauJava.entity.Report;
import ru.ivanov.NauJava.entity.ReportStatus;
import ru.ivanov.NauJava.repository.ReportRepository;
import ru.ivanov.NauJava.service.ReportService;

@Controller
@RequestMapping("/web/reports")
public class ReportWebController {

    @Autowired
    private ReportRepository reportRepository;

    @Autowired
    private ReportService reportService;

    @GetMapping
    public String listReports(Model model) {
        model.addAttribute("reports", reportRepository.findAll());
        return "reportList";
    }

    @PostMapping("/create")
    public String createReport() {
        Long id = reportService.createReport();
        reportService.generateReportAsync(id);
        return "redirect:/web/reports";
    }

    @GetMapping("/{id}")
    public String viewReport(@PathVariable Long id, Model model) {
        Report report = reportRepository.findById(id).orElse(null);
        if (report == null) {
            model.addAttribute("content", "<h2>Отчёт не найден</h2>");
        } else if (report.getStatus() == ReportStatus.CREATED) {
            model.addAttribute("content", "<h2>Отчёт ещё формируется...</h2>");
        } else if (report.getStatus() == ReportStatus.ERROR) {
            model.addAttribute("content", "<h2>Ошибка при формировании отчёта</h2>");
        } else {
            model.addAttribute("content", report.getContent());
        }
        return "reportView";
    }
}
