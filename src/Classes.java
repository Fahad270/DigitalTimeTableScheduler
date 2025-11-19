public class Classes {
    private String name;
    private int id;
    private int totalstuds;

    public Classes(String name, int id, int totalstuds) {
        this.name = name;
        this.id = id;
        this.totalstuds = totalstuds;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTotalstuds(int totalstuds) {
        this.totalstuds = totalstuds;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getTotalstuds() {
        return totalstuds;
    }

}