package cse213.airlinesoperationsec7;

import javafx.scene.control.Label;
import nonuser.Aircraft;

import java.io.*;

public class FilteredOutputToPdfViewController
{
    @javafx.fxml.FXML
    private Label outpotLabel;

    @javafx.fxml.FXML
    public void initialize() {
        FileInputStream fis1 = null, fis2 = null;
        DataInputStream dis = null;
        ObjectInputStream ois = null;
        String str = "";

        try {
            //reading from binary file using Data Stream
            str += "Data from AircraftData.bin File:\n";
            fis1 = new FileInputStream("AircraftData.bin");
            dis = new DataInputStream(fis1);
            str+= ( "Model:" + dis.readUTF() + "," );
            str+= ( "RegNo:" + dis.readInt()  + "," );
            str+= ( "NoOfSeat:" + dis.readInt()  + "\n" );

            str+= ( "Model:" + dis.readUTF() + "," );
            str+= ( "RegNo:" + dis.readInt()  + "," );
            str+= ( "NoOfSeat:" + dis.readInt()  + "\n" );
            dis.close();

            //reading from binary file using Object Stream
            str += "\nObjects from AircraftObjects.bin File:\n";
            fis2 = new FileInputStream("AircraftObjects.bin");
            ois = new ObjectInputStream(fis2);
            Aircraft obj = null;

            while(true){
                obj = (Aircraft)ois.readObject();
                str += obj.toString() + "\n";
            }
            //outpotLabel.setText(str);
        }
        catch(Exception e){
            try{
                outpotLabel.setText(str);
                ois.close();
            }
            catch(Exception e2){
                //
            }
        }

    }
}