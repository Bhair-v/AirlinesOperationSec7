package nonuser;

import java.io.Serializable;

public class Aircraft implements Serializable {
    private final String model;
    private final int regNo;
    private int seatCapacity;

    public Aircraft(String model, int regNo, int seatCapacity) {
        this.model = model;
        this.regNo = regNo;
        this.seatCapacity = seatCapacity;
    }

    public String getModel() {
        return model;
    }

    public int getRegNo() {
        return regNo;
    }

    public int getSeatCapacity() {
        return seatCapacity;
    }

    public void setSeatCapacity(int seatCapacity) {
        this.seatCapacity = seatCapacity;
    }

    @Override
    public String toString() {
        return "Aircraft{" +
                "model='" + model + '\'' +
                ", regNo=" + regNo +
                ", seatCapacity=" + seatCapacity +
                '}';
    }

    public String toString(String str) {
        return model + "," + regNo + "," + seatCapacity + "\n";
    }
}
