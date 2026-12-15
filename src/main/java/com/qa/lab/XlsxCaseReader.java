package com.qa.lab;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XlsxCaseReader {

    public List<TestCaseRow> readCases(Path xlsxPath, String sheetName) throws IOException {
        List<TestCaseRow> validRows = new ArrayList<>();
        int totalReadRows = 0;
        int skippedRows = 0;

        try (InputStream is = Files.newInputStream(xlsxPath);
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Không tìm thấy sheet: " + sheetName);
            }

            DataFormatter formatter = new DataFormatter();
            FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();

            // Bắt đầu từ dòng index 1 để bỏ qua hàng tiêu đề (index 0)
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                totalReadRows++;

                if (row == null) {
                    skippedRows++;
                    continue;
                }

                String caseId   = formatter.formatCellValue(row.getCell(0), evaluator).trim();
                String input    = formatter.formatCellValue(row.getCell(1), evaluator).trim();
                String expected = formatter.formatCellValue(row.getCell(2), evaluator).trim();
                String note     = formatter.formatCellValue(row.getCell(3), evaluator).trim();

                // Loại bỏ dòng thiếu cột bắt buộc (caseId, input, expected)
                if (caseId.isEmpty() || input.isEmpty() || expected.isEmpty()) {
                    skippedRows++;
                    continue;
                }

                validRows.add(new TestCaseRow(caseId, input, expected, note));
            }
        }

        System.out.println("Đã đọc: " + totalReadRows
                + " dòng | Hợp lệ: " + validRows.size()
                + " | Bị loại: " + skippedRows);
        return validRows;
    }
}