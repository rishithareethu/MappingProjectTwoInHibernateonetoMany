package com.kodnest.MappingProjectTwoInHibernateonetoMany;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Course c1 = new Course("Java");
        Course c2 = new Course("Python");
        Course c3 = new Course("C#");
        
        Student student = new Student("Omkar", "om@gmail.com", 7898023);
        
        List<Course> courses = new ArrayList<Course>();
        courses.add(c1);
        courses.add(c2);
        courses.add(c3);
        
        for (Course c : courses) {
            c.setStudent(student);
        }
        
        student.setRef(courses);
        
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session =  factory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(student);
        transaction.commit();
        session.close();
        factory.close();
    }
}
