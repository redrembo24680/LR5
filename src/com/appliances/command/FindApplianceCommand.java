package com.appliances.command;
import com.appliances.service.ApartmentService;
public class FindApplianceCommand implements Command { 
    private ApartmentService s; 
    public FindApplianceCommand(ApartmentService s) { this.s = s; } 
    public void execute() { s.findByRange(); } 
}