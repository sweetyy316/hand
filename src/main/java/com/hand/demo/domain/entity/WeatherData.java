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

/**
 * 天气数据主表(WeatherData)实体类
 *
 * @author
 * @since 2025-08-07 17:51:42
 */

@ApiModel("天气数据主表")
@VersionAudit
@ModifyAudit
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Table(name = "weather_data")
public class WeatherData extends AuditDomain {
    private static final long serialVersionUID = -72582989818249148L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_DAY_ID = "dayId";
    public static final String FIELD_NIGHT_ID = "nightId";
    public static final String FIELD_CITY_INFO_ID = "cityInfoId";
    public static final String FIELD_NOW_WEATHER_ID = "nowWeatherId";
    public static final String FIELD_DESCRIPTION = "description";
    public static final String FIELD_CODE = "code";
    public static final String FIELD_INFO = "info";
    public static final String FIELD_TENANT_ID = "tenantId";

    @Id
    @GeneratedValue
    private Long id;

    private Long dayId;

    private Long nightId;

    private Long cityInfoId;

    private Long nowWeatherId;

    private Object description;

    private String code;

    private String info;

    @ApiModelProperty(value = "租户ID", required = true)
    @NotNull
    private Long tenantId;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDayId() {
        return dayId;
    }

    public void setDayId(Long dayId) {
        this.dayId = dayId;
    }

    public Long getNightId() {
        return nightId;
    }

    public void setNightId(Long nightId) {
        this.nightId = nightId;
    }

    public Long getCityInfoId() {
        return cityInfoId;
    }

    public void setCityInfoId(Long cityInfoId) {
        this.cityInfoId = cityInfoId;
    }

    public Long getNowWeatherId() {
        return nowWeatherId;
    }

    public void setNowWeatherId(Long nowWeatherId) {
        this.nowWeatherId = nowWeatherId;
    }

    public Object getDescription() {
        return description;
    }

    public void setDescription(Object description) {
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public Long getTenantId() {
        return tenantId;
    }

    public void setTenantId(Long tenantId) {
        this.tenantId = tenantId;
    }

}

