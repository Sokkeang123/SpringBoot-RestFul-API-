package org.example.istdemorestfullapi.controller;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.example.istdemorestfullapi.model.Student;
import org.example.istdemorestfullapi.model.dto.StudentRequest;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
//@RequiredArgsConstructor
@RequestMapping("api/v1/students")
public class StudentController {
    List<Student> studentList = new ArrayList<>();

    public StudentController() {
        // Add sample student data
        studentList.add(new Student(1, "John Doe", "Female","btb"));
        studentList.add(new Student(2, "Jane Smith", "Male","kps"));
        studentList.add(new Student(3, "Michael Brown", "Male","pp"));
    }

    @GetMapping
    public List<Student> getStudents(){
        return studentList;
    }

    //http://localhost:8080/api/v1/students/1 so ID is uniq so we use @PathVariable
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id){
       for(Student student : studentList){
           if(student.getId().equals(id)){
               return student;
           }
       }
        return null;
    }
    // Example: GET http://localhost:8080/api/v1/students/pob?pob=kps
    @GetMapping("/pob")
    public List<Student> searchStudentByPOB(@RequestParam String pob) {
        List<Student> result = new ArrayList<>();

        for (Student student : studentList) {
            if (student.getPlaceOfBirth().toLowerCase().contains(pob.toLowerCase())) {
                result.add(student);
            }
        }

        return result;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student){
        studentList.add(student);

        return student;
    }

    @PutMapping("/{id}")
    //Update ជា Object Student
    public Student updateStudentById(@PathVariable Integer id,
                                     @RequestBody StudentRequest studentRequest){
        for(Student s: studentList){
            if(s.getId().equals(id)){
                s.setName(studentRequest.getName());
                s.setGender(studentRequest.getGender());
                s.setPlaceOfBirth(studentRequest.getPlaceOfBirth());
                return s;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteStudentById(@PathVariable Integer id){

        for(Student s: studentList){
            if(s.getId().equals(id)){
                studentList.remove(s);
                return String.format("Deleted student with id %d", id);
            }
        }
        return "Student not founded";

    }

}
