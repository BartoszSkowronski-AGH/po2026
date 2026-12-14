package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Accordion;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {

    @FXML
    private Accordion menuAccordion;


    @FXML
    private TextField modelSTextField;
    @FXML
    private TextField wagaSTextField;
    @FXML
    private TextField pozycjaSTextField;
    @FXML
    private TextField rejestracjaSTextField;
    @FXML
    private TextField predkoscSTextField;
    @FXML
    private TextField stanSTextField;
    @FXML
    private Button startButton;
    @FXML
    private Button offButton;


    @FXML
    private TextField nazwaGTextField;
    @FXML
    private TextField wagaGTextField;
    @FXML
    private TextField biegGTextField;
    @FXML
    private TextField cenaGTextField;
    @FXML
    private TextField lBiegowGTextField;
    @FXML
    private Button zwiekszBiegButton;
    @FXML
    private Button zmniejszBiegButton;


    @FXML
    private TextField nazwaETextField;
    @FXML
    private TextField wagaETextField;
    @FXML
    private TextField rpmETextField;
    @FXML
    private TextField cenaETextField;
    @FXML
    private TextField maxrpmETextField;
    @FXML
    private Button zwiekszRPMButton;
    @FXML
    private Button zmniejszRPMButton;


    @FXML
    private TextField nazwaCTextField;
    @FXML
    private TextField wagaCTextField;
    @FXML
    private TextField cenaCTextField;
    @FXML
    private TextField stanSprzeglaCTextField;
    @FXML
    private Button nacisnijSprzegloButton;
    @FXML
    private Button zwolnijSprzegloButton;


    @FXML
    private Pane mapaPane;
    @FXML
    private ImageView samochodIcon;

    Silnik silnik = new Silnik(6500, "Z18XER", 3000, 160);
    SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(5, "Skrzynia 5-biegowa",1500, 80);
    private Samochod samochod = new Samochod("Opel Astra", 1250, "EBE46947", silnik, skrzynia);

    public void onStartButton(ActionEvent actionEvent) {
        samochod.uruchom();
    }

    public void onOffButton(ActionEvent actionEvent) {
        samochod.zatrzymaj();
    }

    public void onZwiekszBieg(ActionEvent actionEvent) {
        try{
            skrzynia.zwiekszBieg();
        }
        catch(Exception e){
            System.out.print("wyjatek");
        }
    }

    public void onZmniejszBieg(ActionEvent actionEvent) {
        try{
            skrzynia.zmniejszBieg();
        }
        catch(Exception e){
            System.out.print("wyjatek");
        }
    }

    public void onZwiekszRPM(ActionEvent actionEvent) {
        silnik.zwiekszObroty();
    }

    public void onZmniejszRPM(ActionEvent actionEvent) {
        silnik.zmniejszObroty();
    }

    public void onNacisnijC(ActionEvent actionEvent) {
        skrzynia.getSprzeglo();
    }
}