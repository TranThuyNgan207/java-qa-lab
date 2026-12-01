package com.qa.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

public class AccountTest {
	
	@Test
	void shouldFollowEqualsAndHashCodeContract_WhenEmailsMatch() {
		Account a1 = new Account("Ngan", "dat@gmail.com", 100.0, "1111");
		Account a2 = new Account("Ngan khac", "dat@gmail.com", 500.0, "9999");
		
		assertTrue(a1.equals(a1));
		assertTrue(a2.equals(a1));
		assertTrue(a1.equals(a2));
		assertEquals(a1.hashCode(), a2.hashCode());
	}
	
	@Test
	void shouldNotKeepDuplicateInHashSet_WhenAccountHaveSameEmail() {
		Account a1 = new Account("Ngan", "dat@gmail.com", 100.0, "1111");
		Account a2 = new Account("Ngan", "dat@gmail.com", 100.0, "1111");
		
		Set<Account> accounts = new HashSet<>();
		accounts.add(a1);
		accounts.add(a2);
		
		assertEquals(1, accounts.size());
		assertTrue(accounts.contains(a2));
	}
	
	@Test
	void shouldReturnFalse_WhenComparedWithNullOrDifferentType() {
		Account a1 = new Account ("Dat", "dat@gmail.com", 100.0, "1111");
		
		assertFalse(a1.equals(null));
		assertFalse(a1.equals("dat@gmail.com"));
	}
	
	@Test
	void shouldNotExposePinInToString() {
		Account a1 = new Account("Dat", "dat@gmail.com", 100.0, "1111");
		String text = a1.toString();
		
		assertFalse(text.contains("1111"));
		assertFalse(text.contains("pin"));
	}
	
	
	
}