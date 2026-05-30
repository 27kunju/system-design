package StructuralPattern.facade;

public class LaptopOnSwitch {
    SoftwareCheck softwareCheck;
    HardwareChecks hardwareChecks;
    public  LaptopOnSwitch(){
        this.softwareCheck = new SoftwareCheck();
//        this.hardwareChecks = new HardwareChecks();
    }
}
