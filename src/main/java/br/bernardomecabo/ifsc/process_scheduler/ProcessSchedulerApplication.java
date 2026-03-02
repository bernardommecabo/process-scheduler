package br.bernardomecabo.ifsc.process_scheduler;

import br.bernardomecabo.ifsc.process_scheduler.helpers.JsonConfigHelper;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProcessSchedulerApplication {

	public static void main(String[] args) {
        var process = JsonConfigHelper.getProcessModel();

        System.out.println("Process Model: " + process);
	}
}
