/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;

import edu.ncsu.csc216.wolf_tickets.model.tickets.Category;
import edu.ncsu.csc216.wolf_tickets.model.tickets.Ticket;
import edu.ncsu.csc216.wolf_tickets.model.util.ISortedList;
import edu.ncsu.csc216.wolf_tickets.model.util.ISwapList;

/**
 * This class recieves a file and writes a sortedList of categories to the file
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class GroupWriter {
	/**
	 * This method receive a File with the filename
	 * @param groupFile filename of the receiving file
	 * @param groupName name of the group
	 * @param categories receiving sorted list of categories
	 */
	public static void writeGroupFile(File groupFile, String groupName, ISortedList<Category> categories) {
		try {
			PrintStream fileWriter = new PrintStream(groupFile);
			fileWriter.print("! " + groupName + "\n");
			for(int j = 0; j < categories.size(); j++) {
				fileWriter.print("# " + categories.get(j).getCategoryName() + "," + categories.get(j).getCompletedCount() + "\n");
				ISwapList<Ticket> tickets = categories.get(j).getTickets();
				for(int i = 0; i < tickets.size(); i++) {
					fileWriter.println(tickets.get(i).toString().trim());
				}
			}
			fileWriter.close();
		} catch(FileNotFoundException e) {
			throw new IllegalArgumentException();
		}
	}
}
