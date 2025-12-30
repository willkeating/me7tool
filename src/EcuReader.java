import java.util.Arrays;

public class EcuReader {
    private final SerialConnect connector;

    public EcuReader(SerialConnect connector) {//main read logic
        this.connector = connector;
    }

    /**
     * method to get security seed from the ecu.
     * @return the seed as byte array if successful, null if unsucessful
     */
    public byte[] requestSeed(){
        byte[] request = new byte[] { 0x27, 0x01};//security access bytes
        connector.sendBytes(request);

        byte[] response = new byte[8];//more than enough room
        int length;
        length = connector.readBytes(response);
        if(length<4||response[0] !=0x67||response[1] != 0x01){
            System.out.println("you fucker it dont work");
            printHex(response, length);
            return null;
        }
        byte[] seed = Arrays.copyOfRange(response, 2, length);
        System.out.println("seed found: ");
        printHex(seed, seed.length);
        return seed;

    }

    private void printHex(byte[] data, int length){
        for (int i=0; i<length; i++){
            System.out.printf("%02X ", data[i]);
        }
        System.out.println();
    }
    public boolean initializeEcu() {
        byte[] startSession = new byte[] {
                0x68, 0x6A, (byte) 0xF1, 0x03, 0x10, (byte) 0x81, (byte) (0x10 ^ 0x81)
        };

        connector.sendBytes(startSession); // Send start session command

        try {
            Thread.sleep(100); // Let ECU process
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        byte[] response = new byte[64];
        int actualBytes;
        actualBytes = connector.readBytes(response);

        System.out.print("ECU Response: ");
        printHex(response, actualBytes); // print reply from ecu

        // Validate response from ECU: typically starts with 0x02 0x6A 0x68 0x50 or 0x81
        if (actualBytes >= 4 &&
                response[0] == 0x02 && // Length
                response[1] == 0x6A && // From ECU
                response[2] == 0x68 && // To tester
                response[3] == (byte) 0x50 // Positive response (could also be 0x81 depending on ECU)
        ) {
            System.out.println("ECU session started");
            return true;
        }

        System.out.println("ECU session start failed");
        return false;
    }


    public byte[] readEcuFlash() {
        // Placeholder for future implementation
        return null;
    }}


