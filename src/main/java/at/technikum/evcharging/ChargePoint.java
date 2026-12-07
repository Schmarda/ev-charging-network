package at.technikum.evcharging;

public class ChargePoint {
    private String id;
    private String chargingMode;     // "AC" or "DC"
    private String operatingStatus;  // "AVAILABLE", "OCCUPIED" or "OUT_OF_ORDER"

    public ChargePoint(String id, String chargingMode) {
        this.id = id;
        this.chargingMode = chargingMode;
        this.operatingStatus = "AVAILABLE";
    }

    public String getId() {
        return id;
    }

    public String getChargingMode() {
        return chargingMode;
    }

    public void setChargingMode(String chargingMode) {
        this.chargingMode = chargingMode;
    }

    public String getOperatingStatus() {
        return operatingStatus;
    }

    public void setOperatingStatus(String operatingStatus) {
        this.operatingStatus = operatingStatus;
    }
}
