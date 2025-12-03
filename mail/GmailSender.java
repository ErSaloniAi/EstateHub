package mail;

import FileConcate.FileMerger;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import realestate.Customer;
import realestate.RealEstate;

import java.io.File;
import java.util.Properties;

public class GmailSender {

    public static void gmail() {

        String sender = "estatehub807@gmail.com";
        String appPassword = "bpbx wjuf vchc ylyv";
        String receiver = RealEstate.emailID;

        // File to attach (merged PDF or text)
        File attachment = FileMerger.mergeFiles(Customer.cityName);

        Properties prop = new Properties();
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.starttls.enable", "true");
        prop.put("mail.smtp.host", "smtp.gmail.com");
        prop.put("mail.smtp.port", "587");
        prop.put("mail.smtp.ssl.protocols", "TLSv1.2");
        Session session = Session.getInstance(prop, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(sender, appPassword);
            }
        });

        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(sender));
            msg.setRecipient(Message.RecipientType.TO, new InternetAddress(receiver));
            msg.setSubject("Property Details from ESTATE HUB");

            // TEXT BODY PART
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText("Dear User,\n\nFind attached the property details you purchased.\n\nRegards,\nESTATE HUB");

            // ATTACHMENT PART
            MimeBodyPart attachmentPart = new MimeBodyPart();
            attachmentPart.attachFile(attachment);

            // MULTIPART (TEXT + FILE)
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(textPart);
            multipart.addBodyPart(attachmentPart);

            msg.setContent(multipart);

            // SEND
            Transport.send(msg);
            System.out.println("Email sent successfully with attachment!");

        } catch (SendFailedException sfe) {
            System.out.println("❌ Email sending failed.");

            if (sfe.getInvalidAddresses() != null) {
                System.out.println("❌ Invalid Email Address: ");
                for (Address a : sfe.getInvalidAddresses()) {
                    System.out.println(a.toString());
                }
            }

            if (sfe.getValidUnsentAddresses() != null) {
                System.out.println("⚠️ Valid but UN-SENT Email Addresses: ");
                for (Address a : sfe.getValidUnsentAddresses()) {
                    System.out.println(a.toString());
                }
            }

        } catch (MessagingException e) {
            System.out.println("❌ Messaging exception occurred: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ General exception: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        GmailSender.gmail();
    }
}


