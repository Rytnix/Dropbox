package com.cloudEagle.Assessment.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
public class dropBoxAuthService {

    @Value("${dropbox.client.id}")
    private String clientId;

    @Value("${dropbox.client.secret}")
    private String clientSecret;

    @Value("${dropbox.auth.code}")
    private String authCode;

    @Value("${dropbox.get.team.info.url}")
    private String teamInfoUrl;

    @Value("${dropbox.auth.token.url}")
    private String tokenUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public String getAccessToken() {
        return getAccessToken(authCode);
    }

    public String getAccessToken(String authorizationCode) {
        String url = tokenUrl;

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("code", authorizationCode);
        body.add("grant_type", "authorization_code");
        body.add("client_id", clientId);
        body.add("client_secret", clientSecret);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
            
            System.out.println("Dropbox OAuth2 Token Response:");
            System.out.println("Status Code: " + response.getStatusCode());
            System.out.println("Response Body: " + response.getBody());
            
            return response.getBody();
        } catch (Exception e) {
            System.err.println("Error calling Dropbox OAuth2 token endpoint: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to get access token from Dropbox", e);
        }
    }

    public String getTeamInfo(String accessToken) {
        String url = teamInfoUrl;

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        String emptyJsonBody = "null";
        HttpEntity<String> request = new HttpEntity<>(emptyJsonBody, headers);

        try {
            System.out.println("Dropbox Team Info Request:");
            System.out.println("URL: " + url);
            System.out.println("Headers: " + headers);
            System.out.println("Request Body: " + emptyJsonBody);
            
            ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
            
            System.out.println("Dropbox Team Info Response:");
            System.out.println("Status Code: " + response.getStatusCode());
            System.out.println("Response Headers: " + response.getHeaders());
            System.out.println("Response Body: " + response.getBody());
            
            return response.getBody();
        } catch (Exception e) {
            System.err.println("Error calling Dropbox team info endpoint: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to get team info from Dropbox", e);
        }
    }

    public String getTeamInfoWithToken() {
        String tokenResponse = getAccessToken();
        
        String accessToken = extractAccessToken(tokenResponse);
        
        return getTeamInfo(accessToken);
    }

    private String extractAccessToken(String tokenResponse) {
        try {
            int startIndex = tokenResponse.indexOf("\"access_token\":") + 17;
            int endIndex = tokenResponse.indexOf("\"", startIndex);
            return tokenResponse.substring(startIndex, endIndex);
        } catch (Exception e) {
            System.err.println("Error extracting access token: " + e.getMessage());
            throw new RuntimeException("Failed to extract access token from response", e);
        }
    }
}
