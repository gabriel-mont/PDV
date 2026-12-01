import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import view.Pdv;
import view.Produto;

public class Main {

    static void main(String[] args){
        FlatLightLaf.setup();
        Pdv janelaPrincipal = new Pdv();
        janelaPrincipal.setVisible(true);
    }
}
