package user;

import java.time.LocalDate;

public class Passenger {
    private long nId;
    private String ppNo, name, gender, email, phoneNo, address;
    private LocalDate dob;


    public Passenger() {
        nId=0;
        ppNo = name = this.email = gender = phoneNo = address = "TBA";
        dob = null;
    }

    public Passenger(long val, String ppNo, String name, String gender, String email, String phoneNo, String address, LocalDate dob) {
        nId = val;
        this.ppNo = ppNo;
        this.name = name;
        this.gender = gender;
        this.email = email;
        this.phoneNo = phoneNo;
        this.address = address;
        this.dob = dob;
    }

    public long getnId() {
        return nId;
    }

    public String getPpNo() {
        return ppNo;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public String getAddress() {
        return address;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPpNo(String ppNo) {
        this.ppNo = ppNo;
    }

    @Override
    public String toString() {
        return " nId=" + nId + "\n" +
                " ppNo='" + ppNo + "\n" +
                " name='" + name + "\n" +
                " gender='" + gender + "\n" +
                " email='" + email + "\n" +
                " phoneNo='" + phoneNo + "\n" +
                " address='" + address + "\n" +
                " dob=" + dob;
    }

    public void showPassengerInfoToConsole(){
        System.out.println(
                "Nid=" + this.nId + ", PPNO=" + ppNo +
                ", Name=" + name + ", Email=" + email +
                ", gender=" + gender + ", Phono No=" + phoneNo +
                ", address=" + address + ", DOB=" + dob
        );
    }

}
