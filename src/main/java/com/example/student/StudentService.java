package com.example.student;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    // 1. Save students
    public Student saveStudent(Student s) {
        return repo.save(s);
    }

    // 2. all students 
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // 3. one student using id
    public Student getStudentById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id: "+ id));
    }

    // 4. Delete student using id
    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
    //5.update student using id
    public Student updateStudent(Long id,Student updated){
        Student s = repo.findById(id).orElse(null);
        if(s!=null){
            s.setName(updated.getName());
            s.setMarks(updated.getMarks());
            return repo.save(s);
        }
        return null;
    }

    // 6. Marks Logic for pass/fail
    public String checkResult(Long id) {
        Student s = repo.findById(id).orElse(null);
        if (s != null) {
            if (s.getMarks() >= 35) {
                return s.getName() + " - PASS, Marks: " + s.getMarks();
            } else {
                return s.getName() + " - FAIL, Marks: " + s.getMarks();
            }
        }
        // if no student found 
        return "Student not found!";
    }
    public List<Student> searchStudents(String name) {
    return repo.findByNameContainingIgnoreCase(name);
}
}
