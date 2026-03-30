package com.example.miniProyecto.service;

import com.mailjet.client.*;
import com.mailjet.client.errors.MailjetException;
import com.mailjet.client.resource.Emailv31;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    private final String apiKey = "e4520fa98ab4f409290118f08285a4d6";
    private final String apiSecret = "1e796a2b95d251b9405a040bccb9ec43";

    public void sendEmail(String toEmail, String subject, String message) throws MailjetException {
        MailjetClient client = new MailjetClient(apiKey, apiSecret);

        MailjetRequest request = new MailjetRequest(Emailv31.resource)
                .property(Emailv31.MESSAGES, new JSONArray()
                        .put(new JSONObject()
                                .put(Emailv31.Message.FROM, new JSONObject()
                                        .put("Email", "agustinmanyadiaz@gmail.com")
                                        .put("Name", "Agustin"))
                                .put(Emailv31.Message.TO, new JSONArray()
                                        .put(new JSONObject()
                                                .put("Email", toEmail)
                                                .put("Name", "Destinatario")))
                                .put(Emailv31.Message.SUBJECT, subject)
                                .put(Emailv31.Message.TEXTPART, message)
                                .put(Emailv31.Message.HTMLPART, "<h3>" + message + "</h3>")));

        MailjetResponse response = client.post(request);
        System.out.println(response.getStatus());
        System.out.println(response.getData());
    }
}