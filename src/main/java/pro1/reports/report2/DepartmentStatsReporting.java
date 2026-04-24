package pro1.reports.report2;

import com.google.gson.Gson;
import pro1.DataSource;
import pro1.apiDataModel.ActionsList;
import pro1.reports.report2.reportDataModel.DepartmentStats;

public class DepartmentStatsReporting {
    public static DepartmentStats GetReport(DataSource dataSource, String rok, String katedra) {
        var actionsListJson = dataSource.getRozvrhByKatedra(rok, katedra);
        var actionsList = new Gson().fromJson(actionsListJson, ActionsList.class);
        return new DepartmentStats(
                maxActionStudentsCount(actionsList),
                emptyActionsCount(actionsList),
                maxTeacherScore(actionsList)
        );
        // TODO 2.5: Oprav testovací data
    }

    private static long maxActionStudentsCount(ActionsList actionsList) {
        // TODO 2.0: Doplň potřebné atributy do třídy apiDataModel.Action
        // TODO 2.1: Doplň: maximální počet přihlášených studentů na rozvrhové akci
        return actionsList.items.stream().mapToLong(a -> a.studentCount).max().orElse(0);

    }

    private static long emptyActionsCount(ActionsList actionsList) {
        // TODO 2.2: Doplň: počet rozvrhových akcí s 0 studenty
        return actionsList.items.stream().filter(a -> a.studentCount == 0).count();
    }


    private static long maxTeacherScore(ActionsList actionsList) {
        // TODO 2.4: Doplň: nejvyšší výsledek dosažený metodou teacherScore mezi všemi učiteli ve vstupních datech
        var teacherIds = actionsList.items.stream().mapToLong(a -> a.teacherId).distinct();
        var max = teacherIds.map(id -> teacherScore(id,actionsList)).max();
        return max.orElse(0);
    }

    private static long teacherScore(long teacherId, ActionsList actionsList) {
        // TODO 2.3: Doplň pomocnou metodu - součet všech přihlášených studentů na akcích daného učitele
        return actionsList.items.stream().filter(a -> a.teacherId == teacherId).mapToLong(a -> a.studentCount).sum();

    }
}
