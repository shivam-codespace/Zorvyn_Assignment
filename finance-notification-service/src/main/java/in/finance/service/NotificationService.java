package in.finance.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

@Service
public class NotificationService {

    @Autowired
    private JavaMailSender mailSender;

    @Async
    public void sendNotification(Long userId, String message) {

        try {
            String userEmail = getUserEmail(userId);

            sendEmail(userEmail, message);

            System.out.println("✅ Email sent successfully to User: " + userId);

        } catch (Exception e) {
            System.err.println("❌ Failed to send email to User: " + userId);
            e.printStackTrace();
        }
    }

    

    private void sendHtmlEmail(String toEmail, String message) throws Exception {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

        helper.setTo(toEmail);
        helper.setSubject("Finance App Notification");
        helper.setFrom("www.sharma.117@gmail.com");

        String htmlContent = "<h3>Notification</h3><p>" + message + "</p>";
        helper.setText(htmlContent, true);

        mailSender.send(mimeMessage);
    }

 
    private String getUserEmail(Long userId) {
        // TODO: Fetch from database
        return "receiver-email@gmail.com";
    }
}