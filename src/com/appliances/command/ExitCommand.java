package com.appliances.command;
public class ExitCommand implements Command { 
    public void execute() { System.out.println("Програма завершена. До зустрічі!"); System.exit(0); } 
}