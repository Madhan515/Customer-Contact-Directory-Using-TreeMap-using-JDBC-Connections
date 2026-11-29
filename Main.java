package CustomerContactDirectoryUsingTreeMap;


import java.util.TreeMap;

public class Main {

    public static void main(String[] args) {

        CustomerDAO dao = new CustomerDAO();

       
        TreeMap<Integer, Customer> customerMap =
            dao.getAllCustomers();

       
        CustomerManager manager =
            new CustomerManager(customerMap);

       
        manager.displayCustomers();

       
        manager.searchCustomer(103);

        manager.displayFirstCustomer();

        
        manager.displayLastCustomer();

        
        int customerId = 102;
        String newPhoneNumber = "9999988888";

        if (dao.updatePhoneNumber(customerId, newPhoneNumber)) {

            System.out.println(
                "\nMySQL phone number updated successfully!"
            );

            manager.updatePhoneNumber(
                customerId, newPhoneNumber
            );

        } else {
            System.out.println(
                "Phone number update failed."
            );
        }

      
        manager.displayCustomers();

      
        Customer newCustomer = new Customer(
            106, "Vijay", "9876540000", "Pune"
        );

        dao.insertCustomer(newCustomer);


        manager.displayTotalCustomers();
    }
}
