package at.technikum.evcharging.steps;

import at.technikum.evcharging.Customer;
import at.technikum.evcharging.CustomerManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerSteps {
    private CustomerManager customerManager = new CustomerManager();

    // Step task: Manage Customer Account

    @Given("the following Customers are registered:")
    public void theFollowingCustomersAreRegistered(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            customerManager.registerCustomer(row.get("customerId"), row.get("name"), row.get("email"));
        }
    }

    @Then("there are {int} Customers")
    public void thereAreCustomers(int number) {
        assertEquals(number, customerManager.getCustomers().size());
    }

    @Then("the Customer {string} has the name {string} and the e-mail address {string}")
    public void theCustomerHasTheNameAndTheEmailAddress(String customerId, String name, String email) {
        Customer customer = customerManager.getCustomer(customerId);
        assertEquals(name, customer.getName());
        assertEquals(email, customer.getEmail());
    }

    @When("the Customer {string} changes the name to {string} and the e-mail address to {string}")
    public void theCustomerChangesTheNameAndTheEmailAddress(String customerId, String name, String email) {
        customerManager.updateCustomer(customerId, name, email);
    }

    @When("the Customer {string} deletes the Customer Account")
    public void theCustomerDeletesTheCustomerAccount(String customerId) {
        customerManager.deleteCustomer(customerId);
    }
}
