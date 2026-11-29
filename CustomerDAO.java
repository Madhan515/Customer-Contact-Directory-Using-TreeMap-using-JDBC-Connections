package CustomerContactDirectoryUsingTreeMap;


import java.sql.*;
import java.util.TreeMap;

public class CustomerDAO {

    
    public TreeMap<Integer, Customer> getAllCustomers() {

        TreeMap<Integer, Customer> customerMap = new TreeMap<>();

        String query = "SELECT * FROM customers";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Customer customer = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("city")
                );

                customerMap.put(
                    customer.getCustomerId(), customer
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return customerMap;
    }

    
    public void insertCustomer(Customer customer) {

        String query = "INSERT INTO customers " +
            "(customer_id, customer_name, phone_number, city) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, customer.getCustomerId());
            ps.setString(2, customer.getCustomerName());
            ps.setString(3, customer.getPhoneNumber());
            ps.setString(4, customer.getCity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer inserted successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public boolean updatePhoneNumber(int customerId, String phoneNumber) {

        String query = "UPDATE customers SET phone_number = ? " +
                       "WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, phoneNumber);
            ps.setInt(2, customerId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
