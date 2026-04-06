public class OfficeComputerBuilder implements ComputerBuilder{

    private Computer computer = new Computer();

    @Override
    public void buildProcessor(){
        computer.setProcessor("intel i9");
    };

    @Override
    public void buildRAM(){
        computer.setRamSizeGB(32);
    };

    @Override
    public void buildHardDrive(){
        computer.setHardDrive("2T HDD");
    };

    @Override
    public void buildGraphicCard(){
        computer.setGraphicsCard("AMD Radeon Pro 500");
    };

    @Override
    public void buildOperatingSystem(){
        computer.setOperatingSystem("Mac");
    };

    @Override
    public Computer getComputer(){
        return computer;
    }


}
