public class Classroom {

    public String room;
    public Student[] students = new Student[3];
    public int count = 0; 
    public Classroom(String room)
    {
        this.room = room;
        System.out.println(room+" create");

    }

    public void addStudent(Student N)
    {
        students[count] = N;
        count++;

        System.out.println(N.name + " added to room " + room);
    }
    
     public void listStudents()
    {
        if(count==0)
        {
            System.out.println("No Student in " + room);
        }
        else
        {
            System.out.println(room + " room has following Student");

            for (int i = 0; i < count; i++) {
                System.out.println("Student = " + (i + 1));
                System.out.println("Name = " + students[i].name);
                System.out.println("ID = " + students[i].id);
            }
        }
        

    }

}
