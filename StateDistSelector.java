import javax.swing.*;
import java.awt.*;

public class StateDistSelector {
    public static void main(String[] args) {
        JFrame frame = new JFrame("State & Districts");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        // Use GridBagLayout for neat alignment
        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // spacing around components

        JLabel titleLabel = new JLabel("Select a State to view districts:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        frame.add(titleLabel, gbc);

        JLabel stateLabel = new JLabel("State:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        frame.add(stateLabel, gbc);

        String[] states = {"Maharashtra", "Karnataka", "Tamil Nadu"};
        JComboBox<String> stateList = new JComboBox<>(states);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        frame.add(stateList, gbc);

        JLabel resultLabel = new JLabel("Districts will appear here");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        frame.add(resultLabel, gbc);

        stateList.addActionListener(e -> {
            String selectedState = (String) stateList.getSelectedItem();
            String districts = switch (selectedState) {
                case "Maharashtra" -> "Pune, Mumbai, Nagpur";
                case "Karnataka" -> "Bengaluru, Mysore";
                case "Tamil Nadu" -> "Chennai, Coimbatore";
                default -> "No districts available";
            };
            resultLabel.setText("Districts: " + districts);
        });

        frame.setLocationRelativeTo(null); // Center the frame on screen
        frame.setVisible(true);
    }
}
