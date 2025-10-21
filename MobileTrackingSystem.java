import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.util.HashMap;

public class MobileTrackingSystem {
    private static HashMap<String, String> mobileData = new HashMap<>();
    private static final String DATA_FILE = "mobileData.txt";

    public static void main(String[] args) {
        loadMobileData();

        JFrame frame = new JFrame("Mobile Tracking System");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        frame.add(panel);
        placeComponents(panel);

        frame.setVisible(true);
    }

    private static void placeComponents(JPanel panel) {
        panel.setLayout(null);

        JLabel userLabel = new JLabel("Enter Mobile ID:");
        userLabel.setBounds(10, 20, 150, 25);
        panel.add(userLabel);

        JTextField mobileField = new JTextField(20);
        mobileField.setBounds(150, 20, 165, 25);
        panel.add(mobileField);

        JButton trackButton = new JButton("Track");
        trackButton.setBounds(10, 80, 150, 25);
        panel.add(trackButton);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(10, 120, 400, 25);
        panel.add(resultLabel);

        JLabel addDataLabel = new JLabel("Add New Data:");
        addDataLabel.setBounds(10, 160, 150, 25);
        panel.add(addDataLabel);

        JLabel mobileIDLabel = new JLabel("Mobile ID:");
        mobileIDLabel.setBounds(10, 200, 150, 25);
        panel.add(mobileIDLabel);

        JTextField newMobileField = new JTextField(20);
        newMobileField.setBounds(150, 200, 165, 25);
        panel.add(newMobileField);

        JLabel locationLabel = new JLabel("Location:");
        locationLabel.setBounds(10, 240, 150, 25);
        panel.add(locationLabel);

        JTextField locationField = new JTextField(20);
        locationField.setBounds(150, 240, 165, 25);
        panel.add(locationField);

        JButton addButton = new JButton("Add Data");
        addButton.setBounds(10, 280, 150, 25);
        panel.add(addButton);

        JLabel addStatusLabel = new JLabel("");
        addStatusLabel.setBounds(10, 320, 400, 25);
        panel.add(addStatusLabel);

        // Button Actions
        trackButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String mobileID = mobileField.getText();
                String location = mobileData.getOrDefault(mobileID, "Mobile ID not found");
                resultLabel.setText("Result: " + location);
            }
        });

        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String newMobileID = newMobileField.getText();
                String newLocation = locationField.getText();

                if (newMobileID.isEmpty() || newLocation.isEmpty()) {
                    addStatusLabel.setText("Error: Both fields must be filled.");
                } else {
                    mobileData.put(newMobileID, newLocation);
                    saveMobileData();
                    addStatusLabel.setText("New data added successfully!");
                }
            }
        });
    }

    private static void loadMobileData() {
        try (BufferedReader br = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts.length >= 2) {
                    mobileData.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("No existing data found. Starting fresh.");
        }
    }

    private static void saveMobileData() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (String key : mobileData.keySet()) {
                bw.write(key + "," + mobileData.get(key));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}
