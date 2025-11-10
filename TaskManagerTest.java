import com.taskmanager.TaskMangerApp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskManagerAppTest {
    private TaskMangerApp manager;

    @BeforeEach
    void setUp() {
        manager = new TaskMangerApp();
        manager.addTask("Mike Smith", "Create Login", 5, "To Do");
        manager.addTask("Edward Harrington", "Create Add Features", 8, "Doing");
        manager.addTask("Samantha Paulson", "Create Reports", 2, "Done");
        manager.addTask("Glenda Oberholzer", "Add Arrays", 11, "To Do");
    }

    @Test
    void testDeveloperArrayPopulated() {
        List<String> report = manager.displayReport();
        assertTrue(report.stream().anyMatch(s -> s.contains("Mike Smith")));
        assertTrue(report.stream().anyMatch(s -> s.contains("Edward Harrington")));
        assertTrue(report.stream().anyMatch(s -> s.contains("Samantha Paulson")));
        assertTrue(report.stream().anyMatch(s -> s.contains("Glenda Oberholzer")));
    }

    @Test
    void testLongestTask() {
        assertEquals("Glenda Oberholzer, 11", manager.getLongestTask());
    }

    @Test
    void testSearchTaskByName() {
        String result = manager.searchTaskByName("Create Login");
        assertTrue(result.contains("Create Login"));
        assertTrue(result.contains("Mike Smith"));
        assertTrue(result.contains("To Do"));
    }

    @Test
    void testSearchTasksByDeveloper() {
        List<String> tasks = manager.searchTasksByDeveloper("Samantha Paulson");
        assertEquals(1, tasks.size());
        assertTrue(tasks.get(0).contains("Create Reports"));
    }

    @Test
    void testDeleteTask() {
        String response = manager.deleteTask("Create Reports");
        assertEquals("Entry \"Create Reports\" successfully deleted", response);

        // Verify deletion
        String searchResult = manager.searchTaskByName("Create Reports");
        assertEquals("Task not found.", searchResult);
    }

    @Test
    void testDisplayReport() {
        List<String> report = manager.displayReport();
        assertEquals(4, report.size()); // initially 4 tasks
    }

    @Test
    void testGetTasksByStatusDone() {
        List<String> doneTasks = manager.getTasksByStatus("Done");
        assertEquals(1, doneTasks.size());
        assertTrue(doneTasks.get(0).contains("Samantha Paulson"));
    }
}
