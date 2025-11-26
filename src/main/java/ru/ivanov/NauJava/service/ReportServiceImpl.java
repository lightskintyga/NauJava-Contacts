package ru.ivanov.NauJava.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import ru.ivanov.NauJava.entity.Company;
import ru.ivanov.NauJava.entity.Report;
import ru.ivanov.NauJava.entity.ReportStatus;
import ru.ivanov.NauJava.repository.AppUserRepository;
import ru.ivanov.NauJava.repository.CompanyRepository;
import ru.ivanov.NauJava.repository.ReportRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private ReportRepository reportRepository;

    @Autowired
    private AppUserRepository userRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @Override
    public Long createReport() {
        Report report = new Report(ReportStatus.CREATED);
        reportRepository.save(report);
        return report.getId();
    }

    @Override
    public String getReportContent(Long id) {
        return reportRepository.findById(id)
                .map(report -> {
                    if (report.getStatus() == ReportStatus.CREATED) {
                        return "<h2>Отчёт ещё формируется...</h2>";
                    }
                    if (report.getStatus() == ReportStatus.ERROR) {
                        return "<h2>Ошибка при формировании отчёта</h2>";
                    }
                    return report.getContent();
                })
                .orElse("<h2>Отчёт не найден</h2>");
    }

    @Override
    @Async
    public CompletableFuture<Void> generateReportAsync(Long id) {
        return CompletableFuture.runAsync(() -> {

            Report report = reportRepository.findById(id).orElse(null);
            if (report == null) return;

            try {
                long startAll = System.currentTimeMillis();

                long[] userCountHolder = new long[1];
                long startUsers = System.currentTimeMillis();

                Thread t1 = new Thread(() -> {
                    userCountHolder[0] = userRepository.count();
                });

                List<?>[] companiesHolder = new List<?>[1];
                long startCompanies = System.currentTimeMillis();

                Thread t2 = new Thread(() -> {
                    List<Company> companies = new ArrayList<>();
                    companyRepository.findAll().forEach(companies::add);
                    companiesHolder[0] = companies;
                });

                t1.start();
                t2.start();

                t1.join();
                long usersElapsed = System.currentTimeMillis() - startUsers;

                t2.join();
                long companiesElapsed = System.currentTimeMillis() - startCompanies;

                long totalElapsed = System.currentTimeMillis() - startAll;

                String html =
                        "<html>" +
                                "<head>" +
                                "<meta charset='UTF-8'>" +
                                "<title>Отчет</title>" +
                                "<style>" +
                                "body { font-family: Arial, sans-serif; margin: 20px; }" +
                                "table { border-collapse: collapse; width: 100%; }" +
                                "th, td { border: 1px solid #ccc; padding: 8px; }" +
                                "th { background-color: #f0f0f0; }" +
                                "</style>" +
                                "</head>" +
                                "<body>" +
                                "<h1>Статистический отчет</h1>" +

                                "<h2>1. Количество пользователей</h2>" +
                                "<p><b>" + userCountHolder[0] + "</b></p>" +
                                "<p>Время выполнения: " + usersElapsed + " мс</p>" +

                                "<h2>2. Список компаний</h2>" +
                                "<p>Время выполнения: " + companiesElapsed + " мс</p>" +

                                "<table>" +
                                "<tr><th>ID</th><th>Название</th><th>Индустрия</th></tr>";

                for (Object obj : companiesHolder[0]) {
                    var c = (Company) obj;
                    html += "<tr><td>" + c.getId() + "</td><td>" +
                            c.getName() + "</td><td>" +
                            c.getIndustry() + "</td></tr>";
                }


                html +=
                        "</table>" +
                                "<h2>3. Общее время формирования отчёта</h2>" +
                                "<p><b>" + totalElapsed + " мс</b></p>" +
                                "</body></html>";

                report.setContent(html);
                report.setStatus(ReportStatus.DONE);

            } catch (Exception e) {
                System.err.println("=== REPORT ERROR ===");
                e.printStackTrace();

                report.setStatus(ReportStatus.ERROR);
                report.setContent("<h2>Ошибка: " + e.getClass().getName() + " — " + e.getMessage() + "</h2>");
            }

            reportRepository.save(report);
        });
    }
}