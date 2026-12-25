package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.Timetable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface TimetableRepository extends JpaRepository<Timetable, Long> {

    List<Timetable> findByClassId(Long classId);

    List<Timetable> findByFacultyId(Long facultyId);

    List<Timetable> findByDate(LocalDate date);

    // Check for scheduling conflicts
    List<Timetable> findByFacultyIdAndDateAndStartTimeLessThanAndEndTimeGreaterThan(
            Long facultyId,
            LocalDate date,
            LocalTime endTime,
            LocalTime startTime
    );
}
