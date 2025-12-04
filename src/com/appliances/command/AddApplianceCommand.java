package com.appliances.command;
import com.appliances.service.ApartmentService;
public class AddApplianceCommand implements Command { 
    private ApartmentService s; 
    public AddApplianceCommand(ApartmentService s) { this.s = s; } 
    public void execute() { s.addNewAppliance(); } 
}