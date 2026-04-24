package pro1.reports.report3;

import com.google.gson.Gson;
import pro1.DataSource;
import pro1.apiDataModel.ActionsList;
import pro1.reports.report3.reportDataModel.WeekdayStat;

import java.util.ArrayList;

public class DepartmentWeekdaysReporting {
    public static WeekdayStat[] GetReport(DataSource dataSource, String rok, String katedra, String[] days) {
        var actionsListJson = dataSource.getRozvrhByKatedra(rok, katedra);
        var actionsList = new Gson().fromJson(actionsListJson, ActionsList.class);

        var result = new ArrayList<WeekdayStat>();

        for (String day : days) {
            long count = actionsList.items.stream()
                    .filter(a -> day.equals(a.weekday))
                    .count();
            result.add(new WeekdayStat(day, count));
        }

        return result.toArray(new WeekdayStat[0]);
    }
}