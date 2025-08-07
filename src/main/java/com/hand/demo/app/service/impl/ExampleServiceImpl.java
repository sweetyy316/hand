package com.hand.demo.app.service.impl;

import com.hand.demo.app.service.ExampleService;
//import org.hzero.boot.interfaces.sdk.dto.RequestPayloadDTO;
//import org.hzero.boot.interfaces.sdk.dto.ResponsePayloadDTO;
//import org.hzero.boot.interfaces.sdk.invoke.InterfaceInvokeSdk;
import org.hzero.boot.interfaces.sdk.dto.RequestPayloadDTO;
import org.hzero.boot.interfaces.sdk.dto.ResponsePayloadDTO;
import org.hzero.boot.interfaces.sdk.invoke.InterfaceInvokeSdk;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.hzero.boot.platform.lov.adapter.LovAdapter;

import java.util.HashMap;

/**
 * ExampleServiceImpl
 */
@Service
public class ExampleServiceImpl implements ExampleService {

    @Autowired
    InterfaceInvokeSdk interfaceInvokeSdk;

    private  void setInterfaceInvokeSdk(InterfaceInvokeSdk interfaceInvokeSdk){
        this.interfaceInvokeSdk = interfaceInvokeSdk;
    }

    @Override
    public ResponsePayloadDTO interfaceTest() {
        String namespace = "HZERO_TRAIN_XIAN";
        String interfaceCode = "49791";
        String serverCode = "49791";

        RequestPayloadDTO payload = new RequestPayloadDTO();

        HashMap<String,String> paramMap = new HashMap<>();
        paramMap.put("X-Bce-Signature","AppCode/4b948784791843ab96ea8c2803f8d360");
        paramMap.put("Authorization","123");
        payload.setMediaType("application/json;charset=UTF-8");
        payload.setHeaderParamMap(paramMap);

        HashMap<String,String> paramMap2 = new HashMap<>();
        paramMap2.put("areaCn","西安");
        payload.setRequestParamMap(paramMap2);

        payload.setRequestMethod("GET");



        return interfaceInvokeSdk.invoke(namespace,
                serverCode,
                interfaceCode,
                payload);
    }
}
