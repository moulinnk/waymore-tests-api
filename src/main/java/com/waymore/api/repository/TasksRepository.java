package com.waymore.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.waymore.api.domain.Task;

@Repository
public interface TasksRepository extends JpaRepository<Task, Long> {

}
