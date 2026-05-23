package com.youssef.schedman;
import java.security.MessageDigest;
import java.util.*;

public class ChangeDetecor {
    
    private String lastHash = "";

    public boolean hasChanged(List<List<Object>> rows) throws Exception{
        String content = rows.stream()
        .flatMap(List::stream)
        .map(Object::toString)
        .reduce("", String::concat);

        String hash = sha256(content);
        if (!hash.equals(lastHash)){
            lastHash = hash;
            return true;
        }
        return false;


    }

    private String sha256(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] bytes = md.digest(input.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) sb.append(String.format("%02x", b));
        return sb.toString();
    }
}
