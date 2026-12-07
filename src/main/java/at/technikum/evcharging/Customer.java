package at.technikum.evcharging;

public class Customer {
    private String customerId;
    private String name;
    private String email;
    private CustomerAccount customerAccount = new CustomerAccount();

    public Customer(String customerId, String name, String email) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public CustomerAccount getCustomerAccount() {
        return customerAccount;
    }
}
