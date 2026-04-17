package com.dpc.scheduler;

import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.annotation.TimerTrigger;
import com.microsoft.durabletask.azurefunctions.DurableClientContext;
import com.microsoft.durabletask.azurefunctions.DurableClientInput;

public class DpcScheduler {

    @FunctionName("SchedulerTrigger")
    public void run(
            @TimerTrigger(name = "timerInfo", schedule = "0 */1 * * * *") String timerInfo,

            @DurableClientInput(name = "client") DurableClientContext clientContext,

            final ExecutionContext context
    ) {
        context.getLogger().info("Scheduler triggered");

        String instanceId = clientContext.getClient()
                .scheduleNewOrchestrationInstance("OrchestratorFunction");

        context.getLogger().info("Started orchestration with ID = " + instanceId);
    }
}