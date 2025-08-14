package com.hand.demo.app.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hand.demo.app.service.ExampleService;
import com.hand.demo.domain.entity.*;
import com.hand.demo.domain.repository.CityInfoRepository;
import com.hand.demo.domain.repository.NowWeatherRepository;
import com.hand.demo.domain.repository.WeatherDayRepository;
import com.hand.demo.domain.repository.WeatherNightRepository;
import com.hand.demo.infra.constant.Interface;
import org.hzero.boot.interfaces.sdk.dto.RequestPayloadDTO;
import org.hzero.boot.interfaces.sdk.dto.ResponsePayloadDTO;
import org.hzero.boot.interfaces.sdk.invoke.InterfaceInvokeSdk;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * ExampleServiceImpl
 */
@Service
public class ExampleServiceImpl implements ExampleService {

    @Autowired
    InterfaceInvokeSdk interfaceInvokeSdk;

    @Autowired
    private WeatherDayRepository weatherDayRepository;

    @Autowired
    private WeatherNightRepository weatherNightRepository;

    @Autowired
    private CityInfoRepository cityInfoRepository;

    @Autowired
    private NowWeatherRepository nowWeatherRepository;

    private  void setInterfaceInvokeSdk(InterfaceInvokeSdk interfaceInvokeSdk){
        this.interfaceInvokeSdk = interfaceInvokeSdk;
    }

    public ResponsePayloadDTO InvokeSdk(String namespace, String serverCode, String interfaceCode, RequestPayloadDTO payload){
        try{
           return  interfaceInvokeSdk.invoke(namespace,
                    serverCode,
                    interfaceCode,
                    payload);
        }catch (Exception e){
            ResponsePayloadDTO errorResponse = new ResponsePayloadDTO();
            errorResponse.setMessage(e.getMessage());
            errorResponse.setPayload(null);
            return errorResponse;
        }
    }

    @Override
    public ResponsePayloadDTO interfaceTest() {
        String namespace = Interface.NAMESPACE;
        String interfaceCode = Interface.INTERFACE_CODE;
        String serverCode = Interface.SERVER_CODE;

        RequestPayloadDTO payload = new RequestPayloadDTO();

        HashMap<String,String> paramMap = new HashMap<>();
        paramMap.put("X-Bce-Signature","AppCode/4b948784791843ab96ea8c2803f8d360");
        paramMap.put("Authorization","123");
        payload.setMediaType("application/json;charset=UTF-8");
        payload.setHeaderParamMap(paramMap);

        HashMap<String,String> paramMap2 = new HashMap<>();
        paramMap2.put("areaCn","西安");
        payload.setRequestParamMap(paramMap2);

        payload.setRequestMethod("GET");



        ResponsePayloadDTO response =  InvokeSdk(namespace,
                serverCode,
                interfaceCode,
                payload);

        saveWeatherData(response);

//          CityInfo cityInfo = JSONObject.parseObject(String.valueOf(response.getPayload()), CityInfo.class);
//          cityInfoRepository.insertSelective(cityInfo);
        return response;
    }

    /**
     * 解析ResponsePayloadDTO并保存天气数据到数据库
     * @param response 响应数据
     */
    private void saveWeatherData(ResponsePayloadDTO response) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> responseMap = mapper.readValue(mapper.writeValueAsString(response), Map.class);

            // 解析body中的数据
            Map<String, Object> body = (Map<String, Object>) responseMap.get("body");
            if (body != null) {
                Map<String, Object> data = (Map<String, Object>) body.get("data");
                if (data != null) {
                    // 保存白天天气信息
                    WeatherDay weatherDay = saveWeatherDay((Map<String, Object>) data.get("day"));

                    // 保存夜间天气信息
                    WeatherNight weatherNight = saveWeatherNight((Map<String, Object>) data.get("night"));

                    // 保存城市信息
                    CityInfo cityInfo = saveCityInfo((Map<String, Object>) data.get("cityInfo"));

                    // 保存当前天气信息
                    NowWeather nowWeather = saveNowWeather((Map<String, Object>) data.get("now"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 保存白天天气信息
     * @param dayMap 白天天气信息Map
     * @return WeatherDay实体
     */
    private WeatherDay saveWeatherDay(Map<String, Object> dayMap) {
        if (dayMap == null) return null;

        WeatherDay weatherDay = new WeatherDay();

        weatherDay.setTime((String) dayMap.get("ttime"));
        weatherDay.setSunUpTime((String) dayMap.get("ssunUpTime"));
        weatherDay.setWind((String) dayMap.get("wwind"));
        weatherDay.setWeatherPic((String) dayMap.get("weather_pic"));
        weatherDay.setTemperature((String) dayMap.get("temperature"));
        weatherDay.setWindPow((String) dayMap.get("wind_pow"));
        weatherDay.setWeather((String) dayMap.get("weather"));
        weatherDayRepository.insertSelective(weatherDay);

        return weatherDay;
    }

    /**
     * 保存夜间天气信息
     * @param nightMap 夜间天气信息Map
     * @return WeatherNight实体
     */
    private WeatherNight saveWeatherNight(Map<String, Object> nightMap) {
        if (nightMap == null) return null;

        WeatherNight weatherNight = new WeatherNight();
        weatherNight.setTime((String) nightMap.get("time"));
        weatherNight.setSunDown((String) nightMap.get("sunDown"));
        weatherNight.setWind((String) nightMap.get("wind"));
        weatherNight.setWeatherPic((String) nightMap.get("weather_pic"));
        weatherNight.setTemperature((String) nightMap.get("temperature"));
        weatherNight.setWindPow((String) nightMap.get("wind_pow"));
        weatherNight.setWeather((String) nightMap.get("weather"));
        weatherNightRepository.insertSelective(weatherNight);

        return weatherNight;
    }

    /**
     * 保存城市信息
     * @param cityInfoMap 城市信息Map
     * @return CityInfo实体
     */
    private CityInfo saveCityInfo(Map<String, Object> cityInfoMap) {
        if (cityInfoMap == null) return null;

        CityInfo cityInfo = new CityInfo();
        cityInfo.setAreaCn((String) cityInfoMap.get("areaCn"));
        cityInfo.setNationCn((String) cityInfoMap.get("nationCn"));
        cityInfo.setAreaId((String) cityInfoMap.get("areaId"));
        cityInfo.setAreaCode((String) cityInfoMap.get("areaCode"));
        cityInfo.setNationEn((String) cityInfoMap.get("nationEn"));
        cityInfo.setCityEn((String) cityInfoMap.get("cityEn"));
        cityInfo.setProvCn((String) cityInfoMap.get("provCn"));
        cityInfo.setProvEn((String) cityInfoMap.get("provEn"));
        cityInfo.setAreaEn((String) cityInfoMap.get("areaEn"));
        cityInfo.setCityCn((String) cityInfoMap.get("cityCn"));
        cityInfoRepository.insertSelective(cityInfo);

        return cityInfo;
    }

    /**
     * 保存当前天气信息
     * @param nowMap 当前天气信息Map
     * @return NowWeather实体
     */
    private NowWeather saveNowWeather(Map<String, Object> nowMap) {
        if (nowMap == null) return null;

        NowWeather nowWeather = new NowWeather();
        nowWeather.setWd((String) nowMap.get("WD"));
        nowWeather.setQy((String) nowMap.get("qy"));
        nowWeather.setRain24h((String) nowMap.get("rain24h"));
        nowWeather.setSd((String) nowMap.get("sd"));
        nowWeather.setNjd((String) nowMap.get("njd"));
        nowWeather.setRain((String) nowMap.get("rain"));
        nowWeather.setWde((String) nowMap.get("wde"));
        nowWeather.setWse((String) nowMap.get("wse"));
        nowWeather.setTempf((String) nowMap.get("tempf"));
        nowWeather.setAqi((String) nowMap.get("aqi"));
        nowWeather.setDate((String) nowMap.get("date"));
        nowWeather.setCityname((String) nowMap.get("cityname"));
        nowWeather.setAqiPm25((String) nowMap.get("aqi_pm25"));
        nowWeather.setWeathercode((String) nowMap.get("weathercode"));
        nowWeather.setWs((String) nowMap.get("WS"));
        nowWeather.setTemp((String) nowMap.get("temp"));
        nowWeather.setCity((String) nowMap.get("city"));
        nowWeather.setWeathere((String) nowMap.get("weathere"));
        nowWeather.setWeather((String) nowMap.get("weather"));
        nowWeather.setLimitnumber((String) nowMap.get("limitnumber"));
        nowWeather.setNameen((String) nowMap.get("nameen"));
        nowWeather.setTime((String) nowMap.get("time"));
        nowWeatherRepository.insertSelective(nowWeather);

        return nowWeather;
    }
}