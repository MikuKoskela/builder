public class ComputerDirector {

    ComputerBuilder cb;

    public ComputerDirector(ComputerBuilder computerBuilder){
        this.cb = computerBuilder;
    }

    public Computer constructComputer(){
        cb.buildGraphicCard();
        cb.buildHardDrive();
        cb.buildOperatingSystem();
        cb.buildRAM();
        cb.buildProcessor();
        return cb.getComputer();
    }


}
