package edu.ncsu.csc216.wolf_tickets.model.tickets;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * This class tests the ActiveTicketList class
 * @author Merilyn Thomas 
 * @author Lyn Grimes
 *
 */
public class ActiveTicketListTest {

	/**
	 * This method tests the setCategoryName method
	 */
	@Test
	public void testSetCategoryName() {
		ActiveTicketList list = new ActiveTicketList();
		assertThrows(IllegalArgumentException.class, () -> list.setCategoryName(null));
	
		Exception e1 = assertThrows(IllegalArgumentException.class,
				() -> list.setCategoryName(null));
		assertEquals("Invalid name.", e1.getMessage());
		
		Exception e2 = assertThrows(IllegalArgumentException.class,
				() -> list.setCategoryName(""));
		assertEquals("Invalid name.", e2.getMessage());
		
		Exception e3 = assertThrows(IllegalArgumentException.class,
				() -> list.setCategoryName("NAME"));
		assertEquals("The Active Tickets list may not be edited.", e3.getMessage());
	
	}

	/**
	 * This method tests the addTicket method
	 */
	@Test
	public void testAddTicket() {
		ActiveTicketList list = new ActiveTicketList();
		Ticket ticket = new Ticket("name", "description", false);
		
		Exception e1 = assertThrows(IllegalArgumentException.class, () -> list.addTicket(ticket));
		assertEquals("Cannot add ticket to Active Tickets.", e1.getMessage());
		
		Exception e2 = assertThrows(NullPointerException.class,
				() -> list.addTicket(null));
		assertEquals("Cannot add null element.", e2.getMessage(), "Incorrect exception thrown with invalid ticket " + null);
	
	}
	
	/**
	 * This method tests the getTicketsAsArray method
	 */
	@Test
	public void testGetTicketsAsArray() {
		ActiveTicketList list = new ActiveTicketList();
		Ticket ticket = new Ticket("name", "description", true);
		
		Ticket ticket2 = new Ticket("name1", "description1", true);
		
		Ticket ticket3 = new Ticket("name2", "description2", true);
		
		Category category = new Category("name", 2);
		
		category.addTicket(ticket);
		category.addTicket(ticket2);
		category.addTicket(ticket3);

		list.addTicket(category.getTicket(0));
		list.addTicket(category.getTicket(1));
		list.addTicket(category.getTicket(2));
		
		String[][] arr = list.getTicketsAsArray();
		assertEquals(3, arr.length);
	}
	
	/**
	 * This method tests the Clear Tickets method
	 */
	@Test
	public void testClearTickets() {
		ActiveTicketList list = new ActiveTicketList();
		Ticket ticket = new Ticket("name", "description", true);
		
		Ticket ticket2 = new Ticket("name1", "description1", true);
		
		Ticket ticket3 = new Ticket("name2", "description2", true);
		
		list.addTicket(ticket3);
		list.addTicket(ticket2);
		list.addTicket(ticket);
		
		list.clearTickets();
		assertEquals(0, list.getTickets().size());
	}

}
