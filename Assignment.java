public class Assignment {
    int tasks;
    String difficulty;
    boolean submission;

   public void printDetails(){

    //    this.tasks = tasks;
    //    this.difficulty = difficulty;
    //    this.submission = submission;

       System.out.println("Number of task = " + tasks);
       System.out.println("Number of difficulty = " + difficulty);
       System.out.println("Number of submission = "+submission);


    }

    public String makeOptional() {

        return "Assignment will not require submission";
        
    }

}