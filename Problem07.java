import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Student {
    int id;
    String name;
    String program;

    Student(int id, String name, String program) {
        this.id = id;
        this.name = name;
        this.program = program;
    }

    void display() {
        System.out.println("Student    -> ID: " + id + ", Name: " + name + ", Program: " + program);
    }
}

class Instructor {
    int id;
    String name;
    String department;
    String title;

    Instructor(int id, String name, String department, String title) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.title = title;
    }

    void display() {
        System.out.println("Instructor -> ID: " + id + ", Name: " + name
                + ", Dept: " + department + ", Title: " + title);
    }
}

class Course {
    int id;
    String syllabus;
    String title;
    String credits;
    String prerequisite;

    Course(int id, String syllabus, String title, String credits, String prerequisite) {
        this.id = id;
        this.syllabus = syllabus;
        this.title = title;
        this.credits = credits;
        this.prerequisite = prerequisite;
    }

    void display() {
        System.out.println("Course     -> ID: " + id + ", Title: " + title + ", Credits: " + credits
                + ", Prerequisite: " + prerequisite + ", Syllabus: " + syllabus);
    }
}

class CourseOffering {
    Student student;
    Instructor instructor;
    Course course;
    Date time;
    int sectionNo;
    int roomId;
    int year;
    String semester;

    CourseOffering(Student student, Instructor instructor, Course course,
                   Date time, int sectionNo, int roomId, int year, String semester) {
        this.student = student;
        this.instructor = instructor;
        this.course = course;
        this.time = time;
        this.sectionNo = sectionNo;
        this.roomId = roomId;
        this.year = year;
        this.semester = semester;
    }

    void display() {
        System.out.println("Offering   -> StudentID: " + student.id
                + ", InstructorID: " + instructor.id
                + ", CourseID: " + course.id
                + ", Time: " + time
                + ", Section: " + sectionNo
                + ", Room: " + roomId
                + ", Year: " + year
                + ", Semester: " + semester);
    }
}

public class Problem07 {
    static List<CourseOffering> offerings = new ArrayList<>();

    static void listCoursesOfStudent(Student s) {
        System.out.println("Courses taken by " + s.name + ":");
        for (CourseOffering o : offerings) {
            if (o.student.id == s.id) {
                System.out.println("  " + o.course.title + " (Instructor: " + o.instructor.name
                        + ", Room: " + o.roomId + ")");
            }
        }
    }

    static void listStudentsOfInstructor(Instructor i) {
        System.out.println("Students of " + i.name + ":");
        for (CourseOffering o : offerings) {
            if (o.instructor.id == i.id) {
                System.out.println("  " + o.student.name + " (" + o.course.title + ")");
            }
        }
    }

    static void listStudentsOfCourse(Course c) {
        System.out.println("Students enrolled in " + c.title + ":");
        for (CourseOffering o : offerings) {
            if (o.course.id == c.id) {
                System.out.println("  " + o.student.name);
            }
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student(1001, "Karim", "CSE");
        Student s2 = new Student(1002, "Rahim", "EEE");

        Instructor i1 = new Instructor(501, "Dr. Hasan", "CSE", "Professor");
        Instructor i2 = new Instructor(502, "Ms. Nila", "Math", "Lecturer");

        Course c1 = new Course(201, "OOP concepts, classes, inheritance", "Java OOP", "3", "CSE101");
        Course c2 = new Course(202, "Limits, derivatives, integrals", "Calculus", "3", "None");

        offerings.add(new CourseOffering(s1, i1, c1, new Date(), 1, 301, 2026, "S1"));
        offerings.add(new CourseOffering(s1, i2, c2, new Date(), 2, 302, 2026, "S1"));
        offerings.add(new CourseOffering(s2, i1, c1, new Date(), 1, 301, 2026, "S1"));

        s1.display();
        s2.display();
        i1.display();
        i2.display();
        c1.display();
        c2.display();
        System.out.println();

        for (CourseOffering o : offerings) {
            o.display();
        }
        System.out.println();

        listCoursesOfStudent(s1);
        listStudentsOfInstructor(i1);
        listStudentsOfCourse(c1);
    }
}

