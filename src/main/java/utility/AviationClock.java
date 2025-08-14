package utility;

 public class AviationClock {

    public void clockMethod1(){
        //
        this.clockMethod3();
    }

    void clockMethod2(){
        this.clockMethod1();
        this.clockMethod3();
        //
    }

    private void clockMethod3(){
        //
    }

}
