package com.webhooksolver.service;

import com.webhooksolver.model.SolutionRequest;
import com.webhooksolver.model.WebhookRequest;
import com.webhooksolver.model.WebhookResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {

    private static final Logger logger = LoggerFactory.getLogger(WebhookService.class);

    @Value("${app.user.name}")
    private String userName;

    @Value("${app.user.regno}")
    private String userRegNo;

    @Value("${app.user.email}")
    private String userEmail;

    @Value("${app.api.generate-webhook}")
    private String generateWebhookUrl;

    @Value("${app.api.submit-solution}")
    private String submitSolutionUrl;

    private final RestTemplate restTemplate;

    public WebhookService() {
        this.restTemplate = new RestTemplate();
    }

    // Step 1: Generate webhook using your user details
    public WebhookResponse generateWebhook() {
        logger.info("Starting webhook generation...");
        logger.info("User Details - Name: {}, RegNo: {}, Email: {}", userName, userRegNo, userEmail);

        WebhookRequest request = new WebhookRequest(userName, userRegNo, userEmail);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);

        try {
            logger.info("Sending POST request to: {}", generateWebhookUrl);
            ResponseEntity<WebhookResponse> response = restTemplate.exchange(
                    generateWebhookUrl,
                    HttpMethod.POST,
                    entity,
                    WebhookResponse.class
            );

            WebhookResponse webhookResponse = response.getBody();
            logger.info("Webhook generated successfully!");
            logger.info("Webhook URL: {}", webhookResponse.getWebhook());
            logger.info("Access Token received: {}", webhookResponse.getAccessToken());

            return webhookResponse;

        } catch (Exception e) {
            logger.error("Error generating webhook: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to generate webhook", e);
        }
    }

    // Step 2: Determine which question to solve based on RegNo
    public String determineQuestion() {
        String lastTwoDigits = userRegNo.replaceAll("[^0-9]", "");
        if (lastTwoDigits.length() >= 2) {
            lastTwoDigits = lastTwoDigits.substring(lastTwoDigits.length() - 2);
        }

        int number = Integer.parseInt(lastTwoDigits);
        logger.info("Last two digits of RegNo: {}", number);

        if (number % 2 == 0) {
            logger.info("RegNo ends with EVEN number - Solving Question 2");
            return "QUESTION_2";
        } else {
            logger.info("RegNo ends with ODD number - Solving Question 1");
            return "QUESTION_1";
        }
    }

    // Step 3: Solve SQL problem (update query here)
    public String solveSQLProblem(String questionType) {
        logger.info("Solving SQL problem for: {}", questionType);

        String sqlQuery;

        if ("QUESTION_1".equals(questionType)) {
            // ✅ Replace this with your actual SQL for Question 1 (ODD)
            sqlQuery = "SELECT department, COUNT(*) FROM employees GROUP BY department;";

        } else {
            // ✅ Replace this with your actual SQL for Question 2 (EVEN)
            sqlQuery = "SELECT employee_id, employee_name FROM employees WHERE salary > 50000;";
        }

        logger.info("Generated SQL Query: {}", sqlQuery);
        return sqlQuery;
    }

    // Step 4: Submit solution to webhook
    public void submitSolution(String webhookUrl, String accessToken, String sqlQuery) {
        logger.info("Submitting solution to webhook...");
        logger.info("Webhook URL: {}", webhookUrl);

        SolutionRequest solution = new SolutionRequest(sqlQuery);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", accessToken);

        HttpEntity<SolutionRequest> entity = new HttpEntity<>(solution, headers);

        try {
            logger.info("Sending solution to: {}", webhookUrl);
            ResponseEntity<String> response = restTemplate.exchange(
                    webhookUrl,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            logger.info("Solution submitted successfully!");
            logger.info("Response Status: {}", response.getStatusCode());
            logger.info("Response Body: {}", response.getBody());

        } catch (Exception e) {
            logger.error("Error submitting solution: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to submit solution", e);
        }
    }

    // Step 5: Execute the entire workflow
    public void execute() {
        try {
            logger.info("=== Starting Webhook Solver Execution ===");

            WebhookResponse webhookResponse = generateWebhook();
            String questionType = determineQuestion();
            String sqlQuery = solveSQLProblem(questionType);
            submitSolution(webhookResponse.getWebhook(), webhookResponse.getAccessToken(), sqlQuery);

            logger.info("=== Execution Completed Successfully ===");

        } catch (Exception e) {
            logger.error("=== Execution Failed ===", e);
        }
    }
}
