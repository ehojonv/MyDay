package br.com.fiap.myday.repository;

import br.com.fiap.myday.entity.Habit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HabitRepo extends JpaRepository<Habit, Long> {
    List<Habit> findByUserId(Long id);
}
