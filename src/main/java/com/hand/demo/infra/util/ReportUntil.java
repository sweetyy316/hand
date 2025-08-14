package com.hand.demo.infra.util;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.hzero.boot.report.ReportClient;
import org.hzero.boot.report.constant.ExportType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

@Component
public class ReportUntil {

    @Autowired
    private ReportClient reportClient;

    public void downloadReport(Long tenantId, String reportUuid, ExportType exportType) throws IOException {

        InputStream inputStream = reportClient.downloadReport(tenantId, reportUuid, exportType);

//        // 指定要移除的列（索引从0开始，例如移除第2列和第5列）
//        List<Integer> columnsToRemove = new ArrayList<>();
//        columnsToRemove.add(1);  // 第2列（0-based索引）
//        columnsToRemove.add(4);  // 第5列（0-based索引）

        try {
            // 将 InputStream 保存为文件
            Path outputPath = Files.createTempFile("report_", "." + ExportType.EXCEL_2007.getValue().toString().toLowerCase());
            Files.copy(inputStream, outputPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("文件已保存至: " + outputPath.toAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // 关闭输入流
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return ;
        // 处理并保存文件
//        processAndSaveExcel(inputStream, columnsToRemove, "D:\\report.xlsx");
//        System.out.println("处理后的文件已保存至：" + processedFile.getAbsolutePath());
    }


    // 处理输入流并移除特定列后保存为文件
    public static File processAndSaveExcel(InputStream inputStream, List<Integer> columnsToRemove, String outputFilePath) throws IOException {
        Workbook workbook = null;
        FileOutputStream fileOut = null;
        try {
            // 1. 从输入流读取Excel
            workbook = WorkbookFactory.create(inputStream);

            // 2. 处理每个工作表，移除指定列
            for (int sheetIndex = 0; sheetIndex < workbook.getNumberOfSheets(); sheetIndex++) {
                Sheet sheet = workbook.getSheetAt(sheetIndex);
                removeColumnsFromSheet(sheet, columnsToRemove);
            }

            // 3. 将处理后的Excel写入文件
            File outputFile = new File(outputFilePath);
            fileOut = new FileOutputStream(outputFile);
            workbook.write(fileOut);
            return outputFile;

        } finally {
            // 关闭资源
            if (workbook != null) {
                workbook.close();
            }
            if (fileOut != null) {
                fileOut.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    // 从工作表中移除指定列（列索引从0开始）
    private static void removeColumnsFromSheet(Sheet sheet, List<Integer> columnsToRemove) {
        if (columnsToRemove == null || columnsToRemove.isEmpty()) {
            return;
        }

        // 对列索引进行排序（从大到小），避免删除列后索引偏移
        columnsToRemove.sort((a, b) -> Integer.compare(b, a));

        // 遍历所有行
        for (Row row : sheet) {
            // 移除指定列
            for (int colIndex : columnsToRemove) {
                // 检查列是否存在
                if (colIndex < row.getLastCellNum()) {
                    row.removeCell(row.getCell(colIndex));
                }
            }
        }
    }


}
