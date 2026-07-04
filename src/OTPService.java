import java.util.Random;

public class OTPService {
    private Random random;

    public OTPService() {
        this.random = new Random();
    }

    public String generateOTP() {
        // Generates a 6-digit number between 100000 and 999999
        int otpVal = 100000 + random.nextInt(900000);
        return String.valueOf(otpVal);
    }

    public void sendOTP(String phoneNumber, String otp) {
        System.out.println("\n----------------------------------");
        System.out.println("SMS sent to " + phoneNumber + ":");
        System.out.println("OTP : " + otp);
        System.out.println("----------------------------------");
    }
}
