package com.cjc.ims.service;

import com.cjc.ims.model.Batch;
import com.cjc.ims.model.Course;
import com.cjc.ims.model.Faculty;
import com.cjc.ims.model.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KarveNagar implements Cjc {
    Scanner sc = new Scanner(System.in);

    //    Courses
    List<Course> courseList = new ArrayList<>();
    Course course = new Course();

    //    Add course
    @Override
    public void addCourse() {
        System.out.print("Enter Course Id : ");
        int courseId = sc.nextInt();
        course.setCourseId(courseId);

        System.out.print("Enter Course Name : ");
        String courseName = sc.next() + sc.nextLine();
        course.setCourseName(courseName);

        courseList.add(course);

        System.out.println("Course Added Successfully");
        System.out.println();
    }

    //    View Course
    @Override
    public void viewCourse() {
        System.out.println("Course Details");
        for (Course c : courseList) {
            System.out.println("Course Id: " + c.getCourseId() + " Course Name: " + c.getCourseName());
        }
        System.out.println();
    }

    //    Faculty
    List<Faculty> facultyList = new ArrayList<>();
    Faculty faculty = new Faculty();

    @Override
    public void addFaculty() {
        System.out.print("Enter Faculty Id : ");
        int facultyId = sc.nextInt();
        faculty.setFacultyId(facultyId);

        System.out.print("Enter Faculty Name : ");
        String facultyName = sc.next() + sc.nextLine();
        faculty.setFacultyName(facultyName);

        System.out.println("Select Course");
        viewCourse();
        int courseId = sc.nextInt();

        for (Course c : courseList) {
            if (c.getCourseId() == courseId) {
                faculty.setCourse(c);
            }
        }

        facultyList.add(faculty);

        System.out.println("Faculty Added Successfully");
        System.out.println();
    }

    //  View Faculty
    @Override
    public void viewFaculty() {
        System.out.println("Faculty Details");
        for (Faculty f : facultyList) {
            System.out.println("Faculty Id: " + f.getFacultyId() + " Faculty Name: " + f.getFacultyName() + " Course: " + f.getCourse().getCourseName());
        }
        System.out.println();
    }

    //    Batch
    List<Batch> batchList = new ArrayList<>();
    Batch batch = new Batch();

    //    Add Batch
    @Override
    public void addBatch() {
        System.out.print("Enter Batch Id: ");
        int batchId = sc.nextInt();
        batch.setBatchId(batchId);

        System.out.print("Enter Batch Id: ");
        String batchName = sc.next() + sc.nextLine();
        batch.setBatchName(batchName);

        System.out.println("Select Faculty");
        viewFaculty();
        int facultyId = sc.nextInt();

        for (Faculty f : facultyList) {
            if (f.getFacultyId() == facultyId) {
                batch.setFaculty(f);
            }
        }

        batchList.add(batch);
        System.out.println("Batch Added Successfully");
        System.out.println();
    }

    //  view Batch
    @Override
    public void viewBatch() {
        System.out.println("Batch Details");
        for (Batch b : batchList) {
            System.out.println("Batch Id: " + b.getBatchId() + " Batch Name: " + b.getBatchName() + " Faculty: " + b.getFaculty().getFacultyName());
        }
        System.out.println();
    }

    //    Add Student
    List<Student> studentList = new ArrayList<>();
    Student student = new Student();

    @Override
    public void addStudent() {
        System.out.print("Enter Student Id: ");
        int studentId = sc.nextInt();
        student.setStudentId(studentId);

        System.out.print("Enter Student Id: ");
        String studentName = sc.next() + sc.nextLine();
        student.setStudentName(studentName);

        System.out.println("Select Batch");
        viewBatch();
        int batchId = sc.nextInt();

        for (Batch b : batchList) {
            if (b.getBatchId() == batchId) {
                student.setBatch(b);
            }
        }

        studentList.add(student);
        System.out.println("Student Added Successfully");
        System.out.println();
    }

    //    View Student
    @Override
    public void viewStudent() {
        System.out.println("students Data");
        for (Student s : studentList) {
            System.out.println("Student Id: " + s.getStudentId() + " Student Name: " + s.getStudentName() + " Batch Name: " + s.getBatch().getBatchName());
        }
        System.out.println();
    }
}
