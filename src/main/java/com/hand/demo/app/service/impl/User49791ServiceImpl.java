package com.hand.demo.app.service.impl;

import io.choerodon.core.domain.Page;
import io.choerodon.core.exception.CommonException;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.User49791Service;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.User49791;
import com.hand.demo.domain.repository.User49791Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * 用户个人表(User49791)应用服务
 *
 * @author
 * @since 2025-07-24 17:33:53
 */
@Slf4j
@Service
public class User49791ServiceImpl implements User49791Service {
    @Autowired
    private User49791Repository user49791Repository;

    @Override
    public Page<User49791> selectList(PageRequest pageRequest, User49791 user49791) {
        return PageHelper.doPageAndSort(pageRequest, () -> user49791Repository.selectList(user49791));
    }

    @Override
    public void saveData(List<User49791> user49791s) {
        List<User49791> insertList = user49791s.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<User49791> updateList = user49791s.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        user49791Repository.batchInsertSelective(insertList);
        try {
            user49791Repository.batchUpdateByPrimaryKeySelective(updateList);
        } catch (Exception e) {
            //输出错误日志
            log.error("批量更新数据失败：{}", e.getMessage());
            throw new CommonException("error");
        }
        //user49791Repository.batchUpdateByPrimaryKeySelective(updateList);
    }

//    @Override
//    public User49791 login(User49791 user) {
//        User49791 loginUser = new User49791();
//        loginUser.setUserName(user.getUserName());
//        loginUser.setTenantId(1L); // 登录时租户ID为0
//        PageHelper.doPageAndSort(new PageRequest(), () -> user49791Repository.selectList(loginUser));
//
//
//        if (userList.getContent().isEmpty()) {
//            throw new CommonException("用户不存在");
//        }
//
//        User49791 existingUser = userList.getContent().get(0);
//        // 实际应用中应该使用加密密码比较
//        // if (!passwordEncoder.matches(user.getUserPassword(), existingUser.getUserPassword())) {
//        if (!existingUser.getUserPassword().equals(user.getUserPassword())) {
//            throw new CommonException("密码错误");
//        }
//        return existingUser;
//    }

    @Override
    public User49791 login(User49791 user) {
        User49791 loginUser = new User49791();
        loginUser.setUserName(user.getUserName());
        //loginUser.setTenantId(1L); // 登录时租户ID为0
        Page<User49791> userList =  PageHelper.doPageAndSort(new PageRequest(), () -> user49791Repository.selectList(loginUser));

        if (userList.getContent().isEmpty()) {
            throw new CommonException("用户不存在");
        }

        User49791 existingUser = userList.getContent().get(0);
        // 实际应用中应该使用加密密码比较
        // if (!passwordEncoder.matches(user.getUserPassword(), existingUser.getUserPassword())) {
        if (!existingUser.getUserPassword().equals(user.getUserPassword())) {
            throw new CommonException("密码错误");
        }
        return existingUser;
    }

    @Override
    public Map<String, Object> generateCaptcha() {
        Map<String, Object> captchaData = new HashMap<>();

        Random random = new Random();
        int num1 = random.nextInt(10) + 1; // 1-10之间的随机数
        int num2 = random.nextInt(10) + 1; // 1-10之间的随机数
        String[] operators = {"+", "-", "*"};
        String operator = operators[random.nextInt(operators.length)];

        // 计算正确答案
        int answer;
        switch (operator) {
            case "+": answer = num1 + num2; break;
            case "-": answer = num1 - num2; break;
            case "*": answer = num1 * num2; break;
            default: answer = 0;
        }

        // 构造表达式
        String expression = num1 + " " + operator + " " + num2;

        captchaData.put("expression", expression);
        captchaData.put("answer", answer);

        return captchaData;
    }
    
    @Override
    public List<User49791> saveUsers(Long organizationId, List<User49791> user49791s) {
//        // 验证密码长度
//        for(User49791 item : user49791s){
//            if (item.getUserPassword().length() < 6 || item.getUserPassword().length() > 30) {
//                // 密码长度必须在 {0} - {1} 位之间
//                throw new CommonException("tyy.warn.user.passLength", 6, 30);
//            }
//        }
        
        // 设置租户ID
        user49791s.forEach(item -> item.setTenantId(organizationId));
        
        // 调用保存数据方法
        saveData(user49791s);
        
        return user49791s;
    }
}