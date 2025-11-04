public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            DonorForm app = new DonorForm();
            app.setLocationRelativeTo(null);
            app.setVisible(true);
        });
    }
}
