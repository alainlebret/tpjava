package tp04.sb;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class FXMLController {
    @FXML private Label leLabel;
    @FXML private Button leBouton;

    public void setTexteLabel(ActionEvent actionEvent) {
        if (leLabel.getText().equals("Ceci est un label")) {
            leLabel.setText("La tête à Toto");
        } else {
            leLabel.setText("Ceci est un label");
        }
    }

    public void onQuitteEnChanson(ActionEvent actionEvent) {
        System.out.println("C'est fini... Sniff...");
        try { Thread.sleep(1000); } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.exit(0);
    }
}