package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.TaskStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void saveTask_shouldPersistToDatabase() {
        Task task = new Task();
        task.setTitle("Integration Test Task");
        task.setStatus(TaskStatus.PENDING);

        Task savedTask = taskRepository.save(task);

        assertNotNull(savedTask.getId());
        assertEquals("Integration Test Task", savedTask.getTitle());
    }

    @Test
    void findById_shouldReturnTask() {
        Task task = new Task();
        task.setTitle("Find Me");
        Task savedTask = taskRepository.save(task);

        Optional<Task> foundTask = taskRepository.findById(savedTask.getId());

        assertTrue(foundTask.isPresent());
        assertEquals("Find Me", foundTask.get().getTitle());
    }
}
