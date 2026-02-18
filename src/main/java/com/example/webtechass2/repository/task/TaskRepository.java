package com.example.webtechass2.repository.task;

import com.example.webtechass2.model.task.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByCompleted(boolean completed);

    List<Task> findByPriority(String priority);

    List<Task> findByDueDate(String dueDate);
}
