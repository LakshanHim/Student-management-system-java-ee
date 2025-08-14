package lk.students.students_manamts_service.service.impl;

import lk.students.students_manamts_service.convoter.StudentsMapper;
import lk.students.students_manamts_service.dto.StudentsDto;
import lk.students.students_manamts_service.entity.Student;
import lk.students.students_manamts_service.service.StudentsService;
import lk.students.students_manamts_service.util.DesSessionFactory;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.ArrayList;
import java.util.List;

public class StudentsSerivceImpl implements StudentsService {

    @Override
    public StudentsDto addStudent(StudentsDto studentsDto) {

        SessionFactory sessionFactory = DesSessionFactory.buildSessionFactory ();
        Session session = sessionFactory.openSession ();
        session.beginTransaction ();
//        dto to entity
        Student student = StudentsMapper.convertToEntity (studentsDto);
        session.persist (student);
        session.getTransaction ().commit ();


        return studentsDto;
    }

    @Override
    public StudentsDto updateStudent(StudentsDto studentsDto) {


        SessionFactory sessionFactory = DesSessionFactory.buildSessionFactory ();

        try (Session session = sessionFactory.openSession ()) {
            session.beginTransaction ();


            Student student = session.get (Student.class, studentsDto.getId ());
            if (student != null) {

                student.setName (studentsDto.getName ());
                student.setGpu (studentsDto.getGpu ());


                session.persist (student);

                session.getTransaction ().commit ();

            } else {
                System.out.println ("Student with the given ID not found.");
            }
        } catch (Exception e) {
            e.printStackTrace ();
            throw e;
        }

        return studentsDto;
    }

    @Override
    public StudentsDto deleteStudent(int id) {

        SessionFactory sessionFactory = DesSessionFactory.buildSessionFactory ();
        try (Session session = sessionFactory.openSession ()) {
            session.beginTransaction ();

            Student student = session.get (Student.class, id);
            if (student != null) {
                session.delete (student);
                session.getTransaction ().commit ();
            } else {
                System.out.println ("Student with the given ID not found.");
            }
        } catch (Exception e) {
            e.printStackTrace ();
        }

        return deleteStudent (id);
    }


    @Override
    public List<StudentsDto> getAllStudents() {

        SessionFactory sessionFactory = DesSessionFactory.buildSessionFactory ();
        Session session = sessionFactory.openSession ();
        session.beginTransaction ();

        List<Student> students = session.createQuery ("from Student").list ();
        session.getTransaction ().commit ();
        List<StudentsDto> studentsDtos = new ArrayList<> ();
        for (Student student : students) {
            StudentsDto studentsDto = new StudentsDto ();
            studentsDto.setId (student.getId ());
            studentsDto.setName (student.getName ());
            studentsDtos.add (studentsDto);

        }

        return studentsDtos;
    }

    @Override
    public StudentsDto getStudentById(int id) {
        SessionFactory sessionFactory = DesSessionFactory.buildSessionFactory();
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Student student = session.get(Student.class, id);

            if (student != null) {
                StudentsDto studentDto = new StudentsDto();
                studentDto.setId(student.getId());
                studentDto.setName(student.getName());
                studentDto.setGpu(student.getGpu());
                return studentDto;
            } else {
                System.out.println("Student ID not found");
                return null;
            }
        }
    }

}
