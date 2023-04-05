package edu.ncsu.csc216.wolf_tickets.model.tickets;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * This class tests the Category class
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class CategoryTest {

	/** CATEGORY_NAME string constant */
	private static final String CATEGORY_NAME = "category";
	/** TICKET_NAME string constant */
	private static final String TICKET_NAME = "ticket_name";
	/** TICKET_DESCRIPTION string constant */
	private static final String TICKET_DESCRIPTION = "description";
	/** Active_Status_True */
	private static final boolean STATUS = true;

	/**
	 * This method tests the getTicketsAsArray method
	 */
	@Test
	public void testGetTicketsAsArray() {
		Ticket ticket = new Ticket(TICKET_NAME, TICKET_DESCRIPTION, STATUS);
		Ticket ticket1 = new Ticket("name", "des", false);
		Category category = new Category(CATEGORY_NAME, 2);
		category.addTicket(ticket);
		category.addTicket(ticket1);

		String[][] arr = category.getTicketsAsArray();
		assertEquals(TICKET_NAME, arr[0][0]);
	}


//	/**
//	 * This method test the compareTo method
//	 */
//	@Test
//	void testCompareTo() {
//		fail("Not yet implemented");
//	}

}
