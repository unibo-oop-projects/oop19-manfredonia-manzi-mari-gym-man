package gymman.employees;

import java.time.LocalDate;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CalendarService {
    private WorkShiftRepository shiftRepo;

    public CalendarService(WorkShiftRepository shiftRepo) {
        this.shiftRepo = shiftRepo;
    }

    public Stream<CalendarDay> getCalendar(LocalDate start) {
        return this.getCalendarFiltered(start, (w) -> true);
    }

    public Stream<CalendarDay> getCalendarForEmployee(Employee employee, LocalDate start) {
        return this.getCalendarFiltered(
            start,
            w -> w.getEmployeeId().equals(employee.getId())
        );
    }

    private Stream<CalendarDay> getCalendarFiltered(LocalDate start, Predicate<? super WorkShift> filter) {
        return Stream.iterate(start, d -> d.plusDays(1))
            .map(d ->
                CalendarDay.builder()
                    .date(d)
                    .shifts(
                        shiftRepo.getByDate(d).stream()
                            .filter(filter)
                            .collect(Collectors.toList())
                    )
                    .build()
            );
    }
}
