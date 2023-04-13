package edu.ncsu.csc216.wolf_tickets.model.group;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_tickets.model.tickets.ActiveTicketList;
import edu.ncsu.csc216.wolf_tickets.model.tickets.Category;
import edu.ncsu.csc216.wolf_tickets.model.tickets.Ticket;

/**
 * This class tests the Group class
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class GroupTest {

	/**
	 * This method test the SaveGroup method
	 */
	@Test
	public void testSaveGroup() {
		Group group = new Group("Group");
		Category category = new Category("categoryName", 0);
		group.addCategory(category);
		group.addTicket(new Ticket("ticketname", "description", true));

		try {
			group.saveGroup(new File("test-files/save_group"));
			assertFalse(group.isChanged());
		} catch (IllegalArgumentException e) {
			//
		}
	}

	/**
	 * This method tests the SetGroupName method
	 */
	@Test
	public void testSetGroupName() {
		Exception e1 = assertThrows(IllegalArgumentException.class, () -> new Group(null));
		assertEquals("Invalid name.", e1.getMessage(), "Incorrect exception thrown with invalid group name- " + null);

		Exception e2 = assertThrows(IllegalArgumentException.class, () -> new Group(""));
		assertEquals("Invalid name.", e2.getMessage(), "Incorrect exception thrown with invalid group name- " + "");

	}

	/**
	 * This method tests the isChanged method
	 */
	@Test
	public void testIsChanged() {
		Group group = new Group("Group");
		assertTrue(group.isChanged());
	}

	/**
	 * This method tests the addCategory method
	 */
	@Test
	public void testAddCategory() {
		

		Group group2 = new Group("Group");
		Category category1 = new Category("name", 2);
		Category category2 = new Category("name", 2);

		group2.addCategory(category1);

		Exception e2 = assertThrows(IllegalArgumentException.class,
				() -> group2.addCategory(category2));
		assertEquals("Invalid name.", e2.getMessage(), "Incorrect exception thrown with invalid category name");

	}

	/**
	 * This method tests the getCategoriesName method
	 */
	@Test
	public void testGetCategoriesNames() {
		Group group = new Group("Group");
		Category category = new Category("name", 2);
		Category category2 = new Category("other", 2);
		Category category3 = new Category("category3", 3);

		group.addCategory(category);
		group.addCategory(category2);
		group.addCategory(category3);

		String[] arr = group.getCategoriesNames();
		assertEquals("category3", arr[1]);
	}

	/**
	 * This method tests the editCategory method
	 */
	@Test
	public void testEditCategory() {
		Group group = new Group("Group");
		
		Exception e1 = assertThrows(IllegalArgumentException.class,
				() -> group.editCategory(ActiveTicketList.ACTIVE_TASKS_NAME));
		assertEquals("The Active Tickets list may not be edited.", e1.getMessage(),
				"Incorrect exception thrown with invalid category name");

		Group group2 = new Group("Group");
		Category category = new Category("name", 2);
		Category category2 = new Category("name", 2);
		Category category3 = new Category("new name", 2);
		Category category4 = new Category("newer name", 2);
		Category category5 = new Category("newest name", 3);
		
		group2.addCategory(category);
		group2.addCategory(category3);
		group2.addCategory(category4);
		group2.addCategory(category5);
		
		group2.editCategory("brand new name");
		assertEquals(group2.getCurrentCategory().getCategoryName(), "brand new name");
		
		group2.getCategoriesNames();

		Exception e2 = assertThrows(IllegalArgumentException.class,
				() -> group2.editCategory(category2.getCategoryName()));
		assertEquals("Invalid name.", e2.getMessage(), "Incorrect exception thrown with invalid category name");
		
		
		
		
	}

	/**
	 * This method tests the removeCategory method
	 */
	@Test
	public void testRemoveCategory() {
		Group group = new Group("Group");
		Category category = new Category("name", 2);
		group.addCategory(category);
		group.removeCategory();
		assertEquals(category.getCategoryName(), "name");
	}

	/**
	 * This method tests the addTicket method
	 */
	@Test
	public void testAddTicket() {
		Group group = new Group("name");
		Category category = new Category("name", 2);
		Ticket ticket = new Ticket("name", "description", true);
		group.addCategory(category);
		category.addTicket(ticket);
		assertEquals(category.getCategoryName(), "name");
	}

	/**
	 * This method tests the editTicket method
	 */
	@Test
	void testEditTicket() {
		Group group = new Group("Group");
		Category category = new Category("name", 2);
		Ticket t = new Ticket("name", "desc", false);
		group.addCategory(category);
		group.setCurrentCategory("name");
		group.addTicket(t);
		group.editTicket(0, "different name", "different desc", true);
		
		assertTrue(group.isChanged());
		
		Ticket t2 = group.getCurrentCategory().getTicket(0);
		
		assertEquals("different name", t2.getTicketName());
		assertEquals("different desc", t2.getTicketDescription());
		assertTrue(t2.isActive());
		
		//the active ticket list could also be checked
		
	}

}
