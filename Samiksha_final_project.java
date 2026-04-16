import java.util.*;

class Student {
    int id;
    String name, email;

    Student(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String toString() {
        return id + " " + name + " " + email;
    }
}

class Course {
    int id;
    String name;
    double fee;

    Course(int id, String name, double fee) {
        this.id = id;
        this.name = name;
        this.fee = fee;
    }
}

class InvalidFeeException extends Exception {
    InvalidFeeException(String msg) {
        super(msg);
    }
}

public class AllCode {
    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer, Student> students = new HashMap<>();
    static HashMap<Integer, Course> courses = new HashMap<>();
    static HashMap<Integer, ArrayList<Course>> enroll = new HashMap<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1 Add Student 2 Add Course 3 Enroll 4 View Students 5 View Enroll 6 Process 7 Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> addStudent();
                case 2 -> addCourse();
                case 3 -> enroll();
                case 4 -> students.values().forEach(System.out::println);
                case 5 -> viewEnroll();
                case 6 -> process();
                case 7 -> System.exit(0);
            }
        }
    }

    static void addStudent() {
        System.out.print("ID:");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Name:");
        String name = sc.nextLine();
        System.out.print("Email:");
        String email = sc.nextLine();
        students.put(id, new Student(id, name, email));
    }

    static void addCourse() {
        try {
            System.out.print("ID:");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Name:");
            String name = sc.nextLine();
            System.out.print("Fee:");
            double fee = sc.nextDouble();
            if (fee < 0)
                throw new InvalidFeeException("Fee invalid");
            courses.put(id, new Course(id, name, fee));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void enroll() {
        System.out.print("Student ID:");
        int sid = sc.nextInt();
        System.out.print("Course ID:");
        int cid = sc.nextInt();
        enroll.putIfAbsent(sid, new ArrayList<>());
        enroll.get(sid).add(courses.get(cid));
    }

    static void viewEnroll() {
        for (int sid : enroll.keySet()) {
            System.out.println(students.get(sid).name);
            for (Course c : enroll.get(sid)) {
                System.out.println("- " + c.name);
            }
        }
    }

    static void process() {
        new Thread(() -> {
            System.out.println("Processing...");
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
            }
            System.out.println("Done");
        }).start();
    }
}
