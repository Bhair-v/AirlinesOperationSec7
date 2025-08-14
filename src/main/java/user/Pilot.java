package user;

import utility.AviationClock;
import utility.AviationCompus;

import java.time.LocalDate;

public class Pilot extends User{
    private long nId;
    private String ppNo, name, gender, email, phoneNo, address;
    private LocalDate dob;

    public void setAutoPilot(){
        AviationCompus compus = new AviationCompus();
        AviationClock clk = new AviationClock();
        clk.clockMethod1();
        //clk.clockMethod2();
    }

    @Override
    public void updateProfile(){
        //....
    }

    /*
    @Override
    public void changePassword(){
        //different code with OTP
    }

     */
}
