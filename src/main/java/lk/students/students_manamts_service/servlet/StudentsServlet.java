package lk.students.students_manamts_service.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.students.students_manamts_service.dto.StudentsDto;
import lk.students.students_manamts_service.service.impl.StudentsSerivceImpl;

import java.io.IOException;

@WebServlet(name = "studentsApi", value = "/students/*")

public class StudentsServlet extends HttpServlet {

    private final ObjectMapper objectMapper;
    private final StudentsSerivceImpl studentsSerivce;



    public StudentsServlet() {
        this.objectMapper = new ObjectMapper ();
        this.studentsSerivce = new StudentsSerivceImpl ();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println ("do get");

        int id = Integer.parseInt (getInitParameter ("id"));

        String pathInfo = req.getPathInfo ();

        switch (pathInfo) {
            case "/byId":
                StudentsDto byId = studentsSerivce.getStudentById (id);
                if (byId != null) {
                    resp.getWriter ().println (objectMapper.writeValueAsString (byId));
                } else {
                    resp.getWriter ().println ("Student not found");
                }
                break;

            case "/all":
                resp.getWriter ().println (objectMapper.writeValueAsString (studentsSerivce.getAllStudents ()));
                break;

            default:
                resp.getWriter ().println ("Endpoint not found");
                break;
        }
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println ("do post");


        int id = Integer.parseInt (req.getParameter ("id"));
        String name = req.getParameter ("name");
        double gpu = Double.parseDouble (req.getParameter ("gpu"));

        StudentsDto studentsDto = new StudentsDto ();


        studentsDto.setId ((id));
        studentsDto.setName (name);
        studentsDto.setGpu ((gpu));

        StudentsSerivceImpl studentsSerivceImpl = new StudentsSerivceImpl ();
        studentsSerivceImpl.addStudent (new StudentsDto (id, name, gpu));


        resp.setStatus (HttpServletResponse.SC_CREATED);
        objectMapper.writeValue (resp.getWriter (), "Successful save to data ");


    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println ("doPut");

        int id = Integer.parseInt (req.getParameter ("id"));
        String name = req.getParameter ("name");
        double gpu = Double.parseDouble (req.getParameter ("gpu"));


        StudentsSerivceImpl studentsSerivceImpl = new StudentsSerivceImpl ();
        studentsSerivceImpl.updateStudent (new StudentsDto (id, name, gpu));

        resp.setStatus (HttpServletResponse.SC_NO_CONTENT);
        resp.getWriter ().write ("Successfully updated student data");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println ("do delete");

        int id = Integer.parseInt (req.getParameter ("id"));

        StudentsSerivceImpl studentsSerivceImpl = new StudentsSerivceImpl ();
        studentsSerivceImpl.deleteStudent (id);  // Call the delete operation

        resp.setStatus (HttpServletResponse.SC_NO_CONTENT);  // Return success status
        resp.getWriter ().write ("Successfully deleted student data");
    }


}
