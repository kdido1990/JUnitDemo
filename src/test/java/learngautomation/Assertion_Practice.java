package learngautomation;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Assertion_Practice {

	@Test
	void testAddition() {
assertEquals(5, 2+3);	}

@Test
public void testisEven() {
	assertFalse(5%2==0);
	assertTrue(4%2==0); }
@Test
public void testNullCheck() {
	String string=null;
	assertNull(string);
}
@Test 
public void testNotNull() {
	String st="Junit-Practice";
	assertNotNull(st);
}

}