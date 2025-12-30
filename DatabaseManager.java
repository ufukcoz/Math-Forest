
package matematik;


import java.util.ArrayList;
import java.sql.*;

public class DatabaseManager {
    private static final String URL = "jdbc:mysql://localhost:3306/matematik_oyunu?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root"; 
    private static final String PASSWORD = "Ufuk2546?"; 

    public static void createTable() { // tabloyuOlustur
        
        String sql = "CREATE TABLE IF NOT EXISTS scores (" +
                     "id INT PRIMARY KEY AUTO_INCREMENT," +
                     "name VARCHAR(50)," +
                     "score INT," +
                     "level INT)";
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt =  conn.createStatement()) {
            stmt.execute(sql);
        } catch (Exception e) {
            System.out.println("Table creation error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void saveScore(String name, int score, int level) { // skorKaydet
        createTable(); 

        String sql = "INSERT INTO scores(name, score, level) VALUES(?,?,?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setInt(2, score);
            pstmt.setInt(3, level);
            pstmt.executeUpdate();
            System.out.println("Score saved to MySQL!");
        } catch (Exception e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    public static ArrayList<String> getLevelScores(int level) { // getLevelSkorlari
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT name, score FROM scores WHERE level = ? ORDER BY score DESC LIMIT 5";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, level);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String name = rs.getString("name");
                int score = rs.getInt("score");
                list.add(name + " - " + score + " Pts");
            }
        } catch (Exception e) {
            System.out.println("Read error: " + e.getMessage());
        }
        return list;
    }
}
