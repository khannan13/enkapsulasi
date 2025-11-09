import java.util.ArrayList;

public class team {
    private String teamName;
    private ArrayList<studentmodified> members;

    // Constructor
    public team(String teamName) {
        this.teamName = teamName;
        this.members = new ArrayList<>();
    }

    // Method untuk menambah anggota ke dalam tim
    public void addMember(studentmodified student) {
        members.add(student);
    }

    // Getter untuk nama tim
    public String getTeamName() {
        return teamName;
    }

    // Setter untuk nama tim
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    // Menampilkan semua anggota tim
    public void displayTeamInfo() {
        System.out.println("Nama Tim: " + teamName);
        System.out.println("Daftar Anggota:");
        for (studentmodified s : members) {
            System.out.println("- " + s.getName() + " (Nilai: " + s.getScore() + ")");
        }
    }
}