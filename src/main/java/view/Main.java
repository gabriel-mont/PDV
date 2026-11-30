import com.formdev.flatlaf.FlatLightLaf;
import view.Pdv;

public class Main {

    static void main(String[] args){
        FlatLightLaf.setup();
        Pdv janelaPrincipal = new Pdv();
        janelaPrincipal.setVisible(true);
    }
}
