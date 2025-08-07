package com.hand.demo.domain.entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.choerodon.mybatis.annotation.ModifyAudit;
import io.choerodon.mybatis.annotation.MultiLanguage;
import io.choerodon.mybatis.annotation.MultiLanguageField;
import io.choerodon.mybatis.annotation.VersionAudit;
import io.choerodon.mybatis.domain.AuditDomain;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 图片表(Image49791)实体类
 *
 * @author
 * @since 2025-07-24 15:34:24
 */

@Getter
@Setter
@ApiModel("图片表")
@VersionAudit
@ModifyAudit
@MultiLanguage
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@Table(name = "image_49791")
public class Image49791 extends AuditDomain {
    private static final long serialVersionUID = -15063051639477277L;

    public static final String FIELD_ID = "id";
    public static final String FIELD_INFO = "info";
    public static final String FIELD_TENANT_ID = "tenantId";
    public static final String FIELD_USER_ID = "userId";
    public static final String FIELD_IMAGE_NAME = "imageName";
    public static final String FIELD_IMAGE_TYPE = "imageType";
    public static final String FIELD_IMAGE_URL = "imageUrl";
    public static final String FIELD_VIEW = "view";
    public static final String FIELD_DOWNLOADCOUNT = "downloadcount";

    public static final String FIELD_FILEPATH = "filepath";

    public static final String FIELD_INSTANCEAPPROVESTATUS = "instanceapprovestatus";
    public static final String FIELD_INSTANCEID = "instanceid";
    @Id
    @GeneratedValue
    private Long id;

    @MultiLanguageField
    @ApiModelProperty(value = "备注")
    private String info;

    @ApiModelProperty(value = "租户ID", required = true)
    @NotNull
    private Long tenantId;

    @ApiModelProperty(value = "关联用户表主键", required = true)
    @NotNull
    private Long userId;

    @ApiModelProperty(value = "图片名称", required = true)
    @NotBlank
    private String imageName;

    @ApiModelProperty(value = "图片类型", required = true)
    @NotBlank
    private String imageType;

    @ApiModelProperty(value = "图片地址")
    private String imageUrl;

    @ApiModelProperty(value = "图片查看次数")
    private Integer view;

    @ApiModelProperty(value = "图片下载次数")
    private Integer downloadcount;
    @ApiModelProperty(value = "上传地址")
    private String filepath;


    @ApiModelProperty(value = "流程启动：RUN 审批中 审批通过：APPROVED 审批通过 审批拒绝：REJECTED 审批拒绝 已撤回：WITHDRAW 终止：INTERRUPT")
    private String instanceapprovestatus;
    @ApiModelProperty(value = "")
    private Long instanceid;

//    public String getFilepath() {
//        return filepath;
//    }
//
//    public void setFilepath(String filepath) {
//        this.filepath = filepath;
//    }
//
//    public String getInstanceapprovestatus() {
//        return instanceapprovestatus;
//    }
//
//    public void setInstanceapprovestatus(String instanceapprovestatus) {
//        this.instanceapprovestatus = instanceapprovestatus;
//    }
//
//    public Long getInstanceid() {
//        return instanceid;
//    }
//
//    public void setInstanceid(Long instanceid) {
//        this.instanceid = instanceid;
//    }
}

