package at.technikum.evcharging;

import java.util.ArrayList;

public class CustomerManager {
    private ArrayList<Customer> customers = new ArrayList<>();

    public void registerCustomer(String customerId, String name, String email) {
        customers.add(new Customer(customerId, name, email));
    }

    public Customer getCustomer(String customerId) {
        for (Customer customer : customers) {
            if (customer.getCustomerId().equals(customerId)) {
                return customer;
            }
        }
        return null;
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public void updateCustomer(String customerId, String name, String email) {
        Customer customer = getCustomer(customerId);
        customer.setName(name);
        customer.setEmail(email);
    }

    public void deleteCustomer(String customerId) {
        Customer customer = getCustomer(customerId);
        customers.remove(customer);
    }

    public String getCustomerList() {
        String text = "Customers:";
        for (Customer customer : customers) {
            text += "\n  " + customer.getCustomerId() + " " + customer.getName() + " " + customer.getEmail();
        }
        return text;
    }
}
