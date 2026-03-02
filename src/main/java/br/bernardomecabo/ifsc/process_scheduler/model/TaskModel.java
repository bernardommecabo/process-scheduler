package br.bernardomecabo.ifsc.process_scheduler.model;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;

@Getter
public class TaskModel {
    private int offset;

    @SerializedName("computation_time")
    private int computationTime;

    @SerializedName("period_time")
    private int periodTime;

    private int quantum;
    private int deadline;
}
