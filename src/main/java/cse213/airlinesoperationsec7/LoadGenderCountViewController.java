package cse213.airlinesoperationsec7;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;

public class LoadGenderCountViewController
{
    @javafx.fxml.FXML
    private Label othersCountLabel;
    @javafx.fxml.FXML
    private Label maleCountLabel;
    @javafx.fxml.FXML
    private Label femaleCountLabel;

    //private int maleCount;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void goBackToDashboardButtonOnAction(ActionEvent actionEvent) {

    }

    public void receiveGenderCounts(int mCount, int fCount, int oCount){
        maleCountLabel.setText(Integer.toString(mCount));
        femaleCountLabel.setText(Integer.toString(fCount));
        othersCountLabel.setText(Integer.toString(oCount));
        //maleCount=mCount;
    }
}