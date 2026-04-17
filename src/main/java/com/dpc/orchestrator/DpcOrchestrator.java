package com.dpc.orchestrator;

import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.durabletask.TaskOrchestrationContext;
import com.microsoft.durabletask.azurefunctions.DurableOrchestrationTrigger;

public class DpcOrchestrator {

    @FunctionName("OrchestratorFunction")
    public String orchestrator(
            @DurableOrchestrationTrigger(name = "context") TaskOrchestrationContext ctx
    ) {
        String result1 = ctx.callActivity("TestActivity", "Task1", String.class).await();

        return "Done";
    }
}