package gymman.employees;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

public class WorkShift extends BaseEntity {
    @Getter private String employeeId;
    @Getter private Optional<DayOfWeek> weekDay = Optional.empty();
    @Getter private Optional<LocalDate> date = Optional.empty();
    @Getter private LocalTime timeStart;
    @Getter private LocalTime timeEnd;
    @Getter private String comment = "";

    private WorkShift() {}

    public boolean isRecurring() {
        return this.weekDay.isPresent();
    }

    @Builder
    public static WorkShift of(
        String id,
        @NonNull String employeeId,
        DayOfWeek weekDay,
        LocalDate date,
        @NonNull LocalTime timeStart,
        @NonNull LocalTime timeEnd,
        String comment
    ) {
        WorkShift shift = new WorkShift();

        if (id != null) {
            shift.id = id;
        }

        shift.employeeId = employeeId;

        if (weekDay != null && date != null) {
            throw new InvalidTimeException("Cannot set both weekDay and date");
        }

        if (weekDay == null && date == null) {
            throw new InvalidTimeException("One of weekDay or date must be set");
        }

        if (weekDay != null) {
            shift.weekDay = Optional.of(weekDay);
        }

        if (date != null) {
            shift.date = Optional.of(date);
        }

        if (timeEnd.isBefore(timeStart)) {
            throw new InvalidTimeException("End time cannot be before Start time");
        }

        shift.timeStart = timeStart;
        shift.timeEnd = timeEnd;
        shift.comment = comment;

        return shift;
    }
}
