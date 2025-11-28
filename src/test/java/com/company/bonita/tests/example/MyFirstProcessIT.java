package com.company.bonita.tests.example;

import com.company.bonita.tests.AbstractProcessTest;
import com.bonitasoft.test.toolkit.model.ProcessDefinition;
import com.bonitasoft.test.toolkit.model.ProcessInstance;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.bonitasoft.test.toolkit.assertion.ProcessInstanceAssert.assertThat;

/**
 * Example integration test for a Bonita process.
 * 
 * To use this template:
 * 1. Add your .bar file to src/test/resources/processes/
 * 2. Update the bar file name in setUp()
 * 3. Adapt test scenarios to your process
 */
@DisplayName("My First Process Integration Tests")
public class MyFirstProcessIT extends AbstractProcessTest {
    
    private ProcessDefinition process;
    
    @BeforeEach
    void setUp() {
        // TODO: Replace with your actual .bar file name
        // process = deployProcess("YourProcess--1.0.bar");
        
        // This is a placeholder - the test will fail until you add a real .bar file
        // Uncomment and adapt once you have your process file
    }
    
    // @Test
    @DisplayName("Process should complete successfully with valid input")
    void should_complete_successfully_when_input_is_valid() {
        // TODO: Implement your test scenario
        
        // Example pattern:
        // ProcessInstance instance = client
        //     .start(process)
        //     .with("inputVariable", "test value")
        //     .execute();
        //
        // client.waitForTask(instance, "Task1")
        //       .with("output", "result")
        //       .execute();
        //
        // assertThat(instance)
        //     .isCompleted()
        //     .hasVariable("outputVariable", "expected value");
    }
}
