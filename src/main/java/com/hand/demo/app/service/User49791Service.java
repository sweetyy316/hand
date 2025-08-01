package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.core.oauth.CustomUserDetails;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.User49791;

import java.util.List;
import java.util.Map;

/**
 * 用户个人表(User49791)应用服务
 *
 * @author
 * @since 2025-07-24 17:33:53
 */
public interface User49791Service {

    /**
     * 查询数据
     *
     * @param pageRequest 分页参数
     * @param user49791s  查询条件
     * @return 返回值
     */
    Page<User49791> selectList(PageRequest pageRequest, User49791 user49791s);

    /**
     * 保存数据
     *
     * @param user49791s 数据
     */
    void saveData(List<User49791> user49791s);

    User49791 login(User49791 user);

    /**
     * 生成数学计算验证码
     *
     * @return 包含表达式和答案的验证码数据
     */
    Map<String, Object> generateCaptcha();
    
    /**
     * 保存用户数据（包含业务逻辑）
     * @param organizationId 组织ID
     * @param user49791s 用户数据列表
     * @return 保存后的用户数据列表
     */
    List<User49791> saveUsers(Long organizationId, List<User49791> user49791s);

    /**
     * 获取登录用户数据（包含业务逻辑）
     * @return 用户数据列表
     */
    CustomUserDetails getCustomUserdetails();

    /**
     * 发送邮件
     */
    void sendEmail(String option, int role,String username,String imagename);


    User49791 changeLanguage(String option, Long userId);
}