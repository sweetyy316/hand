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
 * 当前天气信息表(NowWeather)实体类
 *
 * @author
 * @since 2025-08-07 19:05:51
 */

@Getter
@Setter
@ApiModel("当前天气信息表")
@VersionAudit
@ModifyAudit
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Table(name = "now_weather")
public class NowWeather extends AuditDomain {
    private static final long serialVersionUID = 719293974341581293L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_WD = "wd";
    public static final String FIELD_QY = "qy";
    public static final String FIELD_RAIN_24H = "rain24h";
    public static final String FIELD_SD = "sd";
    public static final String FIELD_NJD = "njd";
    public static final String FIELD_RAIN = "rain";
    public static final String FIELD_WDE = "wde";
    public static final String FIELD_WSE = "wse";
    public static final String FIELD_TEMPF = "tempf";
    public static final String FIELD_AQI = "aqi";
    public static final String FIELD_DATE = "date";
    public static final String FIELD_CITYNAME = "cityname";
    public static final String FIELD_AQI_PM25 = "aqiPm25";
    public static final String FIELD_WEATHERCODE = "weathercode";
    public static final String FIELD_WS = "ws";
    public static final String FIELD_TEMP = "temp";
    public static final String FIELD_CITY = "city";
    public static final String FIELD_WEATHERE = "weathere";
    public static final String FIELD_WEATHER = "weather";
    public static final String FIELD_LIMITNUMBER = "limitnumber";
    public static final String FIELD_NAMEEN = "nameen";
    public static final String FIELD_TIME = "time";
    public static final String FIELD_INFO = "info";
    public static final String FIELD_TENANT_ID = "tenantId";

    @Id
    @GeneratedValue
    private Long id;

    private String wd;

    private String qy;

    private String rain24h;

    private String sd;

    private String njd;

    private String rain;

    private String wde;

    private String wse;

    private String tempf;

    private String aqi;

    private String date;

    private String cityname;

    private String aqiPm25;

    private String weathercode;

    private String ws;

    private String temp;

    private String city;

    private String weathere;

    private String weather;

    private String limitnumber;

    private String nameen;

    private String time;

    private String info;

    @ApiModelProperty(value = "租户ID", required = true)
    @NotNull
    private Long tenantId;


}

