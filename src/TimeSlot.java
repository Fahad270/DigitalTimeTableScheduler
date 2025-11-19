public class TimeSlot {
    private int id;
    private String day;
    private int slotnum;

    public TimeSlot(int id, String day, int slotNum) {
        this.id = id;
        this.day = day;
        this.slotnum = slotNum;
    }

    public int getId() {
        return id;
    }

    public String getDay() {
        return day;
    }

    public int getSlotNum() {
        return slotnum;
    }

}
