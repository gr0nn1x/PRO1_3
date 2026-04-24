package pro1.reports.report4;

import com.google.gson.Gson;
import pro1.DataSource;
import pro1.apiDataModel.ThesisList;
import pro1.reports.report4.reportDataModel.ThesisDurationStat;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class ThesisDurationReporting {
    public static ThesisDurationStat[] GetReport(DataSource dataSource, String katedra, String[] years) {
        var result = new ArrayList<ThesisDurationStat>();

        for (String year : years) {
            var json = dataSource.getKvalifikacniPrace(year, katedra);
            var list = new Gson().fromJson(json, ThesisList.class);

            double avg = list.items.stream()
                    .filter(t -> t.datumZadani != null && t.datumZadani.isValid() &&
                            t.datumOdevzdani != null && t.datumOdevzdani.isValid())
                    .mapToLong(t -> ChronoUnit.DAYS.between(
                            t.datumZadani.toLocalDate(),
                            t.datumOdevzdani.toLocalDate()))
                    .average()
                    .orElse(0.0);

            result.add(new ThesisDurationStat(year, Math.round(avg)));
        }

        return result.toArray(new ThesisDurationStat[0]);
    }
}
