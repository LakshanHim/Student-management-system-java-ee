package lk.students.students_manamts_service.util;

import lk.students.students_manamts_service.dto.StudentsDto;
import lk.students.students_manamts_service.entity.Student;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.w3c.dom.events.Event;

public class DesSessionFactory {


    public static SessionFactory buildSessionFactory() {

        final StandardServiceRegistry registry = new StandardServiceRegistryBuilder ().build ();
        try {
            return new MetadataSources (registry).addAnnotatedClass (Student.class)
                        .buildMetadata ().buildSessionFactory ();
        } catch (Exception e) {

            StandardServiceRegistryBuilder.destroy (registry);
        }
        return null;
    }

}