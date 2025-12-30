import javax.swing.*;//jfilechooser and JOptionPane

import com.fazecast.jSerialComm.SerialPort;

/**
 * class responsible for all gui things
 */
public class EcuGui {

    public String promptForPort(SerialPort[] ports) {

        String[] portNames = new String[ports.length];
        for (int i = 0; i < ports.length; i++) {
        portNames[i]= ports[i].getSystemPortName();}
        return (String) JOptionPane.showInputDialog(
                null,                                      // Parent component (null = center on screen)
                "enter which port you are using:",          // Message shown to user
                "Port Selected",                          // Title of the dialog box
                JOptionPane.QUESTION_MESSAGE,              // Message type (shows question icon)
                null,                                      // No custom icon
                portNames,                                 // The options (array of COM port names)
                portNames.length > 0 ? portNames[0] : null // Default selection (first port if available)
        );

    }
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(null, message, "info", JOptionPane.INFORMATION_MESSAGE);
    }
    public void showError(String message) {
        JOptionPane.showMessageDialog(null, message,  "error", JOptionPane.ERROR_MESSAGE);
    }}

