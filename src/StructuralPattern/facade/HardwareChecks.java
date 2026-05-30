package StructuralPattern.facade;

public class HardwareChecks {
    MotherBoard motherBoard;
    RAM ram;

    public HardwareChecks(MotherBoard motherBoard, RAM ram){
        this.motherBoard = motherBoard;
        this.ram = new RAM();
    }

    boolean checkAllHardware(){
        return motherBoard.checkMotherBoardOnBoot() && ram.checkRAMOnBoot();
    }
}
