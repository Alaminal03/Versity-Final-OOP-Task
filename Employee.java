public class Employee {

    public String name;
    public double salary;
    public String designation;


    public void newEmployee(String name)
    {
        this.name = name;
        salary = 30000;
        designation = "Junior";
    }
        public void displayInfo()
        {
            System.out.println("Employee name = " + name);
            System.out.println("Employee salary = " + salary + " Tk");
            System.out.println("Employee Designation = " + designation);
        }
        
    public void calculateTax()
    {
        if (salary <= 30000) {
            System.out.println("No need to pay");
        } else {
            double tax = salary * 0.3;
            System.out.println(name + "Tax Amount" + tax + " TK");

        }
    }
        
        public void promoteEmployee(String N)
        {
            this.designation = N;

            if(designation.equals("lead"))
            {
                salary = 80000;
            }
            else if(designation.equals("manager"))
            {
                salary = 105000;
            }

            System.out.println(name+" has been promote to "+ designation +" New salary "+salary+" TK");
    }
    
}
