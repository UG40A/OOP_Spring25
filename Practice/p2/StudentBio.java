public class StudentBio {
    private String name;
    private int id;
    private int yearOfStudy;

    public StudentBio(String name, int id) {
        this.name = name;
        this.id = id;
        this.yearOfStudy = 1;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    public void incrementYear() {
        this.yearOfStudy++;
    }

    public static void main(String[] args) {
        StudentBio s = new StudentBio("Robert", 12345);
        System.out.println(s.getName() + " " + s.getYearOfStudy());
        s.incrementYear();
        System.out.println(s.getYearOfStudy());
    }
}
