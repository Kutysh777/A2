public class Main {
    public static void main(String[] args) {
       DatabaseConnection.connect();

        System.out.println("\n==== LIST OF STUDENTS ====\n");


        Student Student_1  = new Student(4, "Alisher",  "254332@astanait.edu.kz","Qwerty1234", 4.0f,"Software Engineering");
        Student Student_2 = new Student(13, "Kuttybay", "254789@astanait.edu.kz", "Qwerty7894", 3.33f,"Software Engineering");
        Student Student_3 = new Student(8, "Aikyn", "254852@astanait.edu.kz", "Qwerty4563",3.67f,"Computer Science");
        Student Student_4 = new Student(17, "Serzhan", "254258@astanait.edu.kz", "Qwerty4543",2.0f,"Multimedia Technology");

        System.out.println(Student_1);
        System.out.println(Student_2);
        System.out.println(Student_3);
        System.out.println(Student_4);

        System.out.println("\n==== LIST OF TEACHER ====\n");
        Teacher T1 = new Teacher(1, "Orazova Arailym", "Arailym.Orazova@astanait.edu.kz", "Zxcvbnm1234","Object-Oriented Programming");
        Teacher T2 = new Teacher(2, "Sabyrzhan Syrym", "syrym.sabyrzhan@astanait.edu.kz","Zxcvbnm4563", "Introduction to Programming");
        Teacher T3 = new Teacher(3, "Ussipbayev Amirbek", "Amirbek.Ussipbayev@astanait.edu.kz","Zxcvbnm8523", "Calculus 1");
        Teacher T4 = new Teacher(4, "Ormanova Assel", "a.ormanova@astanait.edu.kz","Zxcvbnm7852", "Foreign language 1");

        System.out.println(T1);
        System.out.println(T2);
        System.out.println(T3);
        System.out.println(T4);

        System.out.println("\n==== LIST OF INSTITUTION ====\n");
        Institution I1 = new Institution();
        I1.setValues("Astana IT University", "Astana", "University", 2019);
        System.out.println(I1);

        System.out.println("\n==== COMPARISON BY MAJOR ====\n");

        System.out.print("Most popular major:");

        Student[] students = {Student_1, Student_2, Student_3, Student_4};
        int SE = 0;
        int MT = 0;
        int IT = 0;
        for (int i = 0; i < students.length; i++) {

            if (students[i].getMajor().equals("Software Engineering")) {
                SE += 1;
            } else if (students[i].getMajor().equals("Multimedia Technology")) {
                MT += 1;
            } else if (students[i].getMajor().equals("Computer Science")) {
                IT += 1;
            }
        }
        if (SE > MT && SE > IT) {
            System.out.println("Software Engineering  Students:" + SE);
        } else if (MT > SE && MT > IT) {
            System.out.println("Multimedia Technology  Students:" + MT);
        } else if (IT > SE && IT > MT) {
            System.out.println("Computer Science  Students:" + IT);
        } else if (SE == MT && SE == IT) {
            System.out.println("total number of students major equal Students:" + SE);
        }
//        StudentDAO.addStudent(Student_1);
//        StudentDAO.addStudent(Student_2);
//        StudentDAO.addStudent(Student_3);
//        StudentDAO.addStudent(Student_4);
//        TeacherDAO.addTeacher(T1);
//        TeacherDAO.addTeacher(T2);
//        TeacherDAO.addTeacher(T3);
//        TeacherDAO.addTeacher(T4);
        T1.setTeaching_disciplines("Advanced OOP");
        TeacherDAO.updateTeacher(T1);
    }
    }



