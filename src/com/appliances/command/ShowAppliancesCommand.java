package com.appliances.command;
import com.appliances.service.ApartmentService;
public class ShowAppliancesCommand implements Command { 
    private ApartmentService s; 
    public ShowAppliancesCommand(ApartmentService s) { this.s = s; } 
    public void execute() { s.showAllAppliances(); } 
}