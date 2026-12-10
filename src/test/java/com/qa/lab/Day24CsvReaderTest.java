package com.qa.lab;

import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import org.junit.jupiter.api.Test;

public class Day24CsvReaderTest {

	@Test
	public void shouldReadVietnameseNamesCorrectly_WhenCsvIsUtf8() throws IOException{
		Path csvPath = Paths.get("src", "test", "resources", "member_valid.csv");
		
		CsvMemberReader reader = new CsvMemberReader();
		List<Member> result = reader.readMembers(csvPath);
		
		assertEquals(2, result.size());
		assertEquals("Nguyễn Văn An",result.get(0).getName());
	}
	
	@Test
	public void shouldReturnEmptyList_WhenCsvFileIsEmpty() throws IOException {
		
		Path emptyPath = Paths.get("src", "test", "resources", "members_empty.csv");
		CsvMemberReader reader = new CsvMemberReader();
		List<Member> result = reader.readMembers(emptyPath);
		
		assertTrue(result.isEmpty());
}
	
	@Test
	public void shouldSkipInncompleteRow_WhenRowIsMissingColumns() throws IOException {
		Path validPath = Paths.get("src", "test", "resources", "members_missing_col.csv");
		CsvMemberReader reader = new CsvMemberReader();
		List<Member> result = reader.readMembers(validPath);
		
		assertEquals(1, result.size());
	}
}
