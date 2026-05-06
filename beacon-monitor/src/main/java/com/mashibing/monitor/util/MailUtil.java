package com.mashibing.monitor.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

/**
 * @author 郑大仙丶
 * @version V1.0.0
 */
@Component
@RefreshScope
@Slf4j
public class MailUtil {

    @Value("${spring.mail.username}")
    private String from;

    @Value("${spring.mail.tos}")
    private String tos;

    @Resource
    private JavaMailSender javaMailSender;


    public void sendEmail(String subject, String text) throws MessagingException {
        // 构建MimeMessage对象
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();

        // 给邮件指定信息
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);
        helper.setTo(tos.split(","));
        setInfo(subject, text, helper);

        // 发送邮件
        javaMailSender.send(mimeMessage);
        log.info("邮件已发送至: {}, 主题: {}, 正文：{}", tos, subject, text);
    }

    public void sendEmail(String to, String subject, String text) throws MessagingException {
        // 构建MimeMessage对象
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();

        // 给邮件指定信息
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);
        helper.setTo(to);
        setInfo(subject, text, helper);

        // 发送邮件
        javaMailSender.send(mimeMessage);
        log.info("邮件已发送至: {}, 主题: {}, 正文：{}", to, subject, text);
    }

    private void setInfo(String subject, String text, MimeMessageHelper helper) throws MessagingException {
        helper.setFrom(from);
        helper.setSubject(subject);
        helper.setText(text, true);
    }


}
