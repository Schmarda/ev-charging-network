package at.technikum.evcharging;

import java.util.ArrayList;

public class ChargingStation {
    private String name;
    private String address;
    private double energyPriceAC;
    private double energyPriceDC;
    private double parkingPriceAC;
    private double parkingPriceDC;
    private ArrayList<ChargePoint> chargePoints = new ArrayList<>();

    public ChargingStation(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getEnergyPriceAC() {
        return energyPriceAC;
    }

    public void setEnergyPriceAC(double energyPriceAC) {
        this.energyPriceAC = energyPriceAC;
    }

    public double getEnergyPriceDC() {
        return energyPriceDC;
    }

    public void setEnergyPriceDC(double energyPriceDC) {
        this.energyPriceDC = energyPriceDC;
    }

    public double getParkingPriceAC() {
        return parkingPriceAC;
    }

    public void setParkingPriceAC(double parkingPriceAC) {
        this.parkingPriceAC = parkingPriceAC;
    }

    public double getParkingPriceDC() {
        return parkingPriceDC;
    }

    public void setParkingPriceDC(double parkingPriceDC) {
        this.parkingPriceDC = parkingPriceDC;
    }

    public ArrayList<ChargePoint> getChargePoints() {
        return chargePoints;
    }

    public ChargePoint getChargePoint(String id) {
        for (ChargePoint chargePoint : chargePoints) {
            if (chargePoint.getId().equals(id)) {
                return chargePoint;
            }
        }
        return null;
    }

    public void addChargePoint(ChargePoint chargePoint) {
        chargePoints.add(chargePoint);
    }

    public void removeChargePoint(String id) {
        ChargePoint chargePoint = getChargePoint(id);
        chargePoints.remove(chargePoint);
    }

    public String getStatus() {
        String text = name + " (" + address + ")\n";
        text += "  Prices: AC " + energyPriceAC + " EUR/kWh + " + parkingPriceAC + " EUR/min, DC "
                + energyPriceDC + " EUR/kWh + " + parkingPriceDC + " EUR/min";
        for (ChargePoint chargePoint : chargePoints) {
            text += "\n  " + chargePoint.getId() + " " + chargePoint.getChargingMode() + " " + chargePoint.getOperatingStatus();
        }
        return text;
    }
}
