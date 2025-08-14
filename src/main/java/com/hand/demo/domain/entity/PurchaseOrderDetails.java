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
 * 采购订单详情表（根据实际业务场景命名）(PurchaseOrderDetails)实体类
 *
 * @author
 * @since 2025-08-13 17:41:46
 */

@Getter
@Setter
@ApiModel("采购订单详情表（根据实际业务场景命名）")
@VersionAudit
@ModifyAudit
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Table(name = "purchase_order_details")
public class PurchaseOrderDetails extends AuditDomain {
    private static final long serialVersionUID = 327390874292893045L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_MATERIAL = "material";
    public static final String FIELD_CATEGORY = "category";
    public static final String FIELD_SUMMARY = "summary";
    public static final String FIELD_DEPARTMENT = "department";
    public static final String FIELD_QUANTITY = "quantity";
    public static final String FIELD_PRICEEXCLUDETAX = "priceexcludetax";
    public static final String FIELD_PRICEINCLUDETAX = "priceincludetax";
    public static final String FIELD_COMMITTEDDATE = "committeddate";
    public static final String FIELD_QUESTDATE = "questdate";
    public static final String FIELD_EXAM = "exam";
    public static final String FIELD_REMARK = "remark";
    public static final String FIELD_TOKEN = "token";
    public static final String FIELD_TENANT_ID = "tenantId";
    public static final String FIELD_ORDER_ID = "orderId";
    public static final String FIELD_TTYPE = "ttype";

    @ApiModelProperty("ID，自增")
    @Id
    @GeneratedValue
    private Long id;

    @ApiModelProperty(value = "物料（下拉单选）")
    private String material;

    @ApiModelProperty(value = "类别（多行文本）")
    private String category;

    @ApiModelProperty(value = "摘要")
    private String summary;

    @ApiModelProperty(value = "单位")
    private String department;

    @ApiModelProperty(value = "数量")
    private Integer quantity;

    @ApiModelProperty(value = "不含税单价")
    private Double priceexcludetax;

    @ApiModelProperty(value = "含税单价")
    private Double priceincludetax;

    @ApiModelProperty(value = "已承诺日期")
    private Date committeddate;

    @ApiModelProperty(value = "需要日期")
    private Date questdate;

    @ApiModelProperty(value = "是否一次验收（下拉单选）")
    private String exam;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "令牌")
    private String token;

    @ApiModelProperty(value = "租户ID")
    private Long tenantId;

    private Long orderId;

    private String ttype;

}

