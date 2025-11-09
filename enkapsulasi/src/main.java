public class main {
    public static void main(String[] args) {

   
        System.out.println("=== Tes studentmodified ===");
        studentmodified s1 = new studentmodified("Khudzaifah", 90);
        studentmodified s2 = new studentmodified("Siti", 85);

        s1.displayInfo();
        System.out.println();
        s2.displayInfo();

      
        System.out.println("\n=== Tes team ===");
        team t1 = new team("Tim Informatika");
        t1.addMember(s1);
        t1.addMember(s2);
        t1.displayTeamInfo();

        
        System.out.println("\n=== Tes immutablestudent ===");
        immutablestudent i1 = new immutablestudent("Yanto", 88);
        i1.displayInfo();

        System.out.println("\nSetelah update nilai:");
        immutablestudent i2 = i1.updateScore(95);
        i2.displayInfo();
    }
}
