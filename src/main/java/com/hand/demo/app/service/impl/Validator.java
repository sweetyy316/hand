package com.hand.demo.app.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hand.demo.domain.entity.User49791;
import com.hand.demo.domain.repository.User49791Repository;
import org.apache.commons.collections.CollectionUtils;
import org.hzero.boot.imported.app.service.BatchValidatorHandler;
import org.hzero.boot.imported.infra.validator.annotation.ImportValidator;
import org.hzero.boot.imported.infra.validator.annotation.ImportValidators;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;


import static org.apache.poi.ss.usermodel.CellValue.getError;

@ImportValidators({
        @ImportValidator(templateCode = "HAND_TYY", concurrencyValidateFlag = true)
})
public class Validator extends BatchValidatorHandler {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private User49791Repository repository;

    public boolean validate(List<String> data) {
                for (String datum : data) {
                    User49791 user49791 = new User49791();
                    try {
                        user49791 = objectMapper.readValue(datum, User49791.class);

                        // 校验用户名称是否已存在
                        String userName = user49791.getUserName();
                        if (userName != null) {
                            User49791 queryUser = new User49791();
                            queryUser.setUserName(userName.trim());
                            List<User49791> userList = repository.selectList(queryUser);
                            if (!CollectionUtils.isEmpty(userList)) {
                                addErrorMsg(data.indexOf(datum), "用户名称已存在");
                            }
                        }

                        // 校验用户密码
                        String userPassword = user49791.getUserPassword();
                        if (userPassword != null && userPassword.length() < 6) {
                            addErrorMsg(data.indexOf(datum), "用户密码长度至少为6位");
                        }

                        // 可以添加更多字段的校验逻辑

                    } catch (JsonProcessingException e) {
                        addErrorMsg(data.indexOf(datum), "数据解析失败: " + e.getMessage());
                    }
                }
                // 如果有错误信息，则返回false，否则返回true
                return true;
            }
}
