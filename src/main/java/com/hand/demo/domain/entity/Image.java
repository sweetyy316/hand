package com.hand.demo.domain.entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 图片实体类
 *
 * @author ZIYUN.ZHANG@HAND-CHINA.COM
 * @since 2025-07-11
 */
@Data
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class Image implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_INFO = "info";
    public static final String FIELD_TENANT_ID = "tenantId";
    public static final String FIELD_OBJECT_VERSION_NUMBER = "objectVersionNumber";
    public static final String FIELD_CREATED_BY = "createdBy";
    public static final String FIELD_CREATION_DATE = "creationDate";
    public static final String FIELD_LAST_UPDATED_BY = "lastUpdatedBy";
    public static final String FIELD_LAST_UPDATE_DATE = "lastUpdateDate";
    public static final String FIELD_USER_ID = "userId";
    public static final String FIELD_IMAGE_NAME = "imageName";
    public static final String FIELD_IMAGE_TYPE = "imageType";

    private Long id;

    private String info;

    private Long tenantId;

    private Long objectVersionNumber;

    private Long createdBy;

    private LocalDateTime creationDate;

    private Long lastUpdatedBy;

    private LocalDateTime lastUpdateDate;

    private Long userId;

    private String imageName;

    private String imageType;

}
