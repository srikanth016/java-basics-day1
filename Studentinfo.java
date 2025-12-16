public class Studentinfo {

    public static void main(String[] args) {

        // Creating 3 student records
        Student s1 = new Student("Srikanth", 19, 85);
        Student s2 = new Student("Rahul", 20, 78);
        Student s3 = new Student("Anjali", 18, 92);

        Student[] students = {s1, s2, s3};

        int totalMarks = 0;

        // Printing student details
        System.out.println("------ Student Information ------");
        System.out.printf("%-10s %-5s %-6s\n", "Name", "Age", "Marks");
        System.out.println("--------------------------------");

        for (Student s : students) {
            System.out.printf("%-10s %-5d %-6d\n", s.name, s.age, s.marks);
            totalMarks += s.marks;
        }

        double average = totalMarks / (double) students.length;

        System.out.println("--------------------------------");
        System.out.println("Average Marks: " + average);
    }
}
