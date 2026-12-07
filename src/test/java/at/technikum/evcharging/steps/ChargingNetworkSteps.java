package at.technikum.evcharging.steps;

import at.technikum.evcharging.ChargingNetwork;
import at.technikum.evcharging.ChargingStation;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChargingNetworkSteps {
    private ChargingNetwork network = new ChargingNetwork();

    // Step task: Manage Charging Stations

    @Given("the Owner creates the following Charging Stations:")
    public void theOwnerCreatesTheFollowingChargingStations(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            network.createChargingStation(row.get("name"), row.get("address"));
        }
    }

    @Then("there are {int} Charging Stations")
    public void thereAreChargingStations(int number) {
        assertEquals(number, network.getChargingStations().size());
    }

    @Then("the Charging Station {string} has the address {string}")
    public void theChargingStationHasTheAddress(String name, String address) {
        assertEquals(address, network.getChargingStation(name).getAddress());
    }

    @When("the Owner updates the Charging Station {string} to the name {string} and the address {string}")
    public void theOwnerUpdatesTheChargingStation(String name, String newName, String newAddress) {
        network.updateChargingStation(name, newName, newAddress);
    }

    @When("the Owner deletes the Charging Station {string}")
    public void theOwnerDeletesTheChargingStation(String name) {
        network.deleteChargingStation(name);
    }

    // Step task: Manage Charge Points

    @Given("the Owner adds the following Charge Points:")
    public void theOwnerAddsTheFollowingChargePoints(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            network.addChargePoint(row.get("station"), row.get("chargePoint"), row.get("chargingMode"));
        }
    }

    @Then("the Charging Stations have the following number of Charge Points:")
    public void theChargingStationsHaveTheFollowingNumberOfChargePoints(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            int expected = Integer.parseInt(row.get("chargePoints"));
            int actual = network.getChargingStation(row.get("station")).getChargePoints().size();
            assertEquals(expected, actual);
        }
    }

    @When("the Owner sets the Charging Mode of Charge Point {string} at {string} to {string}")
    public void theOwnerSetsTheChargingMode(String chargePointId, String station, String chargingMode) {
        network.getChargePoint(station, chargePointId).setChargingMode(chargingMode);
    }

    @Then("the Charge Point {string} at {string} has the Charging Mode {string}")
    public void theChargePointHasTheChargingMode(String chargePointId, String station, String chargingMode) {
        assertEquals(chargingMode, network.getChargePoint(station, chargePointId).getChargingMode());
    }

    @When("the Owner sets the Charge Point {string} at {string} to {string}")
    public void theOwnerSetsTheChargePointTo(String chargePointId, String station, String status) {
        network.getChargePoint(station, chargePointId).setOperatingStatus(status);
    }

    @Then("the Charge Point {string} at {string} is {string}")
    public void theChargePointIs(String chargePointId, String station, String status) {
        assertEquals(status, network.getChargePoint(station, chargePointId).getOperatingStatus());
    }

    @When("the Owner removes the Charge Point {string} from {string}")
    public void theOwnerRemovesTheChargePoint(String chargePointId, String station) {
        network.removeChargePoint(station, chargePointId);
    }

    @Then("the Charging Station {string} has {int} Charge Point")
    public void theChargingStationHasChargePoint(String station, int number) {
        assertEquals(number, network.getChargingStation(station).getChargePoints().size());
    }

    // Step task: Set Station Prices

    @When("the Owner sets the following Energy Prices:")
    public void theOwnerSetsTheFollowingEnergyPrices(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            double priceAC = Double.parseDouble(row.get("AC"));
            double priceDC = Double.parseDouble(row.get("DC"));
            network.setEnergyPrices(row.get("station"), priceAC, priceDC);
        }
    }

    @When("the Owner sets the following Parking Prices:")
    public void theOwnerSetsTheFollowingParkingPrices(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            double priceAC = Double.parseDouble(row.get("AC"));
            double priceDC = Double.parseDouble(row.get("DC"));
            network.setParkingPrices(row.get("station"), priceAC, priceDC);
        }
    }

    @Then("the Energy Prices of {string} are {double} for AC and {double} for DC")
    public void theEnergyPricesAre(String name, double priceAC, double priceDC) {
        ChargingStation station = network.getChargingStation(name);
        assertEquals(priceAC, station.getEnergyPriceAC());
        assertEquals(priceDC, station.getEnergyPriceDC());
    }

    @Then("the Parking Prices of {string} are {double} for AC and {double} for DC")
    public void theParkingPricesAre(String name, double priceAC, double priceDC) {
        ChargingStation station = network.getChargingStation(name);
        assertEquals(priceAC, station.getParkingPriceAC());
        assertEquals(priceDC, station.getParkingPriceDC());
    }
}
