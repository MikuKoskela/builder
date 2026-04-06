public class Computer {

    private String processor;
    private int ramSizeGB;
    private String hardDrive;
    private String graphicsCard;
    private String operatingSystem;

    public String getProcessor() {
        return processor;
    }

    public int getRamSizeGB() {
        return ramSizeGB;
    }

    public String getHardDrive() {
        return hardDrive;
    }

    public String getGraphicsCard() {
        return graphicsCard;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setGraphicsCard(String graphicsCard) {
        this.graphicsCard = graphicsCard;
    }

    public void setHardDrive(String hardDrive) {
        this.hardDrive = hardDrive;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public void setRamSizeGB(int ramSizeGB) {
        this.ramSizeGB = ramSizeGB;
    }

    @Override
    public String toString() {
        return "Computer {" +
                "\n  Processor='" + processor + '\'' +
                ",\n  RAM=" + ramSizeGB + " GB" +
                ",\n  Hard Drive='" + hardDrive + '\'' +
                ",\n  Graphics Card='" + graphicsCard + '\'' +
                ",\n  Operating System='" + operatingSystem + '\'' +
                "\n}";
    }
}