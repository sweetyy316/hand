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
 * 采购订单表(PurchaseOrder)实体类
 *
 * @author
 * @since 2025-08-12 16:34:44
 */

@Getter
@Setter
@ApiModel("采购订单表")
@VersionAudit
@ModifyAudit
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Table(name = "purchase_order")
public class PurchaseOrder extends AuditDomain {
    private static final long serialVersionUID = 713872792446663369L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_ORDERCODE = "ordercode";
    public static final String FIELD_ORDERNAME = "ordername";
    public static final String FIELD_ORDERTYPE = "ordertype";
    public static final String FIELD_PURCHASEMODE = "purchasemode";
    public static final String FIELD_SETTLEMENTCOMPANY = "settlementcompany";
    public static final String FIELD_RELATEDPLAN = "relatedplan";
    public static final String FIELD_TAXTOTALAMOUNT = "taxtotalamount";
    public static final String FIELD_UNTAXEDTOTALAMOUNT = "untaxedtotalamount";
    public static final String FIELD_TAXAMOUNT = "taxamount";
    public static final String FIELD_APPLYDEPT = "applydept";
    public static final String FIELD_APPLICANT = "applicant";
    public static final String FIELD_APPLYDATE = "applydate";
    public static final String FIELD_REMARK = "remark";
    public static final String FIELD_ORDERSTATUS = "orderstatus";
    public static final String FIELD_TOKEN = "token";
    public static final String FIELD_TENANT_ID = "tenantId";
    public static final String FIELD_INSTANCE_ID = "instanceId";

    @ApiModelProperty("ID，自增")
    @Id
    @GeneratedValue
    private Long id;

    @ApiModelProperty(value = "采购订单编码")
    private String ordercode;

    @ApiModelProperty(value = "采购订单名称")
    private String ordername;

    @ApiModelProperty(value = "采购类型（下拉单选）")
    private String ordertype;

    @ApiModelProperty(value = "采购方式（下拉单选）")
    private String purchasemode;

    @ApiModelProperty(value = "结算公司")
    private String settlementcompany;

    @ApiModelProperty(value = "关联采购计划")
    private String relatedplan;

    @ApiModelProperty(value = "含税总金额")
    private Double taxtotalamount;

    @ApiModelProperty(value = "未税总金额")
    private Double untaxedtotalamount;

    @ApiModelProperty(value = "税额")
    private Double taxamount;

    @ApiModelProperty(value = "申请部门")
    private String applydept;

    @ApiModelProperty(value = "申请人")
    private String applicant;

    @ApiModelProperty(value = "申请日期")
    private Date applydate;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "订单状态")
    private String orderstatus;

    @ApiModelProperty(value = "令牌")
    private String token;

    @ApiModelProperty(value = "租户ID")
    private Long tenantId;

    private Long instanceId;


}

