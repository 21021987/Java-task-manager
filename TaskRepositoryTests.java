package com.example.taskmanager;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class TaskRepositoryTests {

    @Autowired
    TaskRepository repo;

    @Test
    void saveAndFind() {
        Task t = new Task("Sample");
        Task saved = repo.save(t);
        assertThat(repo.findById(saved.getId())).isPresent();
    }
}
