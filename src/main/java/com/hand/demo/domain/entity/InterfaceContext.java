package com.hand.demo.domain.entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.choerodon.mybatis.annotation.ModifyAudit;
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
 * 接口上下文信息表(InterfaceContext)实体类
 *
 * @author
 * @since 2025-08-07 17:53:07
 */

@Getter
@Setter
@ApiModel("接口上下文信息表")
@VersionAudit
@ModifyAudit
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Table(name = "interface_context")
public class InterfaceContext extends AuditDomain {
    private static final long serialVersionUID = 112120338355401429L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_NAMESPACE = "namespace";
    public static final String FIELD_SERVER_CODE = "serverCode";
    public static final String FIELD_INTERFACE_CODE = "interfaceCode";
    public static final String FIELD_INFO = "info";
    public static final String FIELD_TENANT_ID = "tenantId";

    @Id
    @GeneratedValue
    private Long id;

    private String namespace;

    private String serverCode;

    private String interfaceCode;

    private String info;

    @ApiModelProperty(value = "租户ID", required = true)
    @NotNull
    private Long tenantId;


}

