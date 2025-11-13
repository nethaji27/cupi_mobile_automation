package Utils;

import java.util.*;
import java.util.regex.*;
import jakarta.mail.*;
import jakarta.mail.internet.MimeMultipart;

public class TestOtpFetch {

    public static void main(String[] args) {
        try {
            // Replace with your Gmail and App Password
            String email = "nethaji@escrowstack.io";
            String appPassword = "zstu fsso bkiz gghq";

            System.out.println("🚀 Starting OTP fetch test...");

            String otp = getOtpFromGmail(email, appPassword);

            System.out.println("✅ Fetched OTP: " + otp);

            if (otp != null && !otp.isEmpty()) {
                System.out.println("🎯 OTP logic works perfectly!");
            } else {
                System.out.println("❌ OTP was not found. Check the email content or sender.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getOtpFromGmail(String username, String appPassword) throws Exception {
        Properties props = new Properties();
        props.put("mail.store.protocol", "imaps");
        props.put("mail.imap.timeout", "10000");
        props.put("mail.imap.connectiontimeout", "10000");

        Session session = Session.getInstance(props, null);
        Store store = session.getStore("imaps");
        store.connect("imap.gmail.com", username, appPassword);

        Folder inbox = store.getFolder("INBOX");
        inbox.open(Folder.READ_ONLY);

        String otp = null;

        System.out.println("📧 Checking for latest OTP email from noreply@getcupi.com ...");

        // Retry up to 30 seconds (6 tries × 5s)
        for (int attempt = 0; attempt < 6; attempt++) {
            int messageCount = inbox.getMessageCount();
            int start = Math.max(1, messageCount - 20); // only check last 20 messages
            Message[] messages = inbox.getMessages(start, messageCount);

            List<Message> otpMessages = new ArrayList<>();
            for (Message msg : messages) {
                Address[] fromAddresses = msg.getFrom();
                if (fromAddresses != null && fromAddresses.length > 0) {
                    String sender = fromAddresses[0].toString();
                    if (sender.contains("noreply@getcupi.com")) {
                        otpMessages.add(msg);
                    }
                }
            }

            if (!otpMessages.isEmpty()) {
                otpMessages.sort(Comparator.comparing(m -> {
                    try { return m.getReceivedDate(); } 
                    catch (Exception e) { return new Date(0); }
                }));

                Message latest = otpMessages.get(otpMessages.size() - 1);
                System.out.println("✅ Found email: " + latest.getSubject());

                String body = getText(latest).trim();
                System.out.println("📩 Email body preview: " + body.substring(0, Math.min(body.length(), 80)) + "...");

                otp = extractOtp(body);
                if (otp != null && !otp.isEmpty()) break;
            } else {
                System.out.println("⚠️ No emails yet from noreply@getcupi.com.");
            }

            Thread.sleep(5000);
            System.out.println("🔁 Retrying (" + (attempt + 1) + "/6)...");
        }

        inbox.close(false);
        store.close();

        if (otp == null) throw new Exception("otp not found in email");
        System.out.println("✅ OTP Found: " + otp);
        return otp;
    }

    // --- Extract OTP specifically after "Your Cupi Login Otp is :" ---
    private static String extractOtp(String text) {
        Pattern pattern = Pattern.compile("Your Cupi Login Otp is\\s*[:]?\\s*\\*?\\*?(\\d{4,8})\\*?\\*?");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            return matcher.group(1); // returns the correct OTP
        }
        return null;
    }

    // --- Safely extract text from any message type ---
    private static String getText(Part part) throws Exception {
        String result = "";
        if (part.isMimeType("text/plain")) {
            result = part.getContent().toString();
        } else if (part.isMimeType("text/html")) {
            result = part.getContent().toString().replaceAll("<[^>]*>", ""); // strip HTML tags
        } else if (part.isMimeType("multipart/*")) {
            MimeMultipart multipart = (MimeMultipart) part.getContent();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < multipart.getCount(); i++) {
                sb.append(getText(multipart.getBodyPart(i)));
            }
            result = sb.toString();
        } else if (part.isMimeType("message/rfc822")) {
            result = getText((Part) part.getContent());
        }
        return result;
    }

}
