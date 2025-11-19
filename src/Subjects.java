public class Subjects {
    private int id;
    private String name;
    private int periodsPerWeek;

    public Subjects(int id, String name, int periodsPerWeek) {
        this.id = id;
        this.name = name;
        this.periodsPerWeek = periodsPerWeek;
    }

    // Add getter
    public int getPeriodsPerWeek() {
        return periodsPerWeek;
    }

    public int getId() {
        return id;
    }

    public String getname() {
        return name;
    }

}