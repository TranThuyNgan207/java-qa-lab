package com.qa.lab;

import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.junit.jupiter.api.Test;

public class Day25XlsxReaderTest {

    private final Path xlsxPath = Paths.get("test-data", "cases.xlsx");

    @Test
    public void shouldReadValidRowsAndSkipInvalidRows_FromCasesXlsx() throws IOException {
        XlsxCaseReader reader = new XlsxCaseReader();
        List<TestCaseRow> result = reader.readCases(xlsxPath, "TestCases");

        // 11 dòng dữ liệu, trừ 3 dòng lỗi (dòng 4, 7, 10) -> còn 8 dòng hợp lệ
        assertEquals(8, result.size());

        // Kiểm tra số dạng text giữ nguyên số 0 đầu ("00123")
        assertEquals("00123", result.get(0).getInput());

        // Kiểm tra ngày tháng (index 2 là TC03)
        assertEquals("11/12/2026", result.get(2).getInput());

        // Kiểm tra công thức (index 3 là TC05 -> UPPER("pass") = "PASS")
        assertEquals("PASS", result.get(3).getExpected());
    }

    @Test
    public void shouldThrowException_WhenSheetDoesNotExist() {
        XlsxCaseReader reader = new XlsxCaseReader();

        assertThrows(IllegalArgumentException.class, () -> {
            reader.readCases(xlsxPath, "SheetKhongTonTai");
        });
    }
}