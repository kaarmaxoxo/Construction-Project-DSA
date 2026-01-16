/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpms.controller;

/**
 *
 * @author kaarma
 */
public class AppData {
 
// One shared controller for the whole system
    public static final ProjectController projectController = new ProjectController();

    private AppData() {
        // Prevent creating objects of AppData
    } 
}
