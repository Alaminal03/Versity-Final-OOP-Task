public class SchoolTester {
    public static void main(String[] args) {
        Classroom c1 = new Classroom("Room-101");
        System.out.println("1===========");
        c1.listStudents();
        System.out.println("2===========");
        Student s1 = new Student("Alice", 1);
        Student s2 = new Student("Bob", 2);
        Student s3 = new Student("Charlie", 3);
        c1.addStudent(s1);
        c1.addStudent(s2);
        c1.addStudent(s3);
        System.out.println("3===========");
        c1.listStudents();
        System.out.println("4===========");
    }
}