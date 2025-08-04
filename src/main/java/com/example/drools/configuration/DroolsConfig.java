package com.example.drools.configuration;

import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.KieModule;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class DroolsConfig {

    private static final String RULES_PATH = "rules/";

    @Bean
    public KieContainer kieContainer() {
        try {
            KieServices kieServices = KieServices.Factory.get();
            KieFileSystem kieFileSystem = kieServices.newKieFileSystem();

            // Add your .drl file from classpath
            kieFileSystem.write(ResourceFactory.newClassPathResource(RULES_PATH + "offers.drl"));

            KieBuilder kieBuilder = kieServices.newKieBuilder(kieFileSystem);
            kieBuilder.buildAll();

            // Check for errors
            KieModule kieModule = kieBuilder.getKieModule();
            if (kieBuilder.getResults().hasMessages(org.kie.api.builder.Message.Level.ERROR)) {
                throw new RuntimeException("Build Errors:\n" + kieBuilder.getResults().toString());
            }

            return kieServices.newKieContainer(kieModule.getReleaseId());
        } catch (Exception e) {
            throw new RuntimeException("Failed to create KieContainer", e);
        }
    }

    @Bean
    @Scope("prototype") // Create new session for each request
    public KieSession kieSession(KieContainer kieContainer) {
        System.out.println("=== Creating KieSession Bean ===");
        try {
            KieSession session = kieContainer.newKieSession();
            System.out.println("=== KieSession created successfully ===");
            return session;
        } catch (Exception e) {
            System.err.println("Failed to create KieSession: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to create KieSession", e);
        }
    }
}
