package com.hand.demo.app.service.impl;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.hand.demo.domain.entity.User49791;
import com.hand.demo.domain.repository.User49791Repository;
import org.hzero.boot.imported.app.service.IDoImportService;
import org.hzero.boot.imported.infra.validator.annotation.ImportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.hzero.boot.imported.app.service.ImportHandler;

import java.io.IOException;

@ImportService(templateCode = "HAND_TYY")
public class ImportServiceImpl implements IDoImportService {

    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private User49791Repository repository;
    @Override
    public Boolean doImport(String data) {
        User49791 user;
        try {
            user = objectMapper.readValue(data, User49791.class);
        } catch (IOException e) {
            // 失败
            return false;
        }

        repository.insertSelective(user);
        // 成功
        return true;
    }
}