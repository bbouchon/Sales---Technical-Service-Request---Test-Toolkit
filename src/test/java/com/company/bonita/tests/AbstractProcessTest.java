package com.company.bonita.tests;

import com.bonitasoft.test.toolkit.TestProcessConnector;
import com.bonitasoft.test.toolkit.model.ProcessDefinition;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Base class for all Bonita process integration tests.
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class AbstractProcessTest {
    
    private static final Logger logger = LoggerFactory.getLogger(AbstractProcessTest.class);
    
    protected TestProcessConnector client;
    private final List<ProcessDefinition> deployedProcesses = new ArrayList<>();
    
    @BeforeAll
    void setUpBonitaClient() {
        String bonitaUrl = getSystemProperty("bonita.url", "http://localhost:8080/bonita");
        String techUser = getSystemProperty("bonita.tech.user", "install");
        String techPassword = getSystemProperty("bonita.tech.password", "install");
        
        logger.info("Connecting to Bonita Runtime at: {}", bonitaUrl);
        
        try {
            client = new TestProcessConnector()
                .setBonitaUrl(bonitaUrl)
                .setCredentials(techUser, techPassword)
                .build();
            
            logger.info("Successfully connected to Bonita Runtime");
        } catch (Exception e) {
            logger.error("Failed to connect to Bonita Runtime", e);
            throw new RuntimeException("Cannot initialize Bonita client", e);
        }
    }
    
    @AfterAll
    void tearDownProcessInstances() {
        logger.info("Starting cleanup of {} deployed processes", deployedProcesses.size());
        
        for (ProcessDefinition process : deployedProcesses) {
            try {
                client.deleteProcessInstances(process);
                client.undeploy(process);
                logger.info("Successfully cleaned up process: {}", process.getName());
            } catch (Exception e) {
                logger.warn("Failed to cleanup process: {}. Error: {}", 
                    process.getName(), e.getMessage());
            }
        }
    }
    
    protected ProcessDefinition deployProcess(String barFileName) {
        logger.info("Deploying process from: {}", barFileName);
        
        String resourcePath = "processes/" + barFileName;
        InputStream barStream = getClass().getClassLoader().getResourceAsStream(resourcePath);
        
        if (barStream == null) {
            throw new RuntimeException("Process .bar file not found: " + barFileName);
        }
        
        try {
            ProcessDefinition process = client.deploy(barStream).toProcessDefinition();
            deployedProcesses.add(process);
            logger.info("Successfully deployed process: {}", process.getName());
            return process;
        } catch (Exception e) {
            throw new RuntimeException("Failed to deploy process: " + barFileName, e);
        }
    }
    
    private String getSystemProperty(String key, String defaultValue) {
        String value = System.getProperty(key);
        return (value == null || value.trim().isEmpty()) ? defaultValue : value;
    }
}
