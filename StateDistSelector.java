import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class StateDistSelector {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Indian States & Districts");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(520, 260);
        frame.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel title = new JLabel("Select an Indian State / UT to view districts");
        title.setFont(new Font("Arial", Font.BOLD, 15));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        frame.add(title, gbc);

        JLabel stateLabel = new JLabel("State / UT:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        frame.add(stateLabel, gbc);

        // ALL STATES + UTS
        String[] states = {
            "Andhra Pradesh","Arunachal Pradesh","Assam","Bihar","Chhattisgarh",
            "Goa","Gujarat","Haryana","Himachal Pradesh","Jharkhand",
            "Karnataka","Kerala","Madhya Pradesh","Maharashtra","Manipur",
            "Meghalaya","Mizoram","Nagaland","Odisha","Punjab",
            "Rajasthan","Sikkim","Tamil Nadu","Telangana","Tripura",
            "Uttar Pradesh","Uttarakhand","West Bengal",
            "Andaman & Nicobar Islands","Chandigarh","Dadra & Nagar Haveli and Daman & Diu",
            "Delhi","Jammu & Kashmir","Ladakh","Lakshadweep","Puducherry"
        };

        JComboBox<String> stateBox = new JComboBox<>(states);
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.WEST;
        frame.add(stateBox, gbc);

        JLabel result = new JLabel("Districts will appear here");
        result.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        frame.add(result, gbc);

        // DISTRICT DATA (representative)
        HashMap<String, String> districtMap = new HashMap<>();

        districtMap.put("Maharashtra", "Pune, Mumbai, Nagpur");
        districtMap.put("Karnataka", "Bengaluru, Mysuru, Hubli");
        districtMap.put("Tamil Nadu", "Chennai, Coimbatore, Madurai");
        districtMap.put("Uttar Pradesh", "Lucknow, Kanpur, Varanasi");
        districtMap.put("Gujarat", "Ahmedabad, Surat, Vadodara");
        districtMap.put("Rajasthan", "Jaipur, Jodhpur, Udaipur");
        districtMap.put("West Bengal", "Kolkata, Howrah, Durgapur");
        districtMap.put("Telangana", "Hyderabad, Warangal, Nizamabad");
        districtMap.put("Kerala", "Thiruvananthapuram, Kochi, Kozhikode");
        districtMap.put("Madhya Pradesh", "Bhopal, Indore, Gwalior");
        districtMap.put("Bihar", "Patna, Gaya, Bhagalpur");
        districtMap.put("Punjab", "Amritsar, Ludhiana, Jalandhar");
        districtMap.put("Haryana", "Gurugram, Faridabad, Panipat");
        districtMap.put("Odisha", "Bhubaneswar, Cuttack, Rourkela");
        districtMap.put("Assam", "Guwahati, Dibrugarh, Silchar");
        districtMap.put("Delhi", "New Delhi, Central Delhi, South Delhi");

        // Action
        stateBox.addActionListener(e -> {
            String selected = (String) stateBox.getSelectedItem();
            String districts = districtMap.getOrDefault(
                selected, "District data not added"
            );
            result.setText("Districts: " + districts);
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
