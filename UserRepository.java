package repository;

import entity.User;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserRepository {

    public void save(User user) {
        String sql = "INSERT INTO users(full_name, iin, email, password) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getFullName());
            stmt.setString(2, user.getIin());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getPassword());

            stmt.executeUpdate();
            System.out.println("User registered successfully");

        } catch (Exception e) {
            System.out.println("Registration error: " + e.getMessage());
        }
    }
}

