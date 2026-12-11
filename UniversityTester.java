public class UniversityTester {
    public static void main(String[] args) {
        
        University u1 = new University();
        University u2 = new University();

        System.out.println("Location of u1 = " + u1);
        System.out.println("Location of u2 = " + u2);
        System.out.println("If the location are same = " + (u1 == u2));
    
        System.err.println("Initial u1-> name = "+ u1.name+"Initial u1-> country = " + u1.country);
        System.out.println("Initial u2->name = " + u2.name + "Initial u2-> country = " + u2.country);
        
        u1.name = " Eastern University";
        u1.country = " Bangladesh";

        u2.name = " Daffodil University";
        u2.country = " Bangladesh";

        System.out.println("Update u1-> name = "+ u1.name+" Update u1-> country = "+u1.country);
        System.out.println("Update u2-> name = "+ u2.name+" Update u2-> country = "+u2.country);

        boolean sameName = u1.name.equals(u2.name);
        boolean sameCountry = u2.name.equals(u2.name);

        System.out.println("It Equals? = "+ (sameName && sameCountry));

    }
}
