package com.appliances.command;
import com.appliances.service.ApartmentService;
public class SwitchPowerCommand implements Command { 
    private ApartmentService s; 
    public SwitchPowerCommand(ApartmentService s) { this.s = s; } 
    public void execute() { s.switchPower(); } 
}