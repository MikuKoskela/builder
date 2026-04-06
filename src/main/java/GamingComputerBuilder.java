public class GamingComputerBuilder implements ComputerBuilder{

    private Computer computer = new Computer();


    @Override
    public void buildProcessor(){
        computer.setProcessor("intel i7");
    };

    @Override
    public void buildRAM(){
        computer.setRamSizeGB(32);
    };

    @Override
    public void buildHardDrive(){
        computer.setHardDrive("512GB SSD");
    };

    @Override
    public void buildGraphicCard(){
        computer.setGraphicsCard("Nvidia  GeForce RTX 5070 Ti");
    };

    @Override
    public void buildOperatingSystem(){
        computer.setOperatingSystem("Windows 10");
    };

    @Override
    public Computer getComputer(){
        return computer;
    }


}
