package com.hand.demo.domain.entity;

import java.util.Date;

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
 * 采购订单子表（或对应业务表，根据实际场景命名）(PurchaseOrderItems)实体类
 *
 * @author
 * @since 2025-08-12 18:20:46
 */

@Getter
@Setter
@ApiModel("采购订单子表（或对应业务表，根据实际场景命名）")
@VersionAudit
@ModifyAudit
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Table(name = "purchase_order_items")
public class PurchaseOrderItems extends AuditDomain {
    private static final long serialVersionUID = -61507273885180057L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_NUMBER = "number";
    public static final String FIELD_ORGANIZATION = "organization";
    public static final String FIELD_CONSIGNEE = "consignee";
    public static final String FIELD_ACQUIRING = "acquiring";
    public static final String FIELD_DEPARTMENT = "department";
    public static final String FIELD_QUANTITY = "quantity";
    public static final String FIELD_COMMITMENTDATE = "commitmentdate";
    public static final String FIELD_DATEREQUIRED = "daterequired";
    public static final String FIELD_TAX = "tax";
    public static final String FIELD_TOKEN = "token";
    public static final String FIELD_TENANT_ID = "tenantId";
    public static final String FIELD_DETAIL_ID = "detailId";

    @ApiModelProperty("ID，自增")
    @Id
    @GeneratedValue
    private Long id;

    @ApiModelProperty(value = "编号")
    private Integer number;

    @ApiModelProperty(value = "组织（下拉单选）")
    private String organization;

    @ApiModelProperty(value = "收货方")
    private String consignee;

    @ApiModelProperty(value = "收单方")
    private String acquiring;

    @ApiModelProperty(value = "单位")
    private String department;

    @ApiModelProperty(value = "数量")
    private Integer quantity;

    @ApiModelProperty(value = "承诺日期")
    private Date commitmentdate;

    @ApiModelProperty(value = "需要日期")
    private Date daterequired;

    @ApiModelProperty(value = "税码")
    private String tax;

    @ApiModelProperty(value = "令牌")
    private String token;

    @ApiModelProperty(value = "租户ID")
    private Long tenantId;

    private Long detailId;


}

