package com.cnatii.mom.common.core.utils.email;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.mail.Mail;
import cn.hutool.extra.mail.MailAccount;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.vo.EmailPutVo;
import com.sun.mail.util.MailSSLSocketFactory;
import lombok.extern.slf4j.Slf4j;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.URLDataSource;
import javax.mail.*;
import javax.mail.internet.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Properties;

/**
 * 类名称：EmailUtils
 * <p>
 * 描述：电子邮件发送工具类
 * 创建人: lifuhao
 * 创建时间: 2024/05/18 09:19:59
 */
@Slf4j
public class EmailUtils {

    /**
     * 发送带附件的邮件  安全协议不匹配 需要删除java.security文件中的SSLv3, TLSv1, TLSv1.1 才发送成功
     *
     * @param toemailList 发送人列表
     * @param ccemailList 抄送人列表
     * @param subject     邮件主题
     * @param msg         邮件内容
     * @param courseList  课件附件的地址集合
     * @param account     邮件账户信息
     */
    public static void sendMail(List<String> toemailList, List<String> ccemailList, String subject, String msg, List<EmailPutVo> courseList, MailAccount account)
            throws GeneralSecurityException, MalformedURLException {

        log.info("发送邮件请求参数:toemailList:{}, ccemailList:{}, subject:{}, msg:{}, courseList:{}, account:{}", toemailList, ccemailList, subject, msg, courseList, account);

        // 获取系统属性
        Properties properties = System.getProperties();
        // 设置邮件服务器
        properties.setProperty("mail.smtp.host", account.getHost());
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.port", account.getPort());
        MailSSLSocketFactory sf = new MailSSLSocketFactory();
        sf.setTrustAllHosts(true);
        properties.put("mail.smtp.ssl.enable", account.isSslEnable());
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.ssl.socketFactory", sf);
        // 获取默认session对象
        Session session = Session.getDefaultInstance(properties, new Authenticator() {
            public PasswordAuthentication getPasswordAuthentication() { // qq邮箱服务器账户、第三方登录授权码
                return new PasswordAuthentication(account.getFrom(), account.getPass()); // 发件人邮件用户名、密码
            }
        });

        try {
            //创建MimeMessage 对象
            MimeMessage message = new MimeMessage(session);
            //设置发送人
            message.setFrom(new InternetAddress(account.getFrom()));
            //设置接收人(批量)
            message.setRecipients(Message.RecipientType.TO, getInternetAddress(toemailList));
            //设置抄送人(批量)
            message.setRecipients(Message.RecipientType.CC, getInternetAddress(ccemailList));
            //设置邮件主题
            message.setSubject(subject);
            // 创建普通消息部分
            BodyPart messageBodyPart = new MimeBodyPart();
            messageBodyPart.setText(msg);

            // 创建多重消息
            Multipart multipart = new MimeMultipart();
            // 设置多重消息的文本消息部分
            multipart.addBodyPart(messageBodyPart);
            //设置多重消息的附件部分
            URL url;
            for (EmailPutVo activityCourse : courseList) {
                // 发送多个附件部分
                messageBodyPart = new MimeBodyPart();
                String path = activityCourse.getFilePath();
                String fileName = activityCourse.getFileName();
                // 设置要发送附件的文件IO流
                url = new URL(path);
                DataSource source = new URLDataSource(url);
                messageBodyPart.setDataHandler(new DataHandler(source));
                //设置附件名称
                messageBodyPart.setFileName(MimeUtility.encodeText(fileName));
                multipart.addBodyPart(messageBodyPart);
            }

            //设置最终的邮件
            message.setContent(multipart);
            //发送
            Transport.send(message);
        } catch (Exception e) {
            log.error("邮件发送失败", e);
        }
    }

    // 转换为InternetAddress数组
    public static InternetAddress[] getInternetAddress(List<String> mailList) throws AddressException {
        int length = mailList.size();
        if (length == 0) {
            return null;
        }
        InternetAddress[] internetAddresses = new InternetAddress[length];
        for (int i = 0; i < length; i++) {
            if (StrUtil.isNotBlank(mailList.get(i))) {
                internetAddresses[i] = new InternetAddress(mailList.get(i));
            }
        }
        return internetAddresses;
    }


    /**
     * 邮件撤回
     *
     */
    public static void recallEmail(MailAccount account, String subject) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", account.getHost());
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(account.getUser(), account.getPass());
            }
        });

        try {
            Store store = session.getStore("imaps");
            store.connect(account.getHost(), account.getUser(), account.getPass());

            Folder folder = store.getFolder("Sent");
            folder.open(Folder.READ_WRITE);

            Message[] messages = folder.getMessages();
            for (Message message : messages) {
                if (message.getSubject().equals(subject)) {
                    message.setFlag(Flags.Flag.DELETED, true);
                    System.out.println("Email recalled successfully!");
                    break;
                }
            }

            folder.close(true);
            store.close();
        } catch (Exception e) {
            log.error("邮件撤回失败", e);
        }
    }

    /**
     * 电子邮件发送  hutool版 邮件发送
     *
     * @param toemailList 发送人列表
     * @param ccemailList 抄送人列表
     * @param subject     邮件主题
     * @param msg         邮件内容
     * @param courseList  课件附件的地址集合
     */
    public static void emailConfirm(List<String> toemailList, List<String> ccemailList, String subject, String msg, List<EmailPutVo> courseList,MailAccount account) {
        InputStream inputStream = null;

        try {
            account.setSslEnable(account.isSslEnable());
            //安踏邮件发送需要，别改动，可以抽成配置 zhuangwj
            account.setStarttlsEnable(false);
            account.setCustomProperty("mail.smtp.ssl.trust", "*");
            account.setCustomProperty("mail.smtp.starttls.enable", "false");
            account.setCustomProperty("mail.smtp.starttls.required", "false");


            MailSSLSocketFactory sslSocketFactory = new MailSSLSocketFactory();
            sslSocketFactory.setTrustAllHosts(true);
            account.setCustomProperty("mail.smtp.ssl.socketFactory", sslSocketFactory);
            Mail mail = Mail.create(account)
                    .setTos(toemailList.toArray(String[]::new))
                    .setCcs(ccemailList.toArray(String[]::new))
                    .setTitle(subject)
                    .setContent(msg)
                    .setHtml(true);

            if (CollUtil.isNotEmpty(courseList)){
                // 加载xls文档URL
                URL url = new URL(courseList.get(0).getFilePath());
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                inputStream = conn.getInputStream();
                // 格式化日期时间为字符串  作为文件名
                String fileName = courseList.get(0).getFileName();
                // 获取字节数组
                byte[] bytesPdf = readInputStream(inputStream);
                mail.setFiles(FileUtil.writeBytes(bytesPdf,fileName));
            }
            log.info("send : " + mail.send());
        } catch (Exception e) {
            log.error("发送邮件失败!", e);
            throw new ServiceException("发送邮件失败!");
        }
    }


    /**
     * 读取输入流  (InputStream转字节数组)
     *
     * @param inputStream 输入流
     * @return {@link byte[] }
     * @author lifuhao
     * @date 2024/07/15 16:55:40
     */
    public static byte[] readInputStream(InputStream inputStream) throws IOException {
        byte[] buffer = new byte[1024];
        int len = 0;
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        while ((len = inputStream.read(buffer)) != -1) {
            bos.write(buffer, 0, len);
        }
        bos.close();
        return bos.toByteArray();
    }


}