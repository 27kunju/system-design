package StructuralPattern.facade;

public class SoftwareCheck {
    OSCheckOnBoot osCheckOnBoot;
    DriverCheck driverCheck;

    public SoftwareCheck(){
        this.driverCheck = new DriverCheck();
        this.osCheckOnBoot = new OSCheckOnBoot();
    }

    public boolean checkSoftwareOnBoot(){
        return osCheckOnBoot.checkOSOnBoot() && driverCheck.checkDriverOnBoot();
    }
}
