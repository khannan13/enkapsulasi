public class studentmodified {
    private String name;
    private int score;

    
    public studentmodified() {
        this.name = "Tidak diketahui";
        this.score = 0;
    }

    
    public studentmodified(String name, int score) {
        setName(name);
        setScore(score);
    }

    
    public void setName(String name) {
        this.name = name;
    }

    
    public void setScore(int score) {
        if (score < 0) {
            this.score = 0;
        } else {
            this.score = score;
        }
    }

    
    public String getName() {
        return name;
    }

    
    public int getScore() {
        return score;
    }

    
    public void displayInfo() {
        System.out.println("Nama: " + name);
        System.out.println("Nilai: " + score);
    }
}

