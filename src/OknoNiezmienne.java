import javax.swing.*;

class MojeOkno extends JFrame {
    public MojeOkno() {
        setTitle("Okno stałe");
        setResizable(false);
        setSize(400, 100);
        setLocation(50, 50);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}


public class OknoNiezmienne {
    public static void main(String[] args) {
        MojeOkno mojeOkno = new MojeOkno();
        mojeOkno.setVisible(true);
    }
}