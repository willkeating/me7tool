import com.fazecast.jSerialComm.SerialPort;
public class SerialConnect {//handles all serial comm logic
    private SerialPort port;//var to hold serialport object ie the com port

    public boolean connect(String portName, int baudRate) {
        port = SerialPort.getCommPort(portName); //get reference for port
        port.setComPortParameters(baudRate, 8, SerialPort.ONE_STOP_BIT, SerialPort.NO_PARITY);
        /*
        baudRate/10400 is standard baud needed, 8 is amount of data bits per byte, ONE_STOP_BIT, single stop bit at end of each byte,
        NO_PARITY bit for kwp2000 protocol. total of 10 bits 1 start, 8 info, 1 stop
        (send at 10400 baud using 8 n 1) ( the start stop bits will be added but we need to set a stop length.
        */
        port.setComPortTimeouts(SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 2000, 2000);//set both time outs to 2 seconds
        return port.openPort(); //return true if successful for other methods
    }

    public void sendBytes(byte[] data) {
        port.writeBytes(data, data.length);
    }

    public int readBytes(byte[] buffer,int length, int offset) {
        return port.readBytes(buffer, length ,offset);
    }


    public void close() {
        if (port != null && port.isOpen()) {
            port.closePort();
        }
    }
}
