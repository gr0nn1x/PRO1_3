// src/main/java/pro1/reports/report5/DepartmentExamsStatsReporting.java
package pro1.reports.report5;

import com.google.gson.Gson;
import pro1.DataSource;
import pro1.apiDataModel.ExamsList;
import pro1.reports.report5.reportDataModel.DepartmentExamsStats;

import java.util.stream.Collectors;

public class DepartmentExamsStatsReporting {
    public static DepartmentExamsStats GetReport(DataSource dataSource, String katedra) {
        var json = dataSource.getTerminyZkousek2(katedra);
        var examsList = new Gson().fromJson(json, ExamsList.class);

        long realized = examsList.items.stream()
                .filter(e -> e.obsazeni > 0)
                .count();

        var rooms = examsList.items.stream()
                .filter(e -> e.mistnost != null && !e.mistnost.isBlank())
                .map(e -> e.mistnost)
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        return new DepartmentExamsStats(realized, rooms);
    }
}