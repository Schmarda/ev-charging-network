package at.technikum.evcharging;

import java.util.ArrayList;

public class ChargingNetwork {
    private ArrayList<ChargingStation> chargingStations = new ArrayList<>();

    public void createChargingStation(String name, String address) {
        chargingStations.add(new ChargingStation(name, address));
    }

    public ChargingStation getChargingStation(String name) {
        for (ChargingStation station : chargingStations) {
            if (station.getName().equals(name)) {
                return station;
            }
        }
        return null;
    }

    public ArrayList<ChargingStation> getChargingStations() {
        return chargingStations;
    }

    public void updateChargingStation(String name, String newName, String newAddress) {
        ChargingStation station = getChargingStation(name);
        station.setName(newName);
        station.setAddress(newAddress);
    }

    public void deleteChargingStation(String name) {
        ChargingStation station = getChargingStation(name);
        chargingStations.remove(station);
    }

    public void addChargePoint(String stationName, String chargePointId, String chargingMode) {
        ChargingStation station = getChargingStation(stationName);
        station.addChargePoint(new ChargePoint(chargePointId, chargingMode));
    }

    public ChargePoint getChargePoint(String stationName, String chargePointId) {
        ChargingStation station = getChargingStation(stationName);
        return station.getChargePoint(chargePointId);
    }

    public void removeChargePoint(String stationName, String chargePointId) {
        ChargingStation station = getChargingStation(stationName);
        station.removeChargePoint(chargePointId);
    }

    public void setEnergyPrices(String stationName, double priceAC, double priceDC) {
        ChargingStation station = getChargingStation(stationName);
        station.setEnergyPriceAC(priceAC);
        station.setEnergyPriceDC(priceDC);
    }

    public void setParkingPrices(String stationName, double priceAC, double priceDC) {
        ChargingStation station = getChargingStation(stationName);
        station.setParkingPriceAC(priceAC);
        station.setParkingPriceDC(priceDC);
    }

    public String getNetworkStatusOverview() {
        String text = "Network Status Overview:";
        for (ChargingStation station : chargingStations) {
            text += "\n" + station.getStatus();
        }
        return text;
    }
}
