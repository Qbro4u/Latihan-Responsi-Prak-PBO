package main;

import controller.CandidateController;
import view.MainView;
import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("Nama: Krocasadigandra Arzaq Kubro Muhammad");
        System.out.println("NIM: 123240015");
        System.out.println("Kelas: IF-C");
        System.out.println("==========================================");
               
        SwingUtilities.invokeLater(() -> {
            MainView view = new MainView();
            CandidateController controller = new CandidateController(view);
            view.setVisible(true);
            System.out.println("Aplikasi berjalan dengan sukses!");
        });
    }
}