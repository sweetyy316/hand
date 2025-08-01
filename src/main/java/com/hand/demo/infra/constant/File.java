package com.hand.demo.infra.constant;

public class File {

    private File(){

    }

    // 桶名,在"文件上传配置"中配置的"分组"
    public static final String BUCKET_NAME = "49791";
    // 目录，在"文件上传配置"中配置的"上传目录"
    public static final String DIRECTORY = "upload/photo/";
    // 存储配置编码,在"文件存储配置"中配置的"存储编码"
    public static final String STORAFE_CODE = "MINIO-WSY";
    // 水印配置编码
    public static final String WATERMARK_CODE = "49791";

    //文件存储位置
    public static final String UPLOAD_DIR = "C:\\work\\日志\\7月15\\hand-train-tyy\\images";

}
