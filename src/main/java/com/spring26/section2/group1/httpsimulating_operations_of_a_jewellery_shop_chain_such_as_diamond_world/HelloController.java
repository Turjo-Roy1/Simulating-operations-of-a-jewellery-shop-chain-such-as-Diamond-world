package com.spring26.section2.group1.httpsimulating_operations_of_a_jewellery_shop_chain_such_as_diamond_world;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
