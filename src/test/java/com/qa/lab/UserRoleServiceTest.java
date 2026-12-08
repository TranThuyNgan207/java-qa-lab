package com.qa.lab;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

public class UserRoleServiceTest {
	
	UserRoleService service = new UserRoleService();
	
	@Test
	public void shouldReturnEmptyList_WhenAccountIsNewlyCreated() {
		List<String> emptyList = service.getEmptyRoles();
		assertTrue(emptyList.isEmpty());
		assertEquals(0, emptyList.size());
		
	}
	
	@Test
	public void shouldNotContainDuplicates_WhenApiReturnsUserRoles() {
		List<String> getApiRoles = service.getApiUserRoles();
		
		Set<String> uniqueRoles = new HashSet<>(getApiRoles);
		assertEquals(getApiRoles.size(), uniqueRoles.size());
	}
	
	@Test
	public void shouldContainExpectedRoles_WhenApiOrderIsNotGuaranteed() {
		List<String> actualRoles = service.getApiUserRoles();
		assertTrue(actualRoles.contains("EDIT"));
		assertTrue(actualRoles.contains("VIEW"));
	}
	
	@Test
	public void shouldShiftNextStepToFirstIndex_WhenFirstStepIsRemoved() {
		List<String> steps = service.getOrderedWorkflow();
		
		assertEquals(1, steps.indexOf("Step_2_Verify"));
		steps.remove(0);
		assertEquals("Step_2_Verify", steps.get(0));
		
	}
}
