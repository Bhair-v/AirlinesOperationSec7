module cse213.airlinesoperationsec7 {
    requires javafx.controls;
    requires javafx.fxml;


    opens cse213.airlinesoperationsec7 to javafx.fxml;
    exports cse213.airlinesoperationsec7;
    exports user;
    opens user to javafx.fxml;
}