package br.com.fiap.myday.entity;

import br.com.fiap.myday.entity.Habit;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "md_habit_record")
@Data
public class HabitRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateRecord;
    private Boolean done;

    @ManyToOne
    @JoinColumn(name = "habit_id")
    private Habit habit;
}