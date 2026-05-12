package com.ibm.repository;

import org.springframework.data.repository.CrudRepository;

import com.ibm.entity.Student;

public interface StudentRepo extends CrudRepository<Student, Integer> {
	Student findByName(String name);
}