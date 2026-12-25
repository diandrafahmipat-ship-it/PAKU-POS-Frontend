package main;

import client.KlienApiPos;
import controller.KasirController;
import controller.RiwayatController;
import javax.swing.SwingUtilities;
import service.CartService;
import view.MainFrame;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            CartService cartService = new CartService();
            KlienApiPos klienApi = new KlienApiPos();
            RiwayatController riwayatController = new RiwayatController(mainFrame, klienApi);
            new KasirController(mainFrame, cartService, klienApi, riwayatController);
            mainFrame.showPage("DASHBOARD");
            mainFrame.setVisible(true);
        });
    }
}
