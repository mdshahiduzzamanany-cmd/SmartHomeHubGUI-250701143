import javax.swing.*;
import java.awt.*;

public class SmartHomeGUI extends JFrame {

    private final UserManager userManager = new UserManager();
    private final Device light = new Device("Light", "💡");
    private final Device fan = new Device("Fan", "🌀");

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainPanel = new JPanel(cardLayout);

    // Control Panel Labels
    private JLabel lightStatusLabel;
    private JLabel fanStatusLabel;

    public SmartHomeGUI() {
        setTitle("Smart Home Automation Hub");
        setSize(350, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window on screen

        // Add both screens to the CardLayout
        mainPanel.add(createAuthPanel(), "AUTH");
        mainPanel.add(createControlPanel(), "CONTROL");

        add(mainPanel);
        setVisible(true);
    }

    // Screen 1: Login & Sign Up
    private JPanel createAuthPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField idField = new JTextField();
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");
        JButton signUpBtn = new JButton("Sign Up");

        panel.add(new JLabel("User ID:"));
        panel.add(idField);
        panel.add(new JLabel("Password:"));
        panel.add(passField);
        panel.add(signUpBtn);
        panel.add(loginBtn);

        // Sign Up Action
        signUpBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            String pass = new String(passField.getPassword()).trim();
            String result = userManager.signUp(id, pass);
            JOptionPane.showMessageDialog(this, result);
        });

        // Login Action
        loginBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            String pass = new String(passField.getPassword()).trim();

            if (userManager.login(id, pass)) {
                idField.setText("");
                passField.setText("");
                updateDeviceLabels();
                cardLayout.show(mainPanel, "CONTROL"); // Switch to Control Panel
            } else {
                JOptionPane.showMessageDialog(this, "❌ Invalid ID or Password!");
            }
        });

        return panel;
    }

    // Screen 2: Smart Home Control Panel
    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        lightStatusLabel = new JLabel(light.getStatus());
        fanStatusLabel = new JLabel(fan.getStatus());

        JButton toggleLightBtn = new JButton("Toggle Light");
        JButton toggleFanBtn = new JButton("Toggle Fan");
        JButton statusBtn = new JButton("Check Status");
        JButton logoutBtn = new JButton("Logout");

        panel.add(lightStatusLabel);
        panel.add(toggleLightBtn);
        panel.add(fanStatusLabel);
        panel.add(toggleFanBtn);
        panel.add(statusBtn);
        panel.add(logoutBtn);

        // Toggle Light
        toggleLightBtn.addActionListener(e -> {
            light.toggle();
            updateDeviceLabels();
        });

        // Toggle Fan
        toggleFanBtn.addActionListener(e -> {
            fan.toggle();
            updateDeviceLabels();
        });

        // Show Popup Status
        statusBtn.addActionListener(e -> {
            String status = light.getStatus() + "\n" + fan.getStatus();
            JOptionPane.showMessageDialog(this, status, "Device Status", JOptionPane.INFORMATION_MESSAGE);
        });

        // Logout Action
        logoutBtn.addActionListener(e -> {
            cardLayout.show(mainPanel, "AUTH"); // Switch back to Login screen
        });

        return panel;
    }

    private void updateDeviceLabels() {
        lightStatusLabel.setText(light.getStatus());
        fanStatusLabel.setText(fan.getStatus());
    }

    public static void main(String[] args) {
        // Run GUI safely on Swing's Event Dispatch Thread
        SwingUtilities.invokeLater(SmartHomeGUI::new);
    }
}
