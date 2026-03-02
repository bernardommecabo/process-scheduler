package br.bernardomecabo.ifsc.process_scheduler.helpers;

import br.bernardomecabo.ifsc.process_scheduler.model.ProcessModel;
import br.bernardomecabo.ifsc.process_scheduler.model.TaskModel;
import com.google.gson.Gson;

import java.io.FileReader;
import java.util.List;

public class JsonConfigHelper {

    public static ProcessModel getProcessModel() {
        Gson gson = new Gson();

        try(FileReader file = new FileReader("B:\\Projetos\\process-scheduler\\src\\main\\java\\br\\bernardomecabo\\ifsc\\process_scheduler\\resources\\process.json")){
            ProcessModel process = gson.fromJson(file, ProcessModel.class);

            System.out.println("Simulation Time: " + process.getSimulationTime());
            System.out.println("Scheduler Name: " + process.getSchedulerName() + "\n");

            List<TaskModel> tasks = process.getTasks();
            tasks.forEach(task -> {
                System.out.println("Offset: " + task.getOffset());
                System.out.println("Computational Time: " + task.getComputationTime());
                System.out.println("Period Time: " + task.getPeriodTime());
                System.out.println("Quantum: " + task.getQuantum());
                System.out.println("Deadline: " + task.getDeadline() + "\n");
            });

            return process;
        }
        catch(Exception ex){
            ex.printStackTrace();
        }
        return null;
    }
}
