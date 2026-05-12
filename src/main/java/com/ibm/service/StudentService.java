package com.ibm.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ibm.dto.StudentDTO;
import com.ibm.entity.Student;
import com.ibm.repository.StudentRepo;

@Service
public class StudentService {

    @Autowired
    private StudentRepo repo;

    private StudentDTO mapToDTO(Student s) {
        return new StudentDTO(s.getId(), s.getName(), s.getEmail());
    }

    private Student mapToEntity(StudentDTO dto) {
        return new Student(dto.getId(), dto.getName(), dto.getEmail());
    }

    // ADD
    public StudentDTO add(StudentDTO dto) {
        return mapToDTO(repo.save(mapToEntity(dto)));
    }

    // GET ALL
    public List<StudentDTO> getAll() {
        return ((List<Student>) repo.findAll())
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // GET BY ID
    public StudentDTO getById(Integer id) {
        return repo.findById(id)
                .map(this::mapToDTO)
                .orElse(null);
    }

    // UPDATE
    public StudentDTO update(Integer id, StudentDTO dto) {
        Student existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(dto.getName());
            existing.setEmail(dto.getEmail());
            return mapToDTO(repo.save(existing));
        }
        return null;
    }

    // DELETE
    public String delete(Integer id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }

    // ONLY ONE SEARCH METHOD (allowed)
    public StudentDTO getByName(String name) {
        Student s = repo.findByName(name);
        return s != null ? mapToDTO(s) : null;
    }
}