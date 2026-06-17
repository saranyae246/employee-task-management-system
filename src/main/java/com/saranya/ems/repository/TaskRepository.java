package com.saranya.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saranya.ems.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{

}
