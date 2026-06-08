package com.tasksmanagement.taskservice.client;

import com.tasksmanagement.taskservice.exception.UserValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

/**
 * Synchronous REST client for the User Service.
 *
 * Used by TaskService to validate that an assignee actually exists
 * and is active before persisting a new Task. This is the canonical
 * synchronous request-response interaction documented in Chapter 5.
 */
@Component
public class UserServiceClient {

    private static final Logger log = LoggerFactory.getLogger(UserServiceClient.class);

    private final RestTemplate restTemplate;
    private final String userServiceBaseUrl;

    public UserServiceClient(RestTemplate restTemplate,
                             @Value("${user-service.base-url}") String userServiceBaseUrl) {
        this.restTemplate = restTemplate;
        this.userServiceBaseUrl = userServiceBaseUrl;
    }

    /**
     * Calls GET {user-service}/api/users/{id}/exists and returns the
     * response payload. Throws UserValidationException if the user
     * does not exist, is inactive, or the User Service is unreachable.
     */
    public UserExistsDto verifyActiveUser(Long userId) {
        String url = userServiceBaseUrl + "/api/users/" + userId + "/exists";
        try {
            UserExistsDto response = restTemplate.getForObject(url, UserExistsDto.class);
            if (response == null || !response.isExists()) {
                throw new UserValidationException("Assignee user " + userId + " does not exist");
            }
            if (!response.isActive()) {
                throw new UserValidationException("Assignee user " + userId + " is inactive");
            }
            return response;
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new UserValidationException("Assignee user " + userId + " does not exist");
            }
            log.error("User Service returned {} for user {}", e.getStatusCode(), userId);
            throw new UserValidationException("User Service error: " + e.getStatusCode());
        } catch (ResourceAccessException e) {
            log.error("User Service unreachable at {}: {}", url, e.getMessage());
            throw new UserValidationException("User Service is unreachable");
        }
    }
}
