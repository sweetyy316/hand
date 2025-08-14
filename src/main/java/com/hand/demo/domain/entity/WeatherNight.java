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
 * 夜间天气信息表(WeatherNight)实体类
 *
 * @author
 * @since 2025-08-07 17:52:10
 */

@Getter
@Setter
@ApiModel("夜间天气信息表")
@VersionAudit
@ModifyAudit
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Table(name = "weather_night")
public class WeatherNight extends AuditDomain {
    private static final long serialVersionUID = 816511698562189663L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_TIME = "time";
    public static final String FIELD_SUN_DOWN = "sunDown";
    public static final String FIELD_WIND = "wind";
    public static final String FIELD_WEATHER_PIC = "weatherPic";
    public static final String FIELD_TEMPERATURE = "temperature";
    public static final String FIELD_WIND_POW = "windPow";
    public static final String FIELD_WEATHER = "weather";
    public static final String FIELD_INFO = "info";
    public static final String FIELD_TENANT_ID = "tenantId";

    @Id
    @GeneratedValue
    private Long id;

    private String time;

    private String sunDown;

    private String wind;

    private String weatherPic;

    private String temperature;

    private String windPow;

    private String weather;

    private String info;

    @ApiModelProperty(value = "租户ID", required = true)
    @NotNull
    private Long tenantId;


}

