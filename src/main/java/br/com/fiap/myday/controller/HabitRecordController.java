package br.com.fiap.myday.controller;

import br.com.fiap.myday.entity.Habit;
import br.com.fiap.myday.entity.HabitRecord;
import br.com.fiap.myday.repository.HabitRecordRepo;
import br.com.fiap.myday.repository.HabitRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/records")
@RequiredArgsConstructor
public class HabitRecordController {

    private final HabitRecordRepo recordRepo;
    private final HabitRepo habitRepo;

    @PostMapping("/{habitId}")
    public void check(@PathVariable Long habitId) {
        Habit habit = habitRepo.findById(habitId).orElseThrow();

        HabitRecord record = new HabitRecord();
        record.setHabit(habit);
        record.setDateRecord(LocalDate.now());
        record.setDone(true);

        recordRepo.save(record);
    }
}
