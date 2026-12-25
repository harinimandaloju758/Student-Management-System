package com.example.student;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.example.student.StudentService;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Student> getAll() {
        return service.getAllStudents();
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id){
        return service.getStudentById(id) ;
    }

    @PostMapping
    public Student create(@Valid@RequestBody Student student) {
        return service.saveStudent(student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
    }
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id,@Valid @RequestBody Student s){
        Student old = service.getStudentById(id);
        old.setName(s.getName());
        old.setEmail(s.getEmail());
        old.setCourse(s.getCourse());
        old.setMarks(s.getMarks());
        return service.saveStudent(old);
    }
    @GetMapping("/{id}/result")
    public String result(@PathVariable Long id){
        return service.checkResult(id);
    }
    @GetMapping("/search")
public List<Student> search(@RequestParam String name) {
    System.out.println("SEARCH VACHINDHI: [" + name + "] length=" + name.length());
    return service.searchStudents(name);
}
}