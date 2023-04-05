package edu.ncsu.csc216.wolf_tickets.model.tickets;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * This class tests the AbstractCategory class
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class AbstractCategoryTest {
	/** CATEGORY_NAME string constant */
	private static final String CATEGORY_NAME = "category";
	/** TICKET_NAME string constant */
	private static final String TICKET_NAME = "ticket_name";
	/** TICKET_DESCRIPTION string constant */
	private static final String TICKET_DESCRIPTION = "description";
	/** Active_Status_True */
	private static final boolean STATUS = true;

	/**
	 * This method tests the AbstractCategory method 
	 */
	@Test
	public void testAbstractCategory() {
		Category category = new Category(CATEGORY_NAME, 2);
		assertAll("Category", () -> assertEquals(CATEGORY_NAME, category.getCategoryName(), "incorrect category name."));
	
		Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Category(CATEGORY_NAME, -1));
		assertEquals("Invalid completed count.", e1.getMessage(),
				"Incorrect exception thrown with invalid completed count- " + -1);
	
	}
	
	/**
	 * This method tests the SetCategoryName method
	 */
	@Test
	public void testSetCategoryName() {
		Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Category("", 2));
		assertEquals("Invalid name.", e1.getMessage(),
				"Incorrect exception thrown with invalid category name " + "");
	
		Exception e2 = assertThrows(IllegalArgumentException.class, () -> new Category(null, 2));
		assertEquals("Invalid name.", e2.getMessage(),
				"Incorrect exception thrown with invalid category name " + null);
	}

	/**
	 * This method tests the getTicket method
	 */
	@Test
	public void testGetTickets() {
		Category category = new Category(CATEGORY_NAME, 2);
		
		assertThrows(IndexOutOfBoundsException.class, () -> category.getTicket(-1));
		assertThrows(IndexOutOfBoundsException.class, () -> category.getTicket(0));
	}

//	/**
//	 * This method test getCompletedCount method
//	 */
//	@Test
//	void testGetCompletedCount() {
//		fail("Not yet implemented");
//	}

	/**
	 * This method tests the addTicket method
	 */
	@Test
	public void testAddTicket() {
		Ticket ticket = new Ticket(TICKET_NAME, TICKET_DESCRIPTION, STATUS);
		Ticket ticket1 = new Ticket("ticketname", "ticketdescription", true);
		
		Category category = new Category(CATEGORY_NAME, 2);
		category.addTicket(ticket);
		assertEquals(1, category.getTickets().size());
		
		category.addTicket(ticket1);
		assertEquals(2, category.getTickets().size());
		assertEquals(TICKET_NAME, category.getTickets().get(0).getTicketName());
		assertSame("description", category.getTickets().get(0).getTicketDescription());
		assertSame(true, category.getTickets().get(0).isActive());

		Exception e1 = assertThrows(NullPointerException.class, () -> category.addTicket(null));
		assertEquals("Cannot add null element.", e1.getMessage(),
				"Incorrect exception thrown with invalid ticket " + null);
		
	}

	/**
	 * This method tests the RemoveTicket method
	 */
	@Test
	public void testRemoveTicket() {
		Ticket ticket = new Ticket(TICKET_NAME, TICKET_DESCRIPTION, STATUS);
		Ticket ticket1 = new Ticket("ticketname", "ticketdescription", true);
		
		Category category = new Category(CATEGORY_NAME, 2);

		category.addTicket(ticket);
		category.addTicket(ticket1);
		
		category.removeTicket(1);
		assertEquals(1, category.getTickets().size());
		assertEquals(ticket, category.getTicket(0));
		

		assertThrows(IndexOutOfBoundsException.class, () -> category.removeTicket(-1));

		assertThrows(IndexOutOfBoundsException.class, () -> category.removeTicket(21));
		
	}


//	/**
//	 * This method tests the completedTicket method
//	 */
//	@Test
//	void testCompleteTicket() {
//		fail("Not yet implemented");
//	}


}
