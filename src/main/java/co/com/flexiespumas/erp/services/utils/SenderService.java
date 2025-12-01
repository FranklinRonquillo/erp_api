package co.com.flexiespumas.erp.services.utils;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamSource;
import org.springframework.http.MediaType;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.utils.TemplateNamesEnum;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.objects.utils.SenderPhoneObj;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class SenderService {

    private final JavaMailSender javaMailSender;
    private final TemplateEngine templateEngine;

    @Value("${service.sender.mobile.api.key}")
    private String mobileXApiKey;
    @Value("${service.sender.mobile.url}")
    private String serviceMovileUrl;
    @Value("${service.smtp.email.from}")
    private String emailFrom;

    @Value("${spring.service.app.send.mails}")
    private boolean sendEmail;
    @Value("${spring.service.app.send.sms}")
    private boolean sendSms;

    public void sendPhoneMessage(String phoneNumber, String message) {
        try {
            if (sendSms) {
                SenderPhoneObj senderPhoneObj = new SenderPhoneObj(phoneNumber, message);

                RestClient restClient = RestClient.create();
                restClient.post()
                        .uri(serviceMovileUrl)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(senderPhoneObj)
                        .accept(MediaType.APPLICATION_JSON)
                        .header("api-key", mobileXApiKey)
                        .retrieve()
                        .body(HashMap.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error sending message to phone service: " + e.getMessage());
        }
    }

    public void sendEmailMessage(String email, String subject, String message) {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "utf-8");
        try {
            if (sendEmail) {
                email = email.toLowerCase();
                helper.setFrom(emailFrom);
                helper.setTo(email);
                helper.setSubject(subject);
                helper.setText(message, true);
                javaMailSender.send(mimeMessage);
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error sending to email service: " + e.getMessage());
        }
    }

    public void sendEmailWithTemplate(String email, String subject, String templateName,
                                      Map<String, Object> templateModel) {
        try {
            if (sendEmail) {
                Context context = new Context();
                context.setVariables(templateModel);

                MimeMessage mimeMessage = this.javaMailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "utf-8");
                email = email.toLowerCase();
                helper.setFrom(emailFrom);
                helper.setTo(email);
                helper.setSubject(subject);

                // Cargamos la platilla html
                String htmlContent = this.templateEngine.process(templateName, context);
                helper.setText(htmlContent, true);

                this.loadResources(helper, templateName);
                this.javaMailSender.send(mimeMessage);
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error sending to email service: " + e.getMessage());
        }
    }

    public void sendEmailMessageWithAttachment(
            String email, String subject,
            String templateName, Map<String, Object> templateModel,
            String archivoName, byte[] archivo) {
        try {
            if (sendEmail) {
                // Creamos el contexto de thymeleaf con las variables del modelo
                Context context = new Context();
                context.setVariables(templateModel);

                MimeMessage mimeMessage = this.javaMailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "utf-8");
                email = email.toLowerCase();
                helper.setFrom(emailFrom);
                helper.setTo(email);
                helper.setSubject(subject);

                // Cargamos la platilla html
                String htmlContent = this.templateEngine.process(templateName, context);
                helper.setText(htmlContent, true);

                //Cargamos las imagenes para el template
                this.loadResources(helper, templateName);

                // Crear InputStreamSource para el archivo Excel
                InputStreamSource inputStreamSource = new ByteArrayResource(archivo);

                // Adjuntamos el archivo Excel
                helper.addAttachment(archivoName + ".xlsx", inputStreamSource,
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

                this.javaMailSender.send(mimeMessage);
            }
        } catch (MessagingException e) {
            e.printStackTrace();
            throw new BadRequestException(ExceptionCodeEnum.C01SNDR03);
        }
    }

    private void loadResources(MimeMessageHelper helper, String templateName) {
        if (templateName.equals(TemplateNamesEnum.STANDARIZATION_ID.getValue())) {
            try {
                ClassPathResource resource = new ClassPathResource("static/images/email/macropay.png");
                helper.addInline("macropay", resource);

                resource = new ClassPathResource("static/images/email/person.png");
                helper.addInline("person", resource);

                resource = new ClassPathResource("static/images/email/facebook.png");
                helper.addInline("facebook", resource);

                resource = new ClassPathResource("static/images/email/instagram.png");
                helper.addInline("instagram", resource);

                resource = new ClassPathResource("static/images/email/linkedin.png");
                helper.addInline("linkedin", resource);

                resource = new ClassPathResource("static/images/email/backgroundImage.png");
                helper.addInline("backgroundImage", resource);
            } catch (MessagingException e) {
                e.printStackTrace();
            }
        }
    }
}