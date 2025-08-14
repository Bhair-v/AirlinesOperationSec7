package cse213.airlinesoperationsec7;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import nonuser.Aircraft;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class MainApplicationClass extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource("CreateNewPassengerView.fxml"));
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
    }

    public static void main(String[] args) {
        //stage.show();
        float f = (float) 3.5;

        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            Aircraft a1 = new Aircraft("Airbus A320 Neo", 12345678, 185);
            Aircraft a2 = new Aircraft("Boeing 737 Max", 223456789, 175);

            //writing to text file
            FileWriter fw = new FileWriter("Aircraft.txt");
            fw.write(a1.toString("Without Prompt"));
            fw.write(a2.toString("Without Prompt"));
            fw.close();

            //writing to binary file
            fos = new FileOutputStream("Aircraft.bin");
            oos = new ObjectOutputStream(fos);
            oos.writeObject(a1);
            oos.writeObject(a2);
            oos.close();




        }
        catch(Exception e){
            ///
        }
        launch();
    }
}