public class Main {

    // student with highest GPA
    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
            }
        }
        return top;
    }

    // count honors students
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    // total credits
    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total = total + arr[i].getCredits();
        }
        return total;
    }

    public static void main(String[] args) {
        // create students
        Student s1 = new Student("Symbat", "S001", "Data Analytics");
        Student s2 = new Student("Aigerim", "S002", "Computer Science");
        Student s3 = new Student("Dana", "S003", "Data Analytics");
        Student s4 = new Student("Timur", "S004", "Software Engineering");
        Student s5 = new Student("Aru", "S005", "Computer Science");

        // change GPA and credits
        s1.updateGPA(3.8);
        s1.addCredits(30);
        s2.updateGPA(3.2);
        s2.addCredits(24);
        s3.updateGPA(3.6);
        s3.addCredits(27);
        s4.updateGPA(2.9);
        s4.addCredits(21);
        s5.updateGPA(3.4);
        s5.addCredits(33);

        // check wrong data
        s5.updateGPA(5.0);

        // print students
        System.out.println("--- Students ---");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        // create course
        Course course = new Course("Java OOP", "Dr. Smith", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);

        // check wrong index
        course.addStudent(s1, 10);

        System.out.println();
        System.out.println("--- Course ---");
        System.out.println(course);
        System.out.println("Highest credit student: " + course.highestCreditStudent());
        System.out.println("Average GPA: " + course.courseAverageGPA());

        // array processing
        Student[] all = {s1, s2, s3, s4, s5};

        System.out.println();
        System.out.println("--- Array processing ---");
        System.out.println("Top student: " + getTopStudent(all));
        System.out.println("Honors students: " + countHonors(all));
        System.out.println("Total credits: " + totalCredits(all));
    }
}