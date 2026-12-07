package at.technikum.evcharging;

public class Main {

    public static void main(String[] args) {
        ChargingNetwork network = new ChargingNetwork();
        CustomerManager customerManager = new CustomerManager();

        // Owner creates 10 Charging Stations
        network.createChargingStation("Vienna Center", "Stephansplatz 1, 1010 Wien");
        network.createChargingStation("Vienna West", "Mariahilfer Strasse 120, 1070 Wien");
        network.createChargingStation("Vienna North", "Floridsdorfer Hauptstrasse 5, 1210 Wien");
        network.createChargingStation("Vienna South", "Favoritenstrasse 200, 1100 Wien");
        network.createChargingStation("Purkersdorf", "Wiener Strasse 10, 3002 Purkersdorf");
        network.createChargingStation("St. Poelten", "Rathausplatz 1, 3100 St. Poelten");
        network.createChargingStation("Linz", "Hauptplatz 1, 4020 Linz");
        network.createChargingStation("Graz", "Hauptplatz 1, 8010 Graz");
        network.createChargingStation("Salzburg", "Residenzplatz 1, 5020 Salzburg");
        network.createChargingStation("Innsbruck", "Maria-Theresien-Strasse 1, 6020 Innsbruck");

        // Owner adds Charge Points to the Charging Stations
        network.addChargePoint("Vienna Center", "VC-1", "AC");
        network.addChargePoint("Vienna Center", "VC-2", "AC");
        network.addChargePoint("Vienna Center", "VC-3", "DC");
        network.addChargePoint("Vienna Center", "VC-4", "DC");
        network.addChargePoint("Vienna Center", "VC-5", "DC");
        network.addChargePoint("Vienna West", "VW-1", "AC");
        network.addChargePoint("Vienna West", "VW-2", "DC");
        network.addChargePoint("Vienna North", "VN-1", "AC");
        network.addChargePoint("Vienna North", "VN-2", "AC");
        network.addChargePoint("Vienna North", "VN-3", "DC");
        network.addChargePoint("Vienna South", "VS-1", "AC");
        network.addChargePoint("Vienna South", "VS-2", "DC");
        network.addChargePoint("Vienna South", "VS-3", "DC");
        network.addChargePoint("Vienna South", "VS-4", "DC");
        network.addChargePoint("Purkersdorf", "PU-1", "AC");
        network.addChargePoint("Purkersdorf", "PU-2", "DC");
        network.addChargePoint("St. Poelten", "SP-1", "AC");
        network.addChargePoint("St. Poelten", "SP-2", "AC");
        network.addChargePoint("St. Poelten", "SP-3", "DC");
        network.addChargePoint("Linz", "LI-1", "AC");
        network.addChargePoint("Linz", "LI-2", "AC");
        network.addChargePoint("Linz", "LI-3", "DC");
        network.addChargePoint("Linz", "LI-4", "DC");
        network.addChargePoint("Graz", "GR-1", "AC");
        network.addChargePoint("Graz", "GR-2", "AC");
        network.addChargePoint("Graz", "GR-3", "DC");
        network.addChargePoint("Graz", "GR-4", "DC");
        network.addChargePoint("Graz", "GR-5", "DC");
        network.addChargePoint("Salzburg", "SA-1", "AC");
        network.addChargePoint("Salzburg", "SA-2", "DC");
        network.addChargePoint("Salzburg", "SA-3", "DC");
        network.addChargePoint("Innsbruck", "IN-1", "AC");
        network.addChargePoint("Innsbruck", "IN-2", "DC");

        // Owner sets the Station Prices (Energy Price per kWh, Parking Price per minute)
        network.setEnergyPrices("Vienna Center", 0.45, 0.65);
        network.setParkingPrices("Vienna Center", 0.05, 0.10);
        network.setEnergyPrices("Vienna West", 0.44, 0.64);
        network.setParkingPrices("Vienna West", 0.05, 0.10);
        network.setEnergyPrices("Vienna North", 0.42, 0.62);
        network.setParkingPrices("Vienna North", 0.04, 0.09);
        network.setEnergyPrices("Vienna South", 0.42, 0.62);
        network.setParkingPrices("Vienna South", 0.04, 0.09);
        network.setEnergyPrices("Purkersdorf", 0.39, 0.59);
        network.setParkingPrices("Purkersdorf", 0.03, 0.08);
        network.setEnergyPrices("St. Poelten", 0.38, 0.58);
        network.setParkingPrices("St. Poelten", 0.03, 0.08);
        network.setEnergyPrices("Linz", 0.40, 0.60);
        network.setParkingPrices("Linz", 0.04, 0.09);
        network.setEnergyPrices("Graz", 0.41, 0.61);
        network.setParkingPrices("Graz", 0.04, 0.09);
        network.setEnergyPrices("Salzburg", 0.43, 0.63);
        network.setParkingPrices("Salzburg", 0.05, 0.10);
        network.setEnergyPrices("Innsbruck", 0.43, 0.63);
        network.setParkingPrices("Innsbruck", 0.05, 0.10);

        // One Charge Point is broken
        network.getChargePoint("Purkersdorf", "PU-2").setOperatingStatus("OUT_OF_ORDER");

        System.out.println(network.getNetworkStatusOverview());
        System.out.println();

        // Customers register
        customerManager.registerCustomer("C1", "Anna Berger", "anna.berger@mail.at");
        customerManager.registerCustomer("C2", "Ben Huber", "ben.huber@mail.at");
        customerManager.registerCustomer("C3", "Clara Wagner", "clara.wagner@mail.at");
        customerManager.registerCustomer("C4", "David Gruber", "david.gruber@mail.at");
        customerManager.registerCustomer("C5", "Eva Bauer", "eva.bauer@mail.at");
        System.out.println(customerManager.getCustomerList());
        System.out.println();

        // Customer C2 updates the data, Customer C5 deletes the account
        customerManager.updateCustomer("C2", "Benjamin Huber", "benjamin.huber@mail.at");
        customerManager.deleteCustomer("C5");
        System.out.println("After update of C2 and delete of C5:");
        System.out.println(customerManager.getCustomerList());
    }
}
