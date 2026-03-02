package br.bernardomecabo.ifsc.process_scheduler.model;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
public class ProcessModel {
    @SerializedName("simulation_time")
    private int simulationTime;

    @SerializedName("scheduler_name")
    private String schedulerName;

    private List<TaskModel> tasks;
}
