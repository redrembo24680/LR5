package com.appliances.command;
import com.appliances.service.ApartmentService;
public class SortAppliancesCommand implements Command { 
    private ApartmentService s; 
    public SortAppliancesCommand(ApartmentService s) { this.s = s; } 
    public void execute() { s.sortByPower(); } 
}