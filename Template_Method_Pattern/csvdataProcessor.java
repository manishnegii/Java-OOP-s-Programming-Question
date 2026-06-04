package Template_Method_Pattern;

public class csvdataProcessor extends dataProcessor {

    @Override
    protected void readData(){
        System.out.println("Reading Data From CSV");
    }

    @Override
    protected void processData(){
        System.out.println("Processing Data from CSV");
    }
}

class xmldataProcessor extends  dataProcessor{

    @Override
    protected void readData(){
        System.out.println("Reading Data From CSV");
    }

    @Override
    protected void processData() {
        System.out.println("Processing Data from CSV");
    }
}
