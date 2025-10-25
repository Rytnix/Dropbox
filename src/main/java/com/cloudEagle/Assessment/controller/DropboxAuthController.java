package com.cloudEagle.Assessment.controller;

import com.cloudEagle.Assessment.service.dropBoxAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dropbox")
public class DropboxAuthController {

    @Autowired
    private dropBoxAuthService dropBoxAuthService;

    @PostMapping("/token")
    public ResponseEntity<String> getAccessToken(@RequestParam(required = false) String code) {
        try {
            String response;
            if (code != null && !code.isEmpty()) {
                response = dropBoxAuthService.getAccessToken(code);
            } else {
                response = dropBoxAuthService.getAccessToken();
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/team/info")
    public ResponseEntity<String> getTeamInfo() {
        try {
            String response = dropBoxAuthService.getTeamInfoWithToken();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error: " + e.getMessage());
        }
    }
}
