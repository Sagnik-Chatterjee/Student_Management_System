package com.example.studentManager.repository;

import com.example.studentManager.model.School;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SchoolRepo extends JpaRepository<School,Integer> {
}
