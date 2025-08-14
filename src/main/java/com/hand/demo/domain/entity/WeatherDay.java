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
 * 白天天气信息表(WeatherDay)实体类
 *
 * @author
 * @since 2025-08-07 17:51:55
 */

@ApiModel("白天天气信息表")
@VersionAudit
@ModifyAudit
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Table(name = "weather_day")
public class WeatherDay extends AuditDomain {
    private static final long serialVersionUID = -47423566001914562L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_TIME = "time";
    public static final String FIELD_SUN_UP_TIME = "sunUpTime";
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

    private String sunUpTime;

    private String wind;

    private String weatherPic;

    private String temperature;

    private String windPow;

    private String weather;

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

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getSunUpTime() {
        return sunUpTime;
    }

    public void setSunUpTime(String sunUpTime) {
        this.sunUpTime = sunUpTime;
    }

    public String getWind() {
        return wind;
    }

    public void setWind(String wind) {
        this.wind = wind;
    }

    public String getWeatherPic() {
        return weatherPic;
    }

    public void setWeatherPic(String weatherPic) {
        this.weatherPic = weatherPic;
    }

    public String getTemperature() {
        return temperature;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    public String getWindPow() {
        return windPow;
    }

    public void setWindPow(String windPow) {
        this.windPow = windPow;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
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

