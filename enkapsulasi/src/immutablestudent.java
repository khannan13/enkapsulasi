public class immutablestudent {
    private final String name;
    private final int score;

    // Constructor untuk menginisialisasi data
    public immutablestudent(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // Getter untuk name
    public String getName() {
        return name;
    }

    // Getter untuk score
    public int getScore() {
        return score;
    }

    // Method untuk menampilkan info student
    public void displayInfo() {
        System.out.println("Nama: " + name);
        System.out.println("Nilai: " + score);
    }

    // Method tambahan untuk "membuat" versi baru student dengan nilai berbeda
    public immutablestudent updateScore(int newScore) {
        return new immutablestudent(this.name, newScore);
    }
}
