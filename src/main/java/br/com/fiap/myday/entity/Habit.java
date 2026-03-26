package br.com.fiap.myday.entity;

import br.com.fiap.myday.entity.User;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "md_habit")
@Data
public class Habit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}