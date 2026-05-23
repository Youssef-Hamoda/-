package com.youssef.schedman;

import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.util.store.DataStoreFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.client.util.DateTime;

import com.google.api.services.driveactivity.v2.DriveActivityScopes;
import com.google.api.services.driveactivity.v2.model.DriveActivity;
import com.google.api.services.driveactivity.v2.DriveActivity.*;


public class driveClient {

    private static final String APPNAME = "Drive Listener";
    private static final GsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance();

    public static com.google.api.services.driveactivity.v2.DriveActivity getDriveService() throws IOException, GeneralSecurityException {
        //load credentials

        FileInputStream credentialStream = new FileInputStream("resources\\driveClient.json");
        GoogleCredentials credentials = GoogleCredentials.fromStream(credentialStream)
            .createScoped(Collections.singleton(DriveActivityScopes.DRIVE_ACTIVITY_READONLY));

        return new com.google.api.services.driveactivity.v2.DriveActivity.Builder(
                    GoogleNetHttpTransport.newTrustedTransport(),
                    JSON_FACTORY,
                    new HttpCredentialsAdapter(credentials))
            .setApplicationName(APPNAME)
            .build();      
    }
}
