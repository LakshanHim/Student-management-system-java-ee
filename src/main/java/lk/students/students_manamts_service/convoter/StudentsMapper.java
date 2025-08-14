package lk.students.students_manamts_service.convoter;

import lk.students.students_manamts_service.dto.StudentsDto;
import lk.students.students_manamts_service.entity.Student;

public class StudentsMapper {

    public static Student convertToEntity(StudentsDto studentsDto) {
        if (studentsDto == null) {
            return null;
        }

        Student student = new Student ();
//        user.setFirstName (userDTO.getFirstName ());
//        user.setLastName (userDTO.getLastName ());
//        user.setEmail (userDTO.getEmail ());
        student.setId (studentsDto.getId ());
        student.setName (studentsDto.getName ());
        student.setGpu (studentsDto.getGpu ());

        return student;
    }

    public static StudentsDto convertToDTO(Student Student) {
        if (Student == null) {
            return null;
        }

        StudentsDto studentsDto = new StudentsDto ();
//        userDTO.setFirstName (user.getFirstName ());
//        userDTO.setLastName (user.getLastName ());
//        userDTO.setEmail (user.getEmail ());
        studentsDto.setId (Student.getId ());
        studentsDto.setName (Student.getName ());
        studentsDto.setGpu (Student.getGpu ());

        return studentsDto;
    }
}



