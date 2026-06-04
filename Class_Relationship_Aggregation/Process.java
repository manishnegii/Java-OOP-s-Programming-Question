package Class_Relationship_Aggregation;

import java.util.ArrayList;
import java.util.List;

public class Process {
    private final String processId;
    private final String processName;
    private String state;
    private String currentserverId;

    public Process(String processId,String processName){
        this.processId=processId;
        this.processName=processName;
        this.state= "CREATED";
    }

    public void start(){
        state="RUNNING";
        System.out.println(processName+ "Started");
    }

    public void stop(){
        state="STOPPED";
        System.out.println(processName+ "Stopped");
    }

    public void assigntoServer(String serverId){
        this.currentserverId=serverId;
        System.out.println(processName+ "Assign to server "+serverId);
    }

    public String getProcessName(){
        return processName;
    }
    public String getProcessId(){
        return processId;
    }
}

class Server{
    private final String serverId;
    private final String hostName;
    private final List<Process> runningProcess = new ArrayList<>();

    public Server(String serverId, String hostName){
        this.hostName=hostName;
        this.serverId=serverId;
    }

    //Aggregation: Server only attaches existing process
    public void attachProcess(Process process){
        runningProcess.add(process);
        process.assigntoServer(serverId);
    }

    public void detachProcess(Process process){
        runningProcess.remove(process);
        System.out.println("Deatched process");
    }

    public void listProcess(){
        System.out.println("Server "+hostName+ " is running");
        for(Process p: runningProcess){
            System.out.println("-"+p.getProcessName()+ "[" +
                    p.getProcessId() + "]");
        }
    }
}