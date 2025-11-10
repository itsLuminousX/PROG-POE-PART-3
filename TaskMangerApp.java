package com.taskmanager;

import java.util.ArrayList;
import java.util.List;

public class TaskMangerApp {
    private List<String> developers = new ArrayList<>();
    private List<String> taskNames = new ArrayList<>();
    private List<String> taskIDs = new ArrayList<>();
    private List<Integer> durations = new ArrayList<>();
    private List<String> statuses = new ArrayList<>();

    public void addTask(String developer, String taskName, int duration, String status) {
        developers.add(developer);
        taskNames.add(taskName);
        durations.add(duration);
        statuses.add(status);
        taskIDs.add(generateTaskID(taskName, developers.size()));
    }

    private String generateTaskID(String taskName, int index) {
        String prefix = taskName.length() >= 2 ? taskName.substring(0, 2).toUpperCase() : taskName.toUpperCase();
        return prefix + ":" + index;
    }


    public List<String> getTasksByStatus(String status) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < statuses.size(); i++) {
            if (statuses.get(i).equalsIgnoreCase(status)) {
                result.add("Developer: " + developers.get(i) +
                        ", Task: " + taskNames.get(i) +
                        ", Duration: " + durations.get(i));
            }
        }
        return result;
    }

    // Find longest task
    public String getLongestTask() {
        if (durations.isEmpty()) return "No tasks available.";
        int maxIndex = 0;
        for (int i = 1; i < durations.size(); i++) {
            if (durations.get(i) > durations.get(maxIndex)) {
                maxIndex = i;
            }
        }
        return developers.get(maxIndex) + ", " + durations.get(maxIndex);
    }


    public String searchTaskByName(String name) {
        for (int i = 0; i < taskNames.size(); i++) {
            if (taskNames.get(i).equalsIgnoreCase(name)) {
                return "Task: " + taskNames.get(i) +
                        ", Developer: " + developers.get(i) +
                        ", Status: " + statuses.get(i);
            }
        }
        return "Task not found.";
    }


    public List<String> searchTasksByDeveloper(String developerName) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < developers.size(); i++) {
            if (developers.get(i).equalsIgnoreCase(developerName)) {
                result.add("Task: " + taskNames.get(i) +
                        ", Status: " + statuses.get(i));
            }
        }
        return result;
    }


    public String deleteTask(String taskName) {
        for (int i = 0; i < taskNames.size(); i++) {
            if (taskNames.get(i).equalsIgnoreCase(taskName)) {
                developers.remove(i);
                taskNames.remove(i);
                taskIDs.remove(i);
                durations.remove(i);
                statuses.remove(i);
                return "Entry \"" + taskName + "\" successfully deleted";
            }
        }
        return "Task not found.";
    }


    public List<String> displayReport() {
        List<String> report = new ArrayList<>();
        for (int i = 0; i < taskNames.size(); i++) {
            report.add("TaskID: " + taskIDs.get(i) +
                    ", Developer: " + developers.get(i) +
                    ", Task: " + taskNames.get(i) +
                    ", Duration: " + durations.get(i) +
                    ", Status: " + statuses.get(i));
        }
        return report;
    }
}
