package com.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;

@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins = "*")
public class StudentController {

    private final String TOKEN = "90934875|-31949258536806446|90959624";
    private final String DB = "STUDENT_DB";
    private final String REL = "STUDENT";
    private final String JPDB_URL_IML = "https://api.login2explore.com:5577/api/iml";
    private final String JPDB_URL_IRL = "https://api.login2explore.com:5577/api/irl";

    @PostMapping("/add")
    public Object add(@RequestBody HashMap<String, Object> data) {
        return callJPDB(data, "PUT");
    }

    @PutMapping("/update")
    public Object update(@RequestBody HashMap<String, Object> data) {
        return callJPDB(data, "UPDATE");
    }

    @DeleteMapping("/delete")
    public Object delete(@RequestBody HashMap<String, Object> data) {
        return callJPDB(data, "DELETE");
    }

    @GetMapping("/all")
    public Object getAll() {
        return callJPDB(null, "GET_ALL");
    }

    private Object callJPDB(HashMap<String, Object> body, String cmd) {
        HashMap<String, Object> req = new HashMap<>();
        req.put("token", TOKEN);
        req.put("dbName", DB);
        req.put("rel", REL);
        req.put("cmd", cmd);

        if (body != null) req.put("record", body);

        RestTemplate template = new RestTemplate();
        return template.postForObject(cmd.equals("GET_ALL") ? JPDB_URL_IRL : JPDB_URL_IML, req, Object.class);
    }
}
