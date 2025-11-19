public class Teacher {
    private int id;
    private String tname;
    private int subid;

    public Teacher(int id, String name, int subid) {
        this.id = id;
        this.tname = name;
        this.subid = subid;
    }

    public int getId() {
        return id;
    }

    public int getSubid() {
        return subid;
    }

    public String getName() {
        return tname;
    }
}
