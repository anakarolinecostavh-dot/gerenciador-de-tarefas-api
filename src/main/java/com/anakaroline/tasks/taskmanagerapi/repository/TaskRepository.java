package com.anakaroline.tasks.taskmanagerapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.anakaroline.tasks.taskmanagerapi.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

}