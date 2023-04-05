package edu.ncsu.csc216.wolf_tickets.model.io;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import edu.ncsu.csc216.wolf_tickets.model.tickets.Category;
import edu.ncsu.csc216.wolf_tickets.model.tickets.Ticket;
import edu.ncsu.csc216.wolf_tickets.model.util.SortedList;

/**
 * This class tests the GroupWriter class
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class GroupWriterTest {

	/**
	 * This method tests the WriteGroupFile method
	 */
	@Test
	public void testWriteGroupFile() {
		Category category1 = new Category("ACategory", 0);
		Category category2 = new Category("Tickets1", 0);
		Ticket ticket = new Ticket("Ticket1", "Ticket1Description", false);
		Ticket ticket2 = new Ticket("Ticket2", "Ticket2Description", true);
		Category category3 = new Category("Tickets2", 0);
		Ticket ticket3 = new Ticket("Ticket3", "Ticket3Description", false);
		Ticket ticket4 = new Ticket("Ticket4", "Ticket4Description", true);
		Ticket ticket5 = new Ticket("Ticket5", "Ticket5Description", false);

		category2.addTicket(ticket);
		category2.addTicket(ticket2);
		category3.addTicket(ticket3);
		category3.addTicket(ticket4);
		category3.addTicket(ticket5);
		
		SortedList<Category> categories = new SortedList<Category>();
		categories.add(category1);
		categories.add(category2);
		categories.add(category3);

		
		File f1 = new File("test-files/project2_ticket.txt");
		GroupWriter.writeGroupFile(f1, "Group", categories);
		
		checkFiles("test-files/expected_out.txt", "test-files/project2_ticket.txt");
		
		assertNotNull(f1);
	}

	/**
	 * Helper method to compare two files for the same contents
	 * 
	 * @param expFile expected output
	 * @param actFile actual output
	 */
	private void checkFiles(String expFile, String actFile) {
		try (Scanner expScanner = new Scanner(new File(expFile));
				Scanner actScanner = new Scanner(new File(actFile));) {

			while (expScanner.hasNextLine()) {
				assertEquals(expScanner.nextLine(), actScanner.nextLine());
			}

			expScanner.close();
			actScanner.close();
		} catch (IOException e) {
			fail("Error reading files.");
		}
	}

}