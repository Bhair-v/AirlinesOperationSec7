package cse213.airlinesoperationsec7;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import nonuser.Aircraft;
import utility.AppendableObjectOutputStream;

import java.io.*;

public class MainApplicationClass2 extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplicationClass2.class.getResource("CreateNewPassengerView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();

        Passenger p1 = new Passenger(), p2, p3;
        p2 = new Passenger();
        p3 = p1;
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());


        //p2.printTicket();
        //p2.

        FileOutputStream fos1 = null, fos2 = null;
        DataOutputStream dos = null;
        ObjectOutputStream oos = null;

        try {
            Aircraft a1 = new Aircraft("Airbus A320 Neo", 12345678, 185);
            Aircraft a2 = new Aircraft("Boeing 737 Max", 223456789, 175);
            Aircraft a3 = new Aircraft("Boeing 787 DreamLiner", 44446789, 350);

            //writing to text file
            FileChooser fc = new FileChooser();
            File f = fc.showSaveDialog(null);
            //File f = new File("Aircraft.txt");
            //FileWriter fw = new FileWriter("Aircraft.txt", true);
            if(f != null) {
                FileWriter fw = new FileWriter(f, true);
                fw.write(a3.toString("Without Prompt"));
                //fw.write(a1.toString("Without Prompt"));
                //fw.write(a2.toString("Without Prompt"));
                fw.close();

            }
            else{
                //Alert for no file selected to write
            }


            //writing to binary file using Data Stream
            fos1 = new FileOutputStream("AircraftData.bin");
            dos = new DataOutputStream(fos1);
            dos.writeUTF(a1.getModel());
            dos.writeInt(a1.getRegNo());
            dos.writeInt(a1.getSeatCapacity());
            dos.writeUTF(a2.getModel());
            dos.writeInt(a2.getRegNo());
            dos.writeInt(a2.getSeatCapacity());
            dos.close();


            //writing to binary file using Object Stream
            File f2 = new File("AircraftObjects.bin");
            if(f2.exists()){
                fos2 = new FileOutputStream(f2, true);
                oos = new AppendableObjectOutputStream(fos2);
            }
            else{
                fos2 = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos2);
            }

            //oos.writeObject(a1);
            //oos.writeObject(a2);
            oos.writeObject(a3);
            oos.writeObject(
                    new Aircraft(
                            "ATR 650", 555566, 45
                    )
            );
            oos.close();
        }
        catch(Exception e){
            ///
        }
    }

    public static void main(String[] args) {
        //stage.show();
        //float f = (float) 3.5;


        launch();
    }
}