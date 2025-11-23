package OnlineEventPackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EventController {

    private static boolean isSuccess;
    private static Connection con = null;
    private static PreparedStatement pstmt = null;
    private static ResultSet rs = null;

    // Insert Event 
    public static boolean insertEvent(String eventName, String date, String time, String venue, String vendor) {
        isSuccess = false;

        try {
            con = dbConnection.getConnection();
            String sql = "INSERT INTO event (eventName, date, time, venue, vendor) VALUES (?, ?, ?, ?, ?)";
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, eventName);
            pstmt.setString(2, date);
            pstmt.setString(3, time);
            pstmt.setString(4, venue);
            pstmt.setString(5, vendor);

            int result = pstmt.executeUpdate();
            isSuccess = (result > 0);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSuccess;
    }

    // Get Event by ID 
    public static List<EventModel> getEventById(String id) {
        List<EventModel> event = new ArrayList<>();

        try {
            int convertedID = Integer.parseInt(id);

            con = dbConnection.getConnection();
            String sql = "SELECT * FROM event WHERE eventID = ?";
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, convertedID);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                EventModel evnt = new EventModel(
                        rs.getInt("eventID"),
                        rs.getString("eventName"),
                        rs.getString("date"),
                        rs.getString("time"),
                        rs.getString("venue"),
                        rs.getString("vendor")
                );
                event.add(evnt);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return event;
    }

    // Get All Events 
    public static List<EventModel> getAllEvent() {
        List<EventModel> events = new ArrayList<>();

        try {
            con = dbConnection.getConnection();
            String sql = "SELECT * FROM event";
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                EventModel evnt = new EventModel(
                        rs.getInt("eventID"),
                        rs.getString("eventName"),
                        rs.getString("date"),
                        rs.getString("time"),
                        rs.getString("venue"),
                        rs.getString("vendor")
                );
                events.add(evnt);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return events;
    }

    // Update Event 
    public static boolean updateEventDetails(String eventID, String eventName, String date, String time, String venue, String vendor) {
        isSuccess = false;

        try {
            int id = Integer.parseInt(eventID);
            con = dbConnection.getConnection();
            String sql = "UPDATE event SET eventName=?, date=?, time=?, venue=?, vendor=? WHERE eventID=?";
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, eventName);
            pstmt.setString(2, date);
            pstmt.setString(3, time);
            pstmt.setString(4, venue);
            pstmt.setString(5, vendor);
            pstmt.setInt(6, id);

            int result = pstmt.executeUpdate();
            isSuccess = (result > 0);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSuccess;
    }

    // Delete Event 
    public static boolean deleteEvent(String eventID) {
        isSuccess = false;

        try {
            int id = Integer.parseInt(eventID);
            con = dbConnection.getConnection();
            String sql = "DELETE FROM event WHERE eventID=?";
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, id);

            int result = pstmt.executeUpdate();
            isSuccess = (result > 0);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSuccess;
    }
}
