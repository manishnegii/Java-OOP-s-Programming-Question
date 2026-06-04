package Template_Method_Pattern;

abstract class dataProcessor {
    public final void process(){
        readData();
        processData();
        saveData();
    }

    protected abstract void readData();
    protected abstract void processData();
    protected void saveData(){
        System.out.println("Saving in the Database");
    };
}
