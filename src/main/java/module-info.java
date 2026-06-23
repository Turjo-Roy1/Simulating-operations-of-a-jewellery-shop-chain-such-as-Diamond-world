module com.spring26.section2.group1.httpsimulating_operations_of_a_jewellery_shop_chain_such_as_diamond_world {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.spring26.section2.group1.httpsimulating_operations_of_a_jewellery_shop_chain_such_as_diamond_world to javafx.fxml;
    exports com.spring26.section2.group1.httpsimulating_operations_of_a_jewellery_shop_chain_such_as_diamond_world;
}