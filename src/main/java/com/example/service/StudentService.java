package com.example.service;

import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class StudentService {

    private final String BASE_URL = "http://api.login2explore.com:5577/";
    private final String DB = "Student-DataBase";
    private final String REL = "STUDENT-TBL";
    private final String TOKEN = "90934875|-31949258536806446|90959624";

    private String callJPDB(String endpoint, String body) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        return client.send(request, HttpResponse.BodyHandlers.ofString()).body();
    }

    public String checkStudent(String rollNo) throws Exception {
        String json = "{\n" +
                "\"token\":\"" + TOKEN + "\",\n" +
                "\"dbName\":\"" + DB + "\",\n" +
                "\"rel\":\"" + REL + "\",\n" +
                "\"cmd\":\"GET_BY_KEY\",\n" +
                "\"key\":\"" + rollNo + "\"\n" +
                "}";

        return callJPDB("api/irl", json);
    }

    public String saveStudent(String data) throws Exception {
        String json = "{\n" +
                "\"token\":\"" + TOKEN + "\",\n" +
                "\"cmd\":\"PUT\",\n" +
                "\"dbName\":\"" + DB + "\",\n" +
                "\"rel\":\"" + REL + "\",\n" +
                "\"jsonStr\":" + data +
                "}";

        return callJPDB("api/iml", json);
    }

    public String updateStudent(String data) throws Exception {
        String json = "{\n" +
                "\"token\":\"" + TOKEN + "\",\n" +
                "\"cmd\":\"UPDATE\",\n" +
                "\"dbName\":\"" + DB + "\",\n" +
                "\"rel\":\"" + REL + "\",\n" +
                "\"jsonStr\":" + data +
                "}";

        return callJPDB("api/iml", json);
    }

    public String getAllStudents() throws Exception {
        String json = "{\n" +
                "\"token\":\"" + TOKEN + "\",\n" +
                "\"cmd\":\"GET_ALL\",\n" +
                "\"dbName\":\"" + DB + "\",\n" +
                "\"rel\":\"" + REL + "\"\n" +
                "}";

        return callJPDB("api/irl", json);
    }
}
