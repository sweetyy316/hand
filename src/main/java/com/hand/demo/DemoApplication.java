package com.hand.demo;

import org.hzero.boot.platform.lov.adapter.LovAdapter;
import org.hzero.core.helper.LanguageHelper;
import org.hzero.core.message.MessageAccessor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import io.choerodon.resource.annoation.EnableChoerodonResourceServer;
import org.hzero.boot.platform.lov.annotation.LovValue;
import org.springframework.scheduling.annotation.EnableAsync;



//@EnableAsync
@EnableChoerodonResourceServer
@EnableDiscoveryClient
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
//        LanguageHelper.setDefaultLanguage("en_US");
//        System.out.println(LanguageHelper.language());
//        String ms1 = MessageAccessor.getMessageLocal("tyy.info.user.registerSuccess",LanguageHelper.locale()).getDesc();
//
//        System.out.println(ms1);
        SpringApplication.run(DemoApplication.class, args);
    }
}


