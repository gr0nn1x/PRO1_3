package pro1.apiDataModel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateModel {
    public String value;

    public boolean isValid() {
        return value != null && !value.isBlank();
    }

    public LocalDate toLocalDate() {
        String datePart = value.split(" ")[0];
        var formatter = DateTimeFormatter.ofPattern("d.M.yyyy");
        return LocalDate.parse(datePart, formatter);
    }
}
