package clientui;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;
public class mailer {
    public void createEmail(String User_Name,String Password,String Sender,String Receiver, String MessageSubject, String MessageContent) {
        //Set the properties to send email
        Properties Mail_Prop = new Properties();
        Mail_Prop.put("mail.smtp.host", "smtp.gmail.com");
        Mail_Prop.put("mail.smtp.port", "465");
        Mail_Prop.put("mail.smtp.auth", "true");
        Mail_Prop.put("mail.smtp.starttls.enable", "true");
        Mail_Prop.put("mail.smtp.ssl.protocols", "TLSv1.2");
        Mail_Prop.put("mail.smtp.socketFactory.port", "465");
        Mail_Prop.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        Session session = Session.getInstance(Mail_Prop, new javax.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(User_Name, Password);
                    }
                });
        try {
            Message Mail_Content = new MimeMessage(session);
            Mail_Content.setFrom(new InternetAddress(Sender));
            Mail_Content.setRecipients( Message.RecipientType.TO, InternetAddress.parse(Receiver) );
            Mail_Content.setSubject(MessageSubject);
            Mail_Content.setText(MessageContent);
            Transport.send(Mail_Content);
            System.out.println("Your Email has been sent successfully!");
        }
        catch (MessagingException e) {
            System.out.println("Email Sending Failed");
            e.printStackTrace();
        }
    }
}