package com.example;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class MailServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Properties props = new Properties();
        props.put("mail.smtp.host", "maildev");
        props.put("mail.smtp.port", "1025");

        Session session = Session.getInstance(props, null);

        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress("from@example.com"));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse("to@example.com", false));
            msg.setSubject("Test Jakarta EE via Maildev");
            msg.setText("Ceci est un e-mail de test.");
            Transport.send(msg);

            resp.getWriter().write("Email envoyé !");
        } catch (MessagingException e) {
            resp.getWriter().write("Erreur : " + e.getMessage());
        }
    }
}
