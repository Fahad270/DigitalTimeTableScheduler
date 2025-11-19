import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class Room {
    private int id;
    private int roomNo;
    private int capacity;

    public Room(int id, int roomNo, int capacity) {
        this.id = id;
        this.roomNo = roomNo;
        this.capacity = capacity;
    }

    public int getId() {
        return id;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public int getCapacity() {
        return capacity;
    }

}
