/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpms.controller;

import cpms.model.Project;
import java.util.ArrayList;
/**
 *
 * @author kaarma
 */
public class ProjectController {
 // Data Structure to store all projects in memory
    private final ArrayList<Project> projectList = new ArrayList<>();

  
    // CREATE (ADD)
    
    public boolean addProject(Project project) {
        // Prevent duplicate ID
        if (findProjectById(project.getProjectId()) != null) {
            return false;
        }
        projectList.add(project);
        return true;
    }


    // READ (VIEW ALL)
 
    public ArrayList<Project> getAllProjects() {
        return projectList;
    }

    
    // UPDATE

    public boolean updateProject(Project updatedProject) {
        Project existing = findProjectById(updatedProject.getProjectId());
        if (existing == null) {
            return false;
        }

        existing.setProjectName(updatedProject.getProjectName());
        existing.setProjectDescription(updatedProject.getProjectDescription());
        return true;
    }

  
    // DELETE

    public boolean deleteProject(int projectId) {
        Project existing = findProjectById(projectId);
        if (existing == null) {
            return false;
        }
        projectList.remove(existing);
        return true;
    }


    // SEARCH (Linear Search by Name)
 
    public ArrayList<Project> searchProjectsByName(String keyword) {
        ArrayList<Project> results = new ArrayList<>();
        String key = keyword.toLowerCase().trim();

        for (Project p : projectList) {
            if (p.getProjectName().toLowerCase().contains(key)) {
                results.add(p);
            }
        }
        return results;
    }

   
    // SORT (Bubble Sort by ID)
    
    public void sortById() {
        for (int i = 0; i < projectList.size() - 1; i++) {
            for (int j = 0; j < projectList.size() - i - 1; j++) {
                if (projectList.get(j).getProjectId() > projectList.get(j + 1).getProjectId()) {
                    Project temp = projectList.get(j);
                    projectList.set(j, projectList.get(j + 1));
                    projectList.set(j + 1, temp);
                }
            }
        }
    }

   
    // SORT (Bubble Sort by Name A-Z)
    
    public void sortByName() {
        for (int i = 0; i < projectList.size() - 1; i++) {
            for (int j = 0; j < projectList.size() - i - 1; j++) {
                String a = projectList.get(j).getProjectName().toLowerCase();
                String b = projectList.get(j + 1).getProjectName().toLowerCase();

                if (a.compareTo(b) > 0) {
                    Project temp = projectList.get(j);
                    projectList.set(j, projectList.get(j + 1));
                    projectList.set(j + 1, temp);
                }
            }
        }
    }

  
    // Helper: Find by ID (Linear Search)

    public Project findProjectById(int projectId) {
        for (Project p : projectList) {
            if (p.getProjectId() == projectId) {
                return p;
            }
        }
        return null;
    }  
}


