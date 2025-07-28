package com.hand.demo.infra.util;


import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

public class FileUploadUtil {
    // 文件存储的基础路径，可以根据实际情况修改
    private static final String UPLOAD_DIR = "C:\\work\\日志\\7月15\\hand-train-tyy\\images";

    /**
     * 上传文件并返回文件访问URL
     * @param file 上传的文件
     * @param userId 用户ID
     * @return 文件访问URL
     * @throws IOException
     */
    public static String[] uploadFile(MultipartFile file, Long userId) throws IOException {
        // 创建用户特定的文件夹，修正路径分隔符
        String userDir = UPLOAD_DIR + "\\" + userId + "\\";
        File directory = new File(userDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // 生成唯一文件名
        String originalFilename = file.getOriginalFilename();
        String fileExtension = getFileExtension(originalFilename);
        String uniqueFilename = UUID.randomUUID().toString() + fileExtension;

        // 保存文件
        Path filePath = Paths.get(userDir + uniqueFilename);
        Files.write(filePath, file.getBytes());

        // 返回文件访问URL和实际文件路径
        String url = "http://172.22.4.112:8080/hand-train-tyy/v1/30/image49791s/" + userId + "/" + uniqueFilename;
        String filepath = userDir + uniqueFilename;
        return new String[]{url, filepath};
    }

    /**
     * 获取文件扩展名
     * @param filename 文件名
     * @return 文件扩展名
     */
    public static String getFileExtension(String filename) {
        if (filename == null || filename.lastIndexOf(".") == -1) {
            return "";
        }
        return filename.substring(filename.lastIndexOf("."));
    }
}