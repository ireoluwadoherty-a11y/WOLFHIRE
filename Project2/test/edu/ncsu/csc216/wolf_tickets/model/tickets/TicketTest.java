package edu.ncsu.csc216.wolf_tickets.model.tickets;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_tickets.model.io.GroupReader;

/**
 * This class tests the Ticket class
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class TicketTest {
	/** TICKET_NAME string constant */
	private static final String TICKET_NAME = "ticket_name";
	/** TICKET_DESCRIPTION string constant */
	private static final String TICKET_DESCRIPTION = "description";
	/** Active_Status_True */
	private static final boolean STATUS = true;
	/** Active_Status_False */
	private static final boolean STATUS1 = false;
	
	/**
	 * This method tests the Ticket method
	 */
	@Test
	public void testTicket() {
		Ticket ticket = new Ticket(TICKET_NAME, TICKET_DESCRIPTION, STATUS);
		assertAll("Ticket",
				() -> assertEquals(TICKET_NAME, ticket.getTicketName(), "incorrect ticket name."),
				() -> assertEquals(TICKET_DESCRIPTION, ticket.getTicketDescription(), "incorrect ticket description"),
				() -> assertEquals(STATUS, ticket.isActive(), "incorrect active status"));
	}
	
	/**
	 * This method tests the setTicketName method
	 */
	@Test
	public void testSetTicketNameInvalid() {
		Exception e1 = assertThrows(IllegalArgumentException.class,
				() -> new Ticket(null, TICKET_DESCRIPTION, STATUS));
		assertEquals("Incomplete ticket information.", e1.getMessage(), "Incorrect exception thrown with invalid ticket name- " + null);
		
		Exception e2 = assertThrows(IllegalArgumentException.class,
				() -> new Ticket("", TICKET_DESCRIPTION, STATUS));
		assertEquals("Incomplete ticket information.", e2.getMessage(), "Incorrect exception thrown with invalid ticket name- " + "");
	
	
	}


	/**
	 * This method tests the setTicketDescription method
	 */
	@Test
	public void testSetTicketDescriptionInvalid() {
		Exception e1 = assertThrows(IllegalArgumentException.class,
				() -> new Ticket(TICKET_NAME, null, STATUS));
		assertEquals("Incomplete ticket information.", e1.getMessage(), "Incorrect exception thrown with invalid ticket description- " + null);

	}

	/**
	 * This method tests the isActive method
	 */
	@Test
	public void testIsActive() {
		Ticket ticket = new Ticket(TICKET_NAME, TICKET_DESCRIPTION, STATUS);
		assertTrue(ticket.isActive());
	}


	/**
	 * This method tests the addCategory method
	 */
	@Test
	public void testAddCategory() {
		Ticket ticket = new Ticket(TICKET_NAME, TICKET_DESCRIPTION, STATUS);
		assertThrows(IllegalArgumentException.class, () -> ticket.addCategory(null));
		Category category = new Category("name", 0);
		ticket.addCategory(category);
		assertEquals(ticket.getCategoryName(), "name");
		assertEquals(ticket.categories.size(), 1);
		
		//should not be able to add duplicate category
		ticket.addCategory(category);
		assertEquals(ticket.categories.size(), 1);
		
	}

//	/**
//	 * This method tests the completeTicket method
//	 */
//	@Test
//	void testCompleteTicket() {
//		fail("Not yet implemented");
//	}

	/**
	 * This method tests the toString method
	 */
	@Test
	public void testToString() {
		Ticket ticket = new Ticket(TICKET_NAME, TICKET_DESCRIPTION, STATUS);
		String activeLine = "* " + TICKET_NAME + "," + "active" + "\n";
		String description = TICKET_DESCRIPTION + "\n";
		String str = activeLine + description + "\n";
		assertEquals(str, ticket.toString());
	}
	
	/**
	 * This method tests the toString method
	 */
	@Test
	public void testToString1() {
		Ticket ticket = new Ticket(TICKET_NAME, TICKET_DESCRIPTION, STATUS1);
		String activeLine = "* " + TICKET_NAME + "\n";
		String description = TICKET_DESCRIPTION + "\n";
		String str = activeLine + description + "\n";
		assertEquals(str, ticket.toString());
	}

}
