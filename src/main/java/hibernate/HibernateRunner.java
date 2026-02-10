package hibernate;


import hibernate.converter.BirthdayConverter;
import hibernate.entity.*;
import hibernate.util.HibernateUtil;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Slf4j
public class HibernateRunner {

    public static void main(String[] args) {

        try (SessionFactory sessionFactory = HibernateUtil.buildSessionFactory()) {
            try (Session session = sessionFactory.openSession()) {
                session.beginTransaction();

                /*
                Задание 2:

                Course course = session.createQuery(
                                "SELECT c FROM Course c WHERE c.name = :courseName",
                                Course.class
                        )
                        .setParameter("courseName", "Java Enterprise")
                        .uniqueResult();

                    List<Student> students = course.getStudents();

                    System.out.println("Студенты курса '" + course.getName() + "':");
                    for (Student student : students) {
                        System.out.println("  - " + student.getName());
                    }
*/
                /*
                Задание 4

                int minEstimation = 6;
                List<StudentProfile> lowProfiles = session.createQuery(
                                "FROM StudentProfile sp WHERE sp.estimation < :minEstimation",
                                StudentProfile.class
                        )
                        .setParameter("minEstimation", minEstimation)
                        .getResultList();


                for (StudentProfile profile : lowProfiles) {
                    session.remove(profile);
                }
                 */
/*
         Задание 5
                Student student = Student.builder()
                        .name("Sergey").build();

                Course course = session.get(Course.class, 1L);
                course.addStudent(student);

                session.persist(student);
 */
                /*
       Задание 6
                Course course = session.get(Course.class, 1L);
                session.remove(course);
                 */



                session.getTransaction().commit();
            }
        } catch (Exception e) {
            log.error("Exception occurred: ", e);
            throw e;
        }
    }
}
