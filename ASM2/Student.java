public class Student {
    private String name;
    private int score; // Điểm số, dùng làm cơ sở cho ưu tiên

    // Constructor
    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    @Override
    public String toString() {
        return "Student{" + "name='" + name + '\'' + ", score=" + score + '}';
    }
}