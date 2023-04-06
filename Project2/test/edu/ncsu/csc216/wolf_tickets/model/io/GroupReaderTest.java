package edu.ncsu.csc216.wolf_tickets.model.io;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileNotFoundException;


import org.junit.jupiter.api.Test;
import edu.ncsu.csc216.wolf_tickets.model.group.Group;

/**
 * This class tests the GroupReader class
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class GroupReaderTest {

	/**
	 * This method tests the ReadGroupFile method
	 */
	@Test
	void testReadGroupFile() {
		File f = new File("test-files/group1.txt");
		Group group = null;
		try {
			group = GroupReader.readGroupFile(f);
		} catch (FileNotFoundException e) {
			fail("File should be valid");
		}
		assertEquals(group.getGroupName(), "CSC IT");
		assertEquals(4, group.getCategoriesNames().length);
	}

	/**
	 * This method tests the ReadGroupFile method with invalid files
	 */
	@Test
	void testReadGroupFileInvalid() {
		File f = new File("test-files/group3.txt");
		File notFound = new File("test-files/fakeFile.txt");;
		assertThrows(FileNotFoundException.class, () -> GroupReader.readGroupFile(f));
		
		assertThrows(FileNotFoundException.class, () -> GroupReader.readGroupFile(notFound));
	}

}
