package com.appliances.command;
import com.appliances.service.ApartmentService;
public class CalculatePowerCommand implements Command { 
    private ApartmentService s; 
    public CalculatePowerCommand(ApartmentService s) { this.s = s; } 
    public void execute() { s.calculateTotalPower(); } 
}