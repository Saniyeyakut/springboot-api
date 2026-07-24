package com.saniyeyakut.springbootapi.service;
import com.saniyeyakut.springbootapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import com.saniyeyakut.springbootapi.entity.Student;
import  java.util.List;
import com.saniyeyakut.springbootapi.exception.StudentNotFoundException;

@Service
    public class StudentService {

        private final StudentRepository studentRepository;

        public StudentService(StudentRepository studentRepository) {
            this.studentRepository = studentRepository;
        }
        public List<Student>getAllStudents(){
            return
           studentRepository.findAll();
        }
        public Student saveStudent(Student student){
            return
                    studentRepository.save(student);
        }
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElse(null);
    }
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = studentRepository.findById(id).orElse(null);

        if (existingStudent != null) {
            existingStudent.setAd(student.getAd());
            existingStudent.setSoyad(student.getSoyad());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setYas(student.getYas());
            existingStudent.setBolum(student.getBolum());
            existingStudent.setEnSevdigiDers(student.getEnSevdigiDers());
            existingStudent.setAgno(student.getAgno());
            existingStudent.setOgrenciNo(student.getOgrenciNo());

            return studentRepository.save(existingStudent);
        }

        return null;
    }

        }





