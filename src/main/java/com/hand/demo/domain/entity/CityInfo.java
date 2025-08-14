package com.hand.demo.domain.entity;

import com.alibaba.fastjson.annotation.JSONField;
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
 * 城市信息表(CityInfo)实体类
 *
 * @author
 * @since 2025-08-07 17:50:59
 */

@Getter
@Setter
@ApiModel("城市信息表")
@VersionAudit
@ModifyAudit
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Table(name = "city_info")
public class CityInfo extends AuditDomain {
    private static final long serialVersionUID = 338647746913819234L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_AREA_CN = "areaCn";
    public static final String FIELD_NATION_CN = "nationCn";
    public static final String FIELD_AREA_ID = "areaId";
    public static final String FIELD_AREA_CODE = "areaCode";
    public static final String FIELD_NATION_EN = "nationEn";
    public static final String FIELD_CITY_EN = "cityEn";
    public static final String FIELD_PROV_CN = "provCn";
    public static final String FIELD_PROV_EN = "provEn";
    public static final String FIELD_AREA_EN = "areaEn";
    public static final String FIELD_CITY_CN = "cityCn";
    public static final String FIELD_INFO = "info";
    public static final String FIELD_TENANT_ID = "tenantId";

    @Id
    @GeneratedValue
    private Long id;

    @JSONField(name = "areaCn")
    private String areaCn;
    @JSONField(name = "nationCn")
    private String nationCn;
    @JSONField(name = "areaId")
    private String areaId;
    @JSONField(name = "areaCode")
    private String areaCode;
    @JSONField(name = "nationEn")
    private String nationEn;
    @JSONField(name = "cityEn")
    private String cityEn;
    @JSONField(name = "provCn")
    private String provCn;
    @JSONField(name = "provEn")
    private String provEn;
    @JSONField(name = "areaEn")
    private String areaEn;
    @JSONField(name = "cityCn")
    private String cityCn;

    private String info;

    @ApiModelProperty(value = "租户ID", required = true)
    @NotNull
    private Long tenantId;


}

