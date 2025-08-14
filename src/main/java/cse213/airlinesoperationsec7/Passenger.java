package cse213.airlinesoperationsec7;

import user.User;

import java.time.LocalDate;

public class Passenger extends User {

    private String ppNo;
    private int frequentFlyerNo, milesEarned;
    private static int registeredPassengerCount = 0;

    public Passenger() {
        super();
        this.ppNo = "TBA";
        //

    }

    public Passenger(long nId, String gender, String name, String email, String phoneNo, String address, String ppNo, LocalDate dob) {
        super(nId, gender, dob, name, email, phoneNo, address);
        this.ppNo = ppNo;
        this.frequentFlyerNo = 1234;
        this.milesEarned = 0;

    }

    public Passenger(long nId, String gender, LocalDate dob, String name, String email, String phoneNo, String address, String ppNo, int frequentFlyerNo, int milesEarned) {
        super(nId, gender, dob, name, email, phoneNo, address);
        this.ppNo = ppNo;
        this.frequentFlyerNo = frequentFlyerNo;
        this.milesEarned = milesEarned;

    }

    public Passenger(String ppNo, int frequentFlyerNo, int milesEarned) {
        this.ppNo = ppNo;
        this.frequentFlyerNo = frequentFlyerNo;
        this.milesEarned = milesEarned;
    }

    @Override
    public void updateProfile(){
        //....
    }
    /*
    @Override
    public String toString() {

        return   "Nid=" + this.nId + ", PPNO=" + ppNo +
                ", Name=" + name + ", Email=" + email +
                ", gender=" + gender + ", Phono No=" + phoneNo +
                ", address=" + address + ", DOB=" + dob;
    }

    public String toString(String separator) {

        return   "Nid=" + this.nId + separator + " PPNO=" + ppNo + separator +
                " Name=" + name + separator + " Email=" + email + separator +
                " gender=" + gender + separator + " Phono No=" + phoneNo + separator +
                " address=" + address +  separator + " DOB=" + dob;
    }


     */


    public void showPassengerInfoToConsole(){

        System.out.println(
                "Nid=" + this.nId + ", PPNO=" + ppNo +
                ", Name=" + name + ", Email=" + email +
                ", gender=" + gender + ", Phono No=" + phoneNo +
                ", address=" + address + ", DOB=" + dob
        );
    }
}
