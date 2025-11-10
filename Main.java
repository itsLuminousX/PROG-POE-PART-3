package com.taskmanager;

import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        TaskMangerApp manager = new TaskMangerApp();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;


        manager.addTask("Mike Smith", "Create Login", 5, "To Do");
        manager.addTask("Edward Harrington", "Create Add Features", 8, "Doing");
        manager.addTask("Samantha Paulson", "Create Reports", 2, "Done");
        manager.addTask("Glenda Oberholzer", "Add Arrays", 11, "To Do");

        while (running) {
            System.out.println("\n=== Task Manager Menu ===");
            System.out.println("1. Display tasks with status 'Done'");
            System.out.println("2. Display task with longest duration");
            System.out.println("3. Search task by name");
            System.out.println("4. Search tasks by developer");
            System.out.println("5. Delete task by name");
            System.out.println("6. Display full report");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            // Validate input
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // clear invalid input
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    List<String> doneTasks = manager.getTasksByStatus("Done");
                    if (doneTasks.isEmpty()) {
                        System.out.println("No tasks with status 'Done'.");
                    } else {
                        System.out.println("=== Tasks with Status 'Done' ===");
                        for (String task : doneTasks) {
                            System.out.println(task);
                        }
                    }
                    break;

                case 2:
                    System.out.println("Longest Task: " + manager.getLongestTask());
                    break;

                case 3:
                    System.out.print("Enter task name: ");
                    String name = scanner.nextLine().trim();
                    System.out.println(manager.searchTaskByName(name));
                    break;

                case 4:
                    System.out.print("Enter developer name: ");
                    String dev = scanner.nextLine().trim();
                    List<String> tasks = manager.searchTasksByDeveloper(dev);
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks found for developer.");
                    } else {
                        System.out.println("=== Tasks for Developer ===");
                        for (String task : tasks) {
                            System.out.println(task);
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter task name to delete: ");
                    String delName = scanner.nextLine().trim();
                    System.out.println(manager.deleteTask(delName));
                    break;

                case 6:
                    List<String> report = manager.displayReport();
                    if (report.isEmpty()) {
                        System.out.println("No tasks to display.");
                    } else {
                        System.out.println("=== Full Task Report ===");
                        for (String line : report) {
                            System.out.println(line);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Exiting Task Manager. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }
}
