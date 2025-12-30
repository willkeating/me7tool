import javax.swing.*;
import com.fazecast.jSerialComm.SerialPort;
import java.awt.*;
import java.awt.event.ActionEvent;


public class AppWindow extends JFrame {//extends from javax.swing
    private JComboBox<String> portSelector;
    private JTextArea logArea;
    private SerialConnect connector;
    private EcuReader reader;

    public AppWindow(){
        setTitle("ME7.5 Read/Write tool");
        setSize(500,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Select Port: "));
        portSelector = new JComboBox<>();
        for (SerialPort port : SerialPort.getCommPorts()) {
            portSelector.addItem(port.getSystemPortName());
        }
        topPanel.add(portSelector);
        JButton button = new JButton("Connect + Start Session");
        button.addActionListener(this::handleConnect);
        topPanel.add(button);
        add(topPanel, BorderLayout.NORTH);

        // Log display area
        logArea = new JTextArea();
        logArea.setEditable(false);
        add(new JScrollPane(logArea), BorderLayout.CENTER);

        setVisible(true);
    }

    private void handleConnect(ActionEvent event) {
        String portName = (String) portSelector.getSelectedItem();
        if (portName == null) {
            showError("No port selected.");
            return;
        }

        connector = new SerialConnect();
        if (!connector.connect(portName, 10400)) {
            showError("Could not open port.");
            return;
        }

        reader = new EcuReader(connector);
        log("Connected to " + portName);

        if (!reader.initializeEcu()) {
            showError("ECU session failed.");
            connector.close();
            return;
        }

        log("ECU session started.");

        byte[] seed = reader.requestSeed();
        if (seed == null) {
            showError("Failed to retrieve seed.");
        } else {
            log("Seed retrieved.");
        }

        connector.close();
        log("Disconnected.");
    }

    private void log(String msg) {
        logArea.append(msg + "\n");
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
        log("ERROR: " + msg);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AppWindow::new);
    }
}
