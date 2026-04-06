public class Main {
    public static void main(String[] args) {

        // Build Gaming PC
        ComputerBuilder gamingBuilder = new GamingComputerBuilder();
        ComputerDirector director = new ComputerDirector(gamingBuilder);
        Computer gamingPC = director.constructComputer();

        System.out.println();

        System.out.println("=== Gaming PC Configuration ===");
        System.out.println(gamingPC);
        System.out.println();


        // Build Office PC
        ComputerBuilder officeBuilder = new OfficeComputerBuilder();
        director = new ComputerDirector(officeBuilder);
        Computer officePC = director.constructComputer();

        System.out.println("=== Office PC Configuration ===");
        System.out.println(officePC);
        System.out.println();
    }
}