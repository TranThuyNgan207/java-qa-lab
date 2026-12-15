package com.qa.lab;

import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelSampleGenerator {
    public static void main(String[] args) throws Exception {
        Path folder = Paths.get("test-data");
        Files.createDirectories(folder);
        Path filePath = folder.resolve("cases.xlsx");

        try (Workbook wb = new XSSFWorkbook()) {
            Sheet sheet = wb.createSheet("TestCases");

            // Dòng 0: Tiêu đề cột
            Row h = sheet.createRow(0);
            h.createCell(0).setCellValue("caseId");
            h.createCell(1).setCellValue("input");
            h.createCell(2).setCellValue("expected");
            h.createCell(3).setCellValue("note");

            // Dòng 1: Hợp lệ - số dạng text giữ số 0 ở đầu
            createValidRow(sheet, 1, "TC01", "00123", "VALID_ID", "Số dạng text");

            // Dòng 2: Hợp lệ - số nguyên thường
            Row r2 = sheet.createRow(2);
            r2.createCell(0).setCellValue("TC02");
            r2.createCell(1).setCellValue(500);
            r2.createCell(2).setCellValue("AMOUNT_OK");
            r2.createCell(3).setCellValue("Số nguyên numeric");

            // Dòng 3: Hợp lệ - ngày tháng Date
            Row r3 = sheet.createRow(3);
            r3.createCell(0).setCellValue("TC03");
            Cell dateCell = r3.createCell(1);
            dateCell.setCellValue(LocalDate.of(2026, 12, 11));
            CellStyle style = wb.createCellStyle();
            CreationHelper helper = wb.getCreationHelper();
            style.setDataFormat(helper.createDataFormat().getFormat("dd/MM/yyyy"));
            dateCell.setCellStyle(style);
            r3.createCell(2).setCellValue("DATE_OK");

            // Dòng 4: LỖI 1 - Thiếu cột expected (cột 2 để trống)
            Row r4 = sheet.createRow(4);
            r4.createCell(0).setCellValue("TC04");
            r4.createCell(1).setCellValue("missing_expected");

            // Dòng 5: Hợp lệ - Công thức Formula
            Row r5 = sheet.createRow(5);
            r5.createCell(0).setCellValue("TC05");
            r5.createCell(1).setCellValue("admin");
            r5.createCell(2).setCellFormula("UPPER(\"pass\")");

            // Dòng 6: Hợp lệ
            createValidRow(sheet, 6, "TC06", "user@test.com", "EMAIL_OK", "Email hợp lệ");

            // Dòng 7: LỖI 2 - Bỏ trống hoàn toàn (không tạo row 7 -> null)

            // Dòng 8: Hợp lệ
            createValidRow(sheet, 8, "TC08", "901234567", "PHONE_OK", "Số điện thoại");

            // Dòng 9: Hợp lệ - thiếu cột note tùy chọn nhưng vẫn đủ 3 cột bắt buộc
            createValidRow(sheet, 9, "TC09", "guest", "LIMITED_ACCESS", "");

            // Dòng 10: LỖI 3 - Thiếu caseId (cột 0 rỗng)
            Row r10 = sheet.createRow(10);
            r10.createCell(0).setCellValue("");
            r10.createCell(1).setCellValue("no_id_input");
            r10.createCell(2).setCellValue("SHOULD_SKIP");

            // Dòng 11: Hợp lệ
            createValidRow(sheet, 11, "TC11", "logout", "REDIRECT_LOGIN", "Đăng xuất");

            try (OutputStream os = Files.newOutputStream(filePath)) {
                wb.write(os);
            }
        }
        System.out.println("Đã tạo xong file: " + filePath.toAbsolutePath());
    }

    private static void createValidRow(Sheet sheet, int idx, String id, String in, String exp, String note) {
        Row r = sheet.createRow(idx);
        r.createCell(0).setCellValue(id);
        r.createCell(1).setCellValue(in);
        r.createCell(2).setCellValue(exp);
        if (!note.isEmpty()) {
            r.createCell(3).setCellValue(note);
        }
    }
}