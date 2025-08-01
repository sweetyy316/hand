package com.hand.demo.infra.util;

import com.hand.demo.infra.constant.Email;
import io.choerodon.core.oauth.DetailsHelper;
import org.hzero.boot.message.MessageClient;
import org.hzero.boot.message.entity.Receiver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.*;

import static com.hand.demo.infra.constant.Email.RECEIVER_GROUP_49791;

@Component
public class EmailUtil {

    @Autowired
    private MessageClient messageClient;


    public void email(String option, int role, String username, String imagename) {

        long tenantId = DetailsHelper.getUserDetails().getTenantId();

        String lang = DetailsHelper.getUserDetails().getLanguage();

        if (option.equals("register")) {

            // 指定消息接收人邮箱
            Receiver receiver = new Receiver().setEmail(Email.EMAIL_ADDRESS);
            List<Receiver> receiverList = Collections.singletonList(receiver);
            // 消息模板参数

            messageClient.sendEmail(tenantId, Email.TEST_49791,Email.REGISTER_49791, receiverList, null);
            // 站内信

            messageClient.sendWebMessage(tenantId, Email.REGISTER_49791,RECEIVER_GROUP_49791, null);
        } else if (option.equals("view")) {

            if (role == 1) {

                String language = DetailsHelper.getUserDetails().getLanguage();

                // 指定消息接收人邮箱
                Receiver receiver = new Receiver().setEmail(Email.EMAIL_ADDRESS);
                List<Receiver> receiverList = Collections.singletonList(receiver);
                // 消息模板参数
                Map<String, String> args = new HashMap<>(2);
                args.put("a", username);
                //获取当前时间
                args.put("b", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
                args.put("c", imagename);
                messageClient.sendEmail(tenantId, Email.TEST_49791, Email.UPLOAD_49791_ADMIN_LOOK, receiverList, args);

            }
        } else if (option.equals("download")) {
            if (role == 1) {

                String language = DetailsHelper.getUserDetails().getLanguage();

                // 指定消息接收人邮箱
                Receiver receiver = new Receiver().setEmail(Email.EMAIL_ADDRESS);
                List<Receiver> reList = Collections.singletonList(receiver);
                // 消息模板参数
                Map<String, String> args = new HashMap<>(2);
                args.put("a", username);
                //获取当前时间
                args.put("b", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
                args.put("c", imagename);
                messageClient.sendEmail(tenantId, Email.TEST_49791, Email.ADMIN_DOWNLOAD_49791, reList, args);
            }
        } else if (option.equals("upload")) {

            //站内信
            // 消息模板参数
            Map<String, String> args = new HashMap<>(2);
            args.put("image", imagename);
            // 通过内置参数，指定站内信手动确认
            //args.put(HmsgBootConstant.InternalParam.VOICE, "1");
            messageClient.sendWebMessage(tenantId, Email.UPLOAD_49791, Email.RECEIVER_GROUP_49791, args);
        }
    }

}