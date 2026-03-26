package br.com.fiap.myday.controller;

import br.com.fiap.myday.entity.Habit;
import br.com.fiap.myday.entity.User;
import br.com.fiap.myday.service.HabitService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/habits")
@RequiredArgsConstructor
public class HabitController {

    private final HabitService service;

    @GetMapping
    public List<Habit> get(Authentication auth) {
        User user = (User) auth.getPrincipal();
        return service.getByUser(user);
    }

    @PostMapping
    public Habit create(@RequestBody Habit habit, Authentication auth) {
        User user = (User) auth.getPrincipal();
        habit.setUser(user);
        return service.save(habit);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
