package student;

public class Details {
    String name = "Anjali";
    int studentId = 24;
    String subject = "Computer Science";
    float score = 78.53f;

    public static void main(String[] args) {
        Details student = new Details();

        System.out.println("Name: " + student.name);
        System.out.println("Student ID: " + student.studentId);
        System.out.println("Subject: " + student.subject);
        System.out.println("Score: " + student.score);
    }
}


