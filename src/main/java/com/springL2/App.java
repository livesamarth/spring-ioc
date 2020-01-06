package com.springL2;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(Config.class);
        Test t1 = ctx.getBean(Test.class);
        List<Test> l1 = new ArrayList<Test>();
        t1.setTestId("T001");
        t1.setTestTitle("Core Java Test");
        t1.setTestMarks(100);
        l1.add(t1);
        List<Test> l2 = new ArrayList<Test>();
        Test t2 = ctx.getBean(Test.class);
        t2.setTestId("T002");
        t2.setTestTitle("C++ Test");
        t2.setTestMarks(98);
        l2.add(t1);
        l2.add(t2);
        
        Student s1 = ctx.getBean(Student.class);
        s1.setStudentId("S001");
        s1.setStudentName("Samarth");
        s1.setStudentTest(l1);
        
        Student s2 = ctx.getBean(Student.class);
        s2.setStudentId("S002");
        s2.setStudentName("Saad");
        s2.setStudentTest(l2);
        
        System.out.println(s1);
        System.out.println(s2);

    }
}
