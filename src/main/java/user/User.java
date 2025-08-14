package user;

import java.time.LocalDate;

public abstract class User {
    protected final long nId;
    protected String name, email, phoneNo, address;
    protected final String gender;
    protected final LocalDate dob;

    public long getnId() {
        return nId;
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

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getDob() {
        return dob;
    }

    public User() {
        this.nId = 0;
        this.gender = "TBA";
        this.dob = null;
    }

    public User(long nId, String gender, LocalDate dob, String name, String email, String phoneNo, String address) {
        this.nId = nId;
        this.gender = gender;
        this.dob = dob;
        this.name = name;
        this.email = email;
        this.phoneNo = phoneNo;
        this.address = address;
    }

    public abstract void updateProfile();

    public final void changePassword(){
        ///
    }

    /*
    @Override
    public String toString() {
        return "User{" +
                "nId=" + nId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNo='" + phoneNo + '\'' +
                ", address='" + address + '\'' +
                ", gender='" + gender + '\'' +
                ", dob=" + dob +
                '}';
    }

     */
}
