/**
 
 * @author Khudzaifah
 */

public class student {

    private String name;
    private int score;

   
    public student(String name, int score) {
        setName(name);     
        setScore(score);   
    }

   

    
    public String getName() {
        return name;
    }

    
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong!");
        }
        this.name = name.trim();
    }

   
    public int getScore() {
        return score;
    }

    
    public void setScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai harus antara 0 dan 100!");
        }
        this.score = score;
    }

    
    public void showInfo() {
        System.out.println("Nama: " + name + ", Nilai: " + score);
    }

   
    public static void main(String[] args) {
       
        student s1 = new student("Khudzaifah", 90);
        s1.showInfo();

       
        s1.setScore(95);
        s1.showInfo();

        
    }
}
