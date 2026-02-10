package hibernate;

import hibernate.entity.*;
import hibernate.util.HibernateUtil;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.Cleanup;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.sql.*;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class HibernateRunnerTest {


    @Test
    public void findCoursesByTrainer_ManyToMany() {
        @Cleanup var sessionFactory = HibernateUtil.buildSessionFactory();
        @Cleanup var session = sessionFactory.openSession();
        session.beginTransaction();

        Trainer trainer = session.createQuery(
                        "SELECT t FROM Trainer t JOIN FETCH t.courses WHERE t.id = :id",
                        Trainer.class
                )
                .setParameter("id", 1L)
                .uniqueResult();

        session.getTransaction().commit();
    }

    @Test
    public void findTrainersByCourse_ManyToMany() {
        @Cleanup var sessionFactory = HibernateUtil.buildSessionFactory();
        @Cleanup var session = sessionFactory.openSession();
        session.beginTransaction();

        Course course = session.createQuery(
                        "SELECT c FROM Course c JOIN FETCH c.trainers WHERE c.id = :id",
                        Course.class
                )
                .setParameter("id", 1L)
                .uniqueResult();

        session.getTransaction().commit();
    }

    @Test
    public void saveCourseWithTrainers_ManyToMany() {
        @Cleanup var sessionFactory = HibernateUtil.buildSessionFactory();
        @Cleanup var session = sessionFactory.openSession();
        session.beginTransaction();

        Trainer trainer1 = session.get(Trainer.class, 1L); // Иван Петров
        Trainer trainer2 = session.get(Trainer.class, 2L); // Анна Сидорова

        Course course = Course.builder()
                .name("Kotlin Advanced")
                .trainers(List.of(trainer1, trainer2))  // ← устанавливаем связь
                .build();

        session.persist(course);

        session.getTransaction().commit();
    }

    @Test
    public void saveTrainerWithCourses_ManyToMany() {
        @Cleanup var sessionFactory = HibernateUtil.buildSessionFactory();
        @Cleanup var session = sessionFactory.openSession();
        session.beginTransaction();

        Course javaEnterprise = session.get(Course.class, 1L);
        Course javaCore = session.get(Course.class, 2L);

        Trainer trainer = Trainer.builder()
                .name("Иван Петров")
                .specialization("Java")
                .courses(List.of(javaEnterprise, javaCore))  // ← устанавливаем связь
                .build();

        session.persist(trainer);

        session.getTransaction().commit();
    }

    @Test
    public void checkManyToMany() {
        @Cleanup var sessionFactory = HibernateUtil.buildSessionFactory();
        @Cleanup var session = sessionFactory.openSession();
        session.beginTransaction();

        Chat chat = session.get(Chat.class, 1L);
        User user = session.get(User.class, 8L);
        UserChat userChat = UserChat.builder()
                .createdAt(Instant.now())
                .createdBy("Andrei").build();
        userChat.setChat(chat);
        userChat.setUser(user);

        session.persist(userChat);

        session.persist(chat);

        session.getTransaction().commit();
    }


    @Test
    public void checkOneToOne() {
        @Cleanup var sessionFactory = HibernateUtil.buildSessionFactory();
        @Cleanup var session = sessionFactory.openSession();
        session.beginTransaction();

        Company company = session.get(Company.class, 2);

        User user = User.builder()
                .username("ivan6@mail.ru")
                .build();

        Profile profile = Profile.builder()
                .language("RU")
                .street("Pobedy 1")
                .build();


        session.persist(user);
        profile.setUser(user);
        session.persist(profile);

        session.getTransaction().commit();
    }


    @Test
    public void checkOrphalRemoval() {
        @Cleanup var sessionFactory = HibernateUtil.buildSessionFactory();
        @Cleanup var session = sessionFactory.openSession();
        session.beginTransaction();

        Company company = session.get(Company.class, 2);
        company.getUsers().removeIf(user -> user.getId().equals(4));

        session.getTransaction().commit();
    }

    @Test
    public void addNewUserAndCompany() {
        @Cleanup var sessionFactory = HibernateUtil.buildSessionFactory();
        @Cleanup var session = sessionFactory.openSession();
        session.beginTransaction();

        Company company = Company.builder()
                .name("Yandex").build();

        User user = User.builder()
                .username("ivan3@mail.ru")
                .build();

        company.addUser(user);

        session.persist(company);

        session.getTransaction().commit();
    }

    @Test
    public void checkOneToMany() {
        @Cleanup var sessionFactory = HibernateUtil.buildSessionFactory();
        @Cleanup var session = sessionFactory.openSession();
        session.beginTransaction();

        var company = session.get(Company.class, 2);
        System.out.println(company.getUsers());

        session.getTransaction().commit();
    }


    @Test
    public void testHibernateApi() throws SQLException, IllegalAccessException {

     /*   var user = User.builder()
                .username("ivan1@mail.ru")
                .firstName("Ivan")
                .lastname("Ivanov")
                .birthDate(LocalDate.of(2000, 01, 01))
                .age(23)
                .build();
        var sql = """
                insert into
                %s
                (%s)
                values 
                (%s)
                """;

        var tableName = Optional.ofNullable(user.getClass().getAnnotation(Table.class))
                .map(table -> table.schema() + "." + table.name())
                .orElse(user.getClass().getName());

        Field[] fields = user.getClass().getDeclaredFields();
        var columnName = Arrays.stream(fields)
                .map(field -> Optional.ofNullable(field.getAnnotation(Column.class)).map(Column::name)
                        .orElse(field.getName())
                ).collect(Collectors.joining(", "));

        var columnValues = Arrays.stream(fields)
                .map(field -> "?")
                .collect(Collectors.joining(", "));

        Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/db-hibernate",
                "postgres", "aezakmi");
        PreparedStatement preparedStatement = connection
                .prepareStatement(sql.formatted(tableName, columnName, columnValues));

        for (int i = 0; i < fields.length; i++) {
            fields[i].setAccessible(true);
            preparedStatement.setObject(i + 1, fields[i].get(user));
        }

        preparedStatement.executeUpdate();
        preparedStatement.close();
        connection.close();

      */

    }


}