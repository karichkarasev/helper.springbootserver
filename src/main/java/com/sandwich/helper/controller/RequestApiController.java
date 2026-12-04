package com.sandwich.helper.controller;

import com.sandwich.helper.models.categories.Category;
import com.sandwich.helper.models.requests.Request;
import com.sandwich.helper.models.requests.RequestRepository;
import com.sandwich.helper.models.users.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.time.Instant;
import java.util.List;

@RestController
public class RequestApiController {

    @Autowired
    private RequestRepository requestRepository;

    @PostMapping("/requests/save")
    public ResponseEntity<String> saveRequest(@RequestBody Request request) {
        if(request != null) {
            requestRepository.createNewRequest(
                    request.getClient_id(),
                    request.getCategory_id(),
                    request.getTitle(),
                    request.getDescription(),
                    request.getAddress(),
                    request.getLatitude(),
                    request.getLongitude(),
                    request.getEstimated_minutes(),
                    request.getStatus(),
                    request.getCreated_at()
            );
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/requests/get-all")
    public List<Request> getAllRequests() {
        return requestRepository.findAll();
    }

    @GetMapping("/requests/client/{client_id}")
    public List<Request> getClientRequests(@PathVariable long client_id) {
        return requestRepository.getRequestsById(client_id);
    }

    @DeleteMapping("/requests/delete/{id}")
    public ResponseEntity<Void> deleteRequestById(
            @PathVariable Long id) {

        if (!requestRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        requestRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/requests/edit/status/{id}")
    public ResponseEntity<Request> updateRequestStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        com.sandwich.helper.models.requests.Request request = requestRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Заявка не найдена"));

        request.setStatus(status);

        return ResponseEntity.ok(
                requestRepository.save(request)
        );
    }
}
