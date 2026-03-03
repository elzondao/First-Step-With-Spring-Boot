package com.example.learningspring.service;

import com.example.learningspring.model.TaskItem;
import com.example.learningspring.repository.TaskItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskItemRepository taskItemRepository;

    public TaskService(TaskItemRepository taskItemRepository) {
        this.taskItemRepository = taskItemRepository;
    }

    @Transactional(readOnly = true)
    public List<TaskItem> findAll() {
        return taskItemRepository.findAllByOrderByIdDesc();
    }

    @Transactional(readOnly = true)
    public Optional<TaskItem> findById(Long id) {
        return taskItemRepository.findById(id);
    }

    @Transactional
    public TaskItem create(String title, String description, Boolean completed) {
        TaskItem taskItem = new TaskItem();
        taskItem.setTitle(title);
        taskItem.setDescription(description);
        taskItem.setCompleted(Boolean.TRUE.equals(completed));
        return taskItemRepository.save(taskItem);
    }

    @Transactional
    public Optional<TaskItem> update(Long id, String title, String description, Boolean completed) {
        return taskItemRepository.findById(id)
                .map(existingTaskItem -> {
                    existingTaskItem.setTitle(title);
                    existingTaskItem.setDescription(description);
                    existingTaskItem.setCompleted(Boolean.TRUE.equals(completed));
                    return taskItemRepository.save(existingTaskItem);
                });
    }

    @Transactional
    public boolean delete(Long id) {
        if (!taskItemRepository.existsById(id)) {
            return false;
        }

        taskItemRepository.deleteById(id);
        return true;
    }
}