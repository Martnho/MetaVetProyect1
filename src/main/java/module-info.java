module cl.duocuc.metavetproyect {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens cl.duocuc.metavetproyect to javafx.fxml;
    opens cl.duocuc.metavetproyect.controlador to javafx.fxml;
    opens cl.duocuc.metavetproyect.modelo to javafx.base;
    exports cl.duocuc.metavetproyect;
}