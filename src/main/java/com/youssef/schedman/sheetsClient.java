package com.youssef.schedman;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.*;

import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.api.services.sheets.v4.model.Sheet;
import com.google.api.services.sheets.v4.model.Spreadsheet;
import com.google.api.services.sheets.v4.model.ValueRange;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.client.json.gson.GsonFactory;

public class sheetsClient 
{
    private static final String APPNAME = "Schedule Manager";
    private static final GsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance();

    public static Sheets getSheetsService() throws IOException, GeneralSecurityException {
        //load credentials

        FileInputStream credentialStream = new FileInputStream("resources\\sheetsClient.json");
        GoogleCredentials credentials = GoogleCredentials.fromStream(credentialStream)
            .createScoped(Collections.singleton(SheetsScopes.SPREADSHEETS_READONLY));

        return new Sheets.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                JSON_FACTORY,
                new HttpCredentialsAdapter(credentials))
            .setApplicationName(APPNAME)
            .build();
    }

    public static List<List<Object>> getValues(String sheetID, String range) {
        //use client to fetch sheet
        //used implementation from Google dev docs 
        
        try {   
            Sheets service = getSheetsService();
            ValueRange result = service.spreadsheets().values().get(sheetID, range).execute();
            List<List<Object>> vals = result.getValues();

            if (vals == null || vals.isEmpty()) {
                System.out.println("No data found.");
            } else {
                System.out.printf("%d rows retrieved.%n", vals.size());
            }

            return vals;

        } catch (GoogleJsonResponseException e) {
            System.err.println("Google API Error: " + e.getDetails().getMessage());
            return null;
        

        } catch (GeneralSecurityException e) {
            System.err.println("Security/Transport Error: " + e.getMessage());
            return null;
    
        } catch (IOException e) {
            System.err.println("IO Exception: " + e.getMessage());
            return null;
        }
    
        
    }

    public static String getTitle(String sheetID) {
        try {   
            Sheets service = getSheetsService();
            Spreadsheet result = service.spreadsheets().get(sheetID).execute();
            List<Sheet> vals = result.getSheets();

            if (vals == null || vals.isEmpty()) {
                System.out.println("No data found.");
            } else {
                System.out.printf("%d rows retrieved.%n", vals.size());
            }

            return vals.getFirst().getProperties().getTitle();

        } catch (GoogleJsonResponseException e) {
            System.err.println("Google API Error: " + e.getDetails().getMessage());
            return null;
        

        } catch (GeneralSecurityException e) {
            System.err.println("Security/Transport Error: " + e.getMessage());
            return null;
    
        } catch (IOException e) {
            System.err.println("IO Exception: " + e.getMessage());
            return null;
        }
    }
}
