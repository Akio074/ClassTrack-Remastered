module org.classtrack {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jdk.xml.dom;
    requires java.management;

    opens org.classtrack to javafx.fxml;
    exports org.classtrack;
}
