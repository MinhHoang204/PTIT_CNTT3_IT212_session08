package ra.demo.bai2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransactionRepository {
    private final Connection connection;

    public TransactionRepository(Connection connection) {
        this.connection = connection;
    }

    public void saveTransaction(String transactionId,
                                Long userId,
                                double amount)
            throws Exception {

        if (!userExists(userId)) {
            throw new UserNotFoundException(
                    "User with id " + userId + " does not exist");
        }

        String insertSql =
                "INSERT INTO transactions (id, user_id, amount) VALUES (?, ?, ?)";

        try (PreparedStatement ps =
                     connection.prepareStatement(insertSql)) {

            ps.setString(1, transactionId);
            ps.setLong(2, userId);
            ps.setDouble(3, amount);

            ps.executeUpdate();
        }
    }

    private boolean userExists(Long userId) throws Exception {
        String sql =
                "SELECT COUNT(*) FROM users WHERE id = ?";

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setLong(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }
}