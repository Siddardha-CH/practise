package com.attendance.attendance.service;


import com.attendance.attendance.model.Student;
import com.attendance.attendance.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepository studentRepository;

    public Student createStudent(Student student) {
        if (studentRepository.existsByRollNumber(student.getRollNumber())) {
            throw new RuntimeException("roll exists");
        }if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("mail exists");
        }
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("no on exists"));
    }
    public Student updateStudent(Long id, Student updated) {
        return studentRepository.findById(id).map(old -> {
            old.setName(updated.getName());
            old.setEmail(updated.getEmail());
            old.setPhone(updated.getPhone());;
            old.setDepartment(updated.getDepartment());
            old.setYear(updated.getYear());
            old.setRollNumber(updated.getRollNumber());
            return studentRepository.save(old);
        }).orElseThrow(() -> new RuntimeException("no id found"));
    }
        public void deleteStudent(Long id) {
            if (!studentRepository.existsById(id)) {
                throw new RuntimeException("no id found");
            }
            studentRepository.deleteById(id);
        }
    
}
