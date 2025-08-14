package cse213.airlinesoperationsec7;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;

public class CreateNewPassengerViewController
{
    @javafx.fxml.FXML
    private TextField phoneNoTextField;
    @javafx.fxml.FXML
    private TextField nidTextField;
    @javafx.fxml.FXML
    private RadioButton femaleRadioButton;
    @javafx.fxml.FXML
    private TextField emailTextField;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private RadioButton maleRadioButton;
    @javafx.fxml.FXML
    private TextField ppNoTextField;
    @javafx.fxml.FXML
    private RadioButton othersRadioButton;
    @javafx.fxml.FXML
    private DatePicker dobDatePicker;
    @javafx.fxml.FXML
    private TextArea addressTextArea;
    @javafx.fxml.FXML
    private ComboBox<String> genderToFilterComboBox;

    @javafx.fxml.FXML
    private TableColumn<Passenger,String> ppnoTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Passenger,String> nameTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Passenger,String> genderTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Passenger,Long> nidTableColumn;
    //private TableColumn<Passenger,String> nidTableColumn;
    @javafx.fxml.FXML
    private TableView<Passenger> passengerTableView;
    @javafx.fxml.FXML
    private TableColumn<Passenger,LocalDate> dobTableColumn;
    //private TableColumn<Passenger,String> dobTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Passenger,String> emailTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Passenger,String> addressTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Passenger,String> phoneTableColumn;


    ToggleGroup tg;
    ArrayList<Passenger> passengerList;

    @javafx.fxml.FXML
    public void initialize() {
        tg = new ToggleGroup();
        maleRadioButton.setToggleGroup(tg);
        femaleRadioButton.setToggleGroup(tg);
        othersRadioButton.setToggleGroup(tg);


        genderToFilterComboBox.getItems().addAll("ALL","Male","Female","Others");
        passengerList = new ArrayList<Passenger>();

        nidTableColumn.setCellValueFactory( new PropertyValueFactory<Passenger,Long>("nId") );
        ppnoTableColumn.setCellValueFactory( new PropertyValueFactory<Passenger,String>("ppNo") );
        nameTableColumn.setCellValueFactory( new PropertyValueFactory<Passenger,String>("name") );
        genderTableColumn.setCellValueFactory( new PropertyValueFactory<Passenger,String>("gender") );
        dobTableColumn.setCellValueFactory( new PropertyValueFactory<Passenger,LocalDate>("dob") );
        addressTableColumn.setCellValueFactory( new PropertyValueFactory<Passenger,String>("address") );
        emailTableColumn.setCellValueFactory( new PropertyValueFactory<Passenger,String>("email") );
        phoneTableColumn.setCellValueFactory( new PropertyValueFactory<Passenger,String>("phoneNo") );

    }

    @javafx.fxml.FXML
    public void createNewPassengerAndShowButtonOnAction(ActionEvent actionEvent) {
        /*
        Passenger p1 = new Passenger();
        p1.showPassengerInfoToConsole();
        Passenger p2;

         */

        String gender="";
        if(maleRadioButton.isSelected())
            gender="Male";
        else if(femaleRadioButton.isSelected())
            gender="Female";
        else if(othersRadioButton.isSelected())
            gender="Others";

        //Passenger p;
        passengerList.add(
            new Passenger(
                Long.parseLong(nidTextField.getText()),
                ppNoTextField.getText(),
                nameTextField.getText(),
                gender,
                emailTextField.getText(),
                phoneNoTextField.getText(),
                addressTextArea.getText(),
                dobDatePicker.getValue()
            )
        );

        nidTextField.clear(); nameTextField.clear();
        addressTextArea.clear(); ppNoTextField.clear();
        emailTextField.clear();phoneNoTextField.clear();

        if(maleRadioButton.isSelected()) maleRadioButton.setSelected(false);
        else if(femaleRadioButton.isSelected()) femaleRadioButton.setSelected(false);
        else if(othersRadioButton.isSelected()) othersRadioButton.setSelected(false);

        //passengerList.add(p);

        /*
        //p2.showPassengerInfoToConsole();
        System.out.println(p2.toString());
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText("Passenger Info:");
        a.setContentText(p2.toString("\n"));
        a.showAndWait();


         */


    }

    @javafx.fxml.FXML
    public void showFilteredPassengetButtonOnAction(ActionEvent actionEvent) {
        passengerTableView.getItems().clear();
        if(genderToFilterComboBox.getValue().equals("ALL")){
            for(Passenger p: passengerList){
                passengerTableView.getItems().add(p);
            }
        }
        else{
            for(Passenger p: passengerList) {
                if (genderToFilterComboBox.getValue().equals(p.getGender())) {
                    passengerTableView.getItems().add(p);
                }
            }
        }
    }

    @javafx.fxml.FXML
    public void saveToPdfButtonOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader myFxmlLoader = new FXMLLoader(MainApplicationClass2.class.getResource("FilteredOutputToPdfView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            Stage newStage = new Stage();
            newStage.setTitle("Output PDF");
            newStage.setScene(nextScene);
            newStage.show();
        }
        catch(Exception e){
            // exception handling code
        }

    }

    @javafx.fxml.FXML
    public void loadGenderCountOnSameStageButtonOnMouseClicked(Event event) {
        try {

            int maleCount=0, femaleCount=0, othersCount=0;
            for(Passenger p: passengerTableView.getItems()){
                if(p.getGender().equals("Male"))
                    maleCount++;
                else if(p.getGender().equals("Female"))
                    femaleCount++;
                else if(p.getGender().equals("Others"))
                    othersCount++;
            }


            FXMLLoader myFxmlLoader = new FXMLLoader(MainApplicationClass2.class.getResource("LoadGenderCountView.fxml"));
            Scene nextScene = new Scene(myFxmlLoader.load());
            //Stage newStage = new Stage();
            Stage duplicateStage =
                    (Stage)((Node)event.getSource()).getScene().getWindow();
            duplicateStage.setTitle("Output PDF");
            duplicateStage.setScene(nextScene);

            //LoadGenderCountViewController nextController = new LoadGenderCountViewController();
            LoadGenderCountViewController nextController
                    = myFxmlLoader.getController();
            //nextController.receiveGenderCounts(maleCount, femaleCount, othersCount);
            nextController.receiveGenderCounts(2,3,1);


            duplicateStage.show();
        }
        catch(Exception e){
            // exception handling code
        }


    }
    /*
    @javafx.fxml.FXML
    public void showFilteredPassengetButtonOnAction(ActionEvent actionEvent) {
        String filteredOutputContent = "";
        if(genderToFilterComboBox.getValue().equals("ALL")){
            for(Passenger p: passengerList){
                filteredOutputContent += (p.toString() + "\n");
            }
        }
        else{
            for(Passenger p: passengerList) {
                if (genderToFilterComboBox.getValue().equals(p.getGender())) {
                    filteredOutputContent += (p.toString() + "\n");
                }
            }
        }

        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setHeaderText("Passenger Info:");
        a.setContentText(filteredOutputContent);
        a.showAndWait();
    }

     */

}