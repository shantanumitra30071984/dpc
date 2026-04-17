package com.dpc.activity;

import com.dpc.service.TestService;
import com.microsoft.azure.functions.annotation.FunctionName;
import com.microsoft.azure.functions.ExecutionContext;

import com.microsoft.durabletask.azurefunctions.DurableActivityTrigger;
import jakarta.inject.Inject;

public class TestActivity {
@Inject
    TestService testService;
    @FunctionName("TestActivity")
    public String run(
            @DurableActivityTrigger(name = "input") String input,
            final ExecutionContext context
    ) {
        context.getLogger().info("Processing: " + input);
testService.doSomething();
        // Simulate business logic (DB / API / etc.)
        return "Processed " + input;
    }
}