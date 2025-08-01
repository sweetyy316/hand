package com.hand.demo.domain.entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.choerodon.mybatis.annotation.ModifyAudit;
import io.choerodon.mybatis.annotation.MultiLanguage;
import io.choerodon.mybatis.annotation.MultiLanguageField;
import io.choerodon.mybatis.annotation.VersionAudit;
import io.choerodon.mybatis.domain.AuditDomain;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;

/**
 * 用户个人表(User49791)实体类
 *
 * @author
 * @since 2025-07-24 17:33:53
 */

@Getter
@Setter
@ApiModel("用户个人表")
@VersionAudit
@ModifyAudit
@MultiLanguage
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Table(name = "user_49791")
public class User49791 extends AuditDomain {
    private static final long serialVersionUID = 631074867360179854L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_INFO = "info";
    public static final String FIELD_TENANT_ID = "tenantId";
    public static final String FIELD_USER_NAME = "userName";
    public static final String FIELD_USER_PASSWORD = "userPassword";
    public static final String FIELD_USER_PHONE = "userPhone";
    public static final String FIELE_ROLE = "role";


    @Id
    @GeneratedValue
    private Long id;

    @ApiModelProperty(value = "备注")
    private String info;

    @ApiModelProperty(value = "租户ID", required = true)
    @NotNull
    private Long tenantId;

    @ApiModelProperty(value = "用户名称", required = true)
    @NotBlank
    @MultiLanguageField
    private String userName;

    @ApiModelProperty(value = "用户密码", required = true)
    @NotBlank
    private String userPassword;

    //用户电话
    @ApiModelProperty(value = "用户电话")
    private String phonenumber;

    //用户角色
    @ApiModelProperty(value = "用户角色")
    private Integer role;
}

