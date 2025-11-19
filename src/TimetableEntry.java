public class TimetableEntry {
    private String className;
    private String teacherName;
    private String subjectName;
    private int roomNo;
    private String day;
    private int slot;

    public TimetableEntry(String className, String teacherName, String subjectName, int roomNo, String day, int slot) {
        this.className = className;
        this.teacherName = teacherName;
        this.subjectName = subjectName;
        this.roomNo = roomNo;
        this.day = day;
        this.slot = slot;
    }

    public String getClassName() {
        return className;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public String getDay() {
        return day;
    }

    public int getSlot() {
        return slot;
    }
}
