import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBHelper {

    private static Connection conn;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/school_timetable", "root",
                        "fahad@2705");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
    

    // <-------------------- TEACHERS --------------------?
    public static List<Teacher> getTeachers() {
        List<Teacher> list = new ArrayList<>();
        try {
            PreparedStatement ps = getConnection().prepareStatement("SELECT * FROM teachers");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Teacher(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("subid")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // <-------------------- CLASSES -------------------->
    public static List<Classes> getClasses() {
        List<Classes> list = new ArrayList<>();
        try {
            PreparedStatement ps = getConnection().prepareStatement("SELECT * FROM classes");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Classes(

                        rs.getString("name"),
                        rs.getInt("id"),
                        rs.getInt("totalstuds")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // <-------------------- SUBJECTS -------------------->
    public static List<Subjects> getSubjects() {
        List<Subjects> list = new ArrayList<>();
        try {
            PreparedStatement ps = getConnection().prepareStatement("SELECT * FROM subjects");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Subjects(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("periods_per_week")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // <-------------------- ROOMS -------------------->
    public static List<Room> getRooms() {
        List<Room> list = new ArrayList<>();
        try {
            PreparedStatement ps = getConnection().prepareStatement("SELECT * FROM rooms");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Room(
                        rs.getInt("id"),
                        rs.getInt("roomNo"),
                        rs.getInt("capacity")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // <-------------------- TIME SLOTS -------------------->
    public static List<TimeSlot> getTimeslots() {
        List<TimeSlot> list = new ArrayList<>();
        try {
            PreparedStatement ps = getConnection().prepareStatement("SELECT * FROM timeslots");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new TimeSlot(
                        rs.getInt("id"),
                        rs.getString("day"),
                        rs.getInt("slot")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // <-------------------- SAVE TIMETABLE DATA -------------------->
    public static void saveTimetable(int classId, int teacherId, int subjectId, int roomId, int timeslotId) {
        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "INSERT INTO timetable(classid, teacherid, subjectid, roomid, tsid) VALUES(?,?,?,?,?)");
            ps.setInt(1, classId);
            ps.setInt(2, teacherId);
            ps.setInt(3, subjectId);
            ps.setInt(4, roomId);
            ps.setInt(5, timeslotId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // THE OG MAIN PART
    // <-------------------- TIMETABLE ENTRY -------------------->
    public static List<TimetableEntry> getTimetableEntries() {
        List<TimetableEntry> list = new ArrayList<>();

        try {
            PreparedStatement ps = getConnection().prepareStatement(
                    "SELECT t.id, c.name AS className, te.name AS teacherName, "
                            + "s.name AS subjectName, r.roomNo AS roomNo, ts.day AS day, ts.slot AS slot "
                            + "FROM timetable t "
                            + "JOIN classes c ON t.classid = c.id "
                            + "JOIN teachers te ON t.teacherid = te.id "
                            + "JOIN subjects s ON t.subjectid = s.id "
                            + "JOIN rooms r ON t.roomid = r.id "
                            + "JOIN timeslots ts ON t.tsid = ts.id "
                            + "ORDER BY ts.day, ts.slot");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new TimetableEntry(
                        rs.getString("className"),
                        rs.getString("teacherName"),
                        rs.getString("subjectName"),
                        rs.getInt("roomNo"),
                        rs.getString("day"),
                        rs.getInt("slot")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}