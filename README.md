# Dropbox API Implementation

This project implements Dropbox API integration for authentication and team information retrieval.

## APIs Implemented

| API Endpoint | Purpose | Method |
|--------------|---------|--------|
| `/oauth2/token` | Get access token using authorization code | POST |
| `/2/team/get_info` | Retrieve team information | POST |

## Service Implementation

The `DropboxAuthService` handles all Dropbox API interactions including:
- OAuth2 token generation using authorization code
- Team information retrieval with proper JSON content type
- Request and response logging for debugging

Reference: [DropboxAuthService.java](https://github.com/Rytnix/Dropbox/blob/SayNoToMaster/src/main/java/com/cloudEagle/Assessment/service/dropBoxAuthService.java)

## Configuration

Update the following keys in `src/main/resources/application.properties` file:

| Property Key | Description | Example Value |
|--------------|-------------|---------------|
| `dropbox.client.id` | Your Dropbox app client ID | xxxxx |
| `dropbox.client.secret` | Your Dropbox app client secret | xxxx |
| `dropbox.auth.code` | Authorization code from Dropbox | xxxxx |
| `dropbox.auth.token.url` | Token endpoint URL | https://api.dropbox.com/oauth2/token |
| `dropbox.get.team.info.url` | Team info endpoint URL | https://api.dropboxapi.com/2/team/get_info |

## How to Run

1. Open terminal in project directory
2. Run the following command:
   ```bash
   ./gradlew bootRun
   ```

The application will start and you can access the endpoints to get Dropbox team information.
