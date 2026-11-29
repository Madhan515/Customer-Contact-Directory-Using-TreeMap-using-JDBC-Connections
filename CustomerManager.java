package CustomerContactDirectoryUsingTreeMap;


import java.util.Map;
import java.util.TreeMap;

public class CustomerManager {

    private TreeMap<Integer, Customer> customerMap;

    public CustomerManager(TreeMap<Integer, Customer> customerMap) {
        this.customerMap = customerMap;
    }

    
    public void displayCustomers() {

        System.out.println("\nCustomer Contact Directory:");

        System.out.println(
            "ID | Name | Phone Number | City"
        );

        for (Map.Entry<Integer, Customer> entry :
                customerMap.entrySet()) {

            entry.getValue().displayDetails();
        }
    }


    public void searchCustomer(int customerId) {

        Customer customer = customerMap.get(customerId);

        if (customer != null) {
            System.out.println("\nCustomer Found:");
            customer.displayDetails();
        } else {
            System.out.println("\nCustomer not found.");
        }
    }

    public void displayFirstCustomer() {

        if (!customerMap.isEmpty()) {

            int firstId = customerMap.firstKey();

            System.out.println("\nFirst Customer:");

            customerMap.get(firstId).displayDetails();
        }
    }

    
    public void displayLastCustomer() {

        if (!customerMap.isEmpty()) {

            int lastId = customerMap.lastKey();

            System.out.println("\nLast Customer:");

            customerMap.get(lastId).displayDetails();
        }
    }


    public void updatePhoneNumber(int customerId,
                                  String phoneNumber) {

        Customer customer = customerMap.get(customerId);

        if (customer != null) {

            customer.setPhoneNumber(phoneNumber);

            System.out.println(
                "TreeMap phone number updated successfully!"
            );

        } else {
            System.out.println("Customer not found in TreeMap.");
        }
    }


    public void displayTotalCustomers() {

        System.out.println(
            "\nTotal Customers: " + customerMap.size()
        );
    }
}
