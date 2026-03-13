import javax.swing.JOptionPane;

public class BelajarPemrograman {
    public static void main(String[] args) {

        // Menampilkan kotak input
        String belajar = JOptionPane.showInputDialog("Anda sedang belajar apa?");
    
        // Menampilkan pesan
        JOptionPane.showMessageDialog(null, "belajar " + belajar + " sangat mudah");
    }
    
}
