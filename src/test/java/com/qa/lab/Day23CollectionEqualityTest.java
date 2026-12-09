package com.qa.lab;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

public class Day23CollectionEqualityTest {

	@Test
	public void shouldRemoveDuplicateMembers_WhenAddedToHashSet() {
		List<Member> memberList = TestDataUtil.createMembersWithDuplicate();
		
		Set<Member> uniqueMembers = new HashSet<>(memberList);
		assertEquals(2, uniqueMembers.size());
	}
	
	@Test
	public void shouldLookupFieldsSafely_WhenInspectingJsonMap() {
		Map<String, Object> actualJson = TestDataUtil.createSampleMemberJson();
		
		assertTrue(actualJson.containsKey("phone"));
		assertNull(actualJson.get("phone"));
		
		assertFalse(actualJson.containsKey("address"));
		
		Object rawAge = actualJson.get("age");
		assertInstanceOf(Integer.class, rawAge);
		
	}
	
	@Test
	public void shouldMatchExpectedJson_WhenHashMapKeyOrderDiffers() {
		Map<String, Object> actualJson = TestDataUtil.createSampleMemberJson();
		
		Map<String, Object> expectedJson = new HashMap<>();
		expectedJson.put("phone", null);
		expectedJson.put("age", 20);
		expectedJson.put("username", "ngan_qa");
		expectedJson.put("id", 101);
		assertEquals(expectedJson, actualJson);
	}
	
}
 