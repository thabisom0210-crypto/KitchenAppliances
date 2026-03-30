import javax.swing.*;
import java.awt.*;

public class KitchenGUI extends JFrame {
    private Toaster toaster = new Toaster();
    private Oven oven = new Oven();
    private JTextField targetField;
    
    public KitchenGUI() {
        setTitle("Kitchen Control Panel");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(0, 2, 10, 10));
        
        // TOASTER 
        add(new JLabel(" TOASTER", JLabel.CENTER)).setFont(new Font("Arial", Font.BOLD, 16));
        JPanel toasterPanel = new JPanel(new GridLayout(2, 1));
        JButton toastBtn = new JButton("TOAST (45s)");
        JButton cancelBtn = new JButton("CANCEL");
        toastBtn.addActionListener(e -> toaster.toast());
        cancelBtn.addActionListener(e -> toaster.cancel());
        toasterPanel.add(toastBtn);
        toasterPanel.add(cancelBtn);
        add(toasterPanel);
        
        // OVEN  
        add(new JLabel(" OVEN", JLabel.CENTER)).setFont(new Font("Arial", Font.BOLD, 16));
        JPanel ovenPanel = new JPanel(new GridLayout(5, 1));
        
        // Target
        JPanel targetPnl = new JPanel();
        targetField = new JTextField("70", 3);
        targetPnl.add(new JLabel("Target:"));
        targetPnl.add(targetField);
        ovenPanel.add(targetPnl);
        
        // Mode buttons
        String[] modes = {"bake", "grill", "both", "OFF"};
        for (String m : modes) {
            JButton btn = new JButton(m.toUpperCase());
            btn.addActionListener(e -> {
                oven.setTargetTemp(Integer.parseInt(targetField.getText()));
                oven.setMode(m);
            });
            ovenPanel.add(btn);
        }
        add(ovenPanel);
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KitchenGUI());
    }
}
