package lk.students.students_manamts_service.service;

import lk.students.students_manamts_service.dto.StudentsDto;

import java.util.List;

public interface StudentsService {

    StudentsDto addStudent(StudentsDto studentsDto);
    StudentsDto updateStudent(StudentsDto studentsDto);
    StudentsDto deleteStudent( int id );
    List<StudentsDto> getAllStudents();
    StudentsDto getStudentById(int id);

}
