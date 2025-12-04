package com.appliances.command;
import com.appliances.service.ApartmentService;
public class RemoveApplianceCommand implements Command { 
    private ApartmentService s; 
    public RemoveApplianceCommand(ApartmentService s) { this.s = s; } 
    public void execute() { s.removeAppliance(); } 
}