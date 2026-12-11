
package com.hcl.studentanalytics;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class PerformanceReport {

    public static CompletableFuture<String> generateReport(
            StudentService service) {

        return CompletableFuture.supplyAsync(() -> {

            StringBuilder report = new StringBuilder();

            report.append(
                "\n========== ASYNC PERFORMANCE REPORT ==========\n");

            Map<String, List<Student>> departments =
                service.groupByDepartment();

            departments.forEach((department, records) -> {

                double average = records.stream()
                    .mapToDouble(Student::getPercentage)
                    .average()
                    .orElse(0.0);

                double highest = records.stream()
                    .mapToDouble(Student::getPercentage)
                    .max()
                    .orElse(0.0);

                report.append("\nDepartment: ")
                    .append(department);

                report.append("\nStudent Count: ")
                    .append(records.size());

                report.append("\nAverage Percentage: ")
                    .append(String.format("%.2f%%", average));

                report.append("\nHighest Percentage: ")
                    .append(String.format("%.2f%%", highest));

                report.append("\n");
            });

            report.append("\n========== REPORT COMPLETED ==========\n");

            return report.toString();
        });
    }
}
