
import java.util.Scanner;

class Teacher {
    String teacher_name;
    int teacher_contact_number;
    String teacher_email;
    String teacher_subject;
    private String teacher_password;

    public Teacher(String name, String password, int contact_number, String email, String subject) {
        super(name, password);
        this.teacher_name = name;
        this.teacher_password = password;
        this.teacher_contact_number = contact_number;
        this.teacher_email = email;
        this.teacher_subject = subject;
    }

    public void setTeacher_password(String change_password) {
        this.teacher_password = change_password;
    }

    public String getPassword() {
        return teacher_password;
    }

    public void teacherDetails() {
        System.out.println("Teacher Name: " + teacher_name);
        System.out.println("Contact Number: " + teacher_contact_number);
        System.out.println("Email: " + teacher_email);
        System.out.println("Subject: " + teacher_subject);
    }

}

public class Main21 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Teacher[] teacher = new Teacher[10];
        int teacher_no = 0;
        System.out.print("1. Teacher Registration\n2. Teacher Login\n3. View all Teachers\n");
        int choice;
        do {
            System.out.print("Enter your choice: ");
            choice = in.nextInt();
            if (choice == 1) {
                System.out.print("Enter teacher name: ");
                String name = in.next();
                System.out.print("Enter teacher password: ");
                String password = in.next();
                System.out.print("Enter teacher contact number: ");
                int contact_number = in.nextInt();
                System.out.print("Enter teacher email: ");
                String email = in.next();
                System.out.print("Enter teacher subject: ");
                String subject = in.next();
                teacher[teacher_no] = new Teacher(name, password, contact_number, email, subject);
                teacher_no++;
            } else if (choice == 2) {
                System.out.print("Enter teacher name: ");
                String name = in.next();
                int n;
                System.out.print(
                        "1.change password\n2.change contact number\n3.change email\n4.change subject\n5.login\n");
                System.out.print("Enter choice: ");
                n = in.nextInt();
                for (int i = 0; i < teacher_no; i++) {
                    if (teacher[i].teacher_name.equals(name)) {
                        String password;
                        System.out.print("Enter teacher password: ");
                        password = in.next();
                        if (!teacher[i].getPassword().equals(password)) {
                            System.out.println("Login failed");
                            return;
                        } else {
                            if (n == 1) {
                                String password1;
                                System.out.print("Enter change_password: ");
                                password1 = in.next();
                                teacher[i].setTeacher_password(password1);
                            } else if (n == 2) {
                                int contact_number1;
                                System.out.print("Enter change contact number: ");
                                contact_number1 = in.nextInt();
                                teacher[i].teacher_contact_number = contact_number1;
                            } else if (n == 3) {
                                String email1;
                                System.out.print("Enter change email: ");
                                email1 = in.next();
                                teacher[i].teacher_email = email1;
                            } else if (n == 4) {
                                String subject1;
                                System.out.print("Enter change subject: ");
                                subject1 = in.next();
                                teacher[i].teacher_subject = subject1;
                            } else if (n == 5) {
                                System.out.println("Login successful");
                                return;
                            }
                        }
                    }
                }
            } else if (choice == 3) {
                for (int i = 0; i < teacher_no; i++) {
                    teacher[i].teacherDetails();
                }

            }
        } while (choice != 4);
    }
}
