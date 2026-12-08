package com.sandwich.helper.controller;

import com.sandwich.helper.models.categories.Categories;
import com.sandwich.helper.models.categories.Category;
import com.sandwich.helper.models.requests.Request;
import com.sandwich.helper.models.requests.RequestRepository;
import com.sandwich.helper.models.requests.RequestsStatus;
import com.sandwich.helper.models.users.UserDao;
import com.sandwich.helper.models.volunteers.VolunteerRepository;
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

    @Autowired
    private VolunteerRepository volunteerRepository;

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

    @GetMapping("/requests/get-status/{id}")
    public String getRequestStatus(@PathVariable long request_id) {
        return requestRepository.getRequestStatus(request_id);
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

    @PutMapping("/requests/response-accept")
    public ResponseEntity<String> volunteerResponseAccept(@RequestParam Long volunteer_id,
                                                    @RequestParam Long request_id) {
        if(volunteerRepository.getVolunteer(volunteer_id) == null) {
            return new ResponseEntity<>("Вы не являетесь волонтёром!", HttpStatus.BAD_REQUEST);
        }
        if(!volunteerRepository.checkAvailableById(volunteer_id)) {
            return new ResponseEntity<>("Выполните предыдущее задание!", HttpStatus.BAD_REQUEST);
        }
        requestRepository.setVolunteer(volunteer_id, request_id);
        updateRequestStatus(request_id, RequestsStatus.IN_PROGRESS.toString());
        volunteerRepository.setAvailable(volunteer_id, false);
        return new ResponseEntity<>("Вы успешно взяли задание!", HttpStatus.OK);
    }

    @PutMapping("/requests/response-abort")
    public ResponseEntity<String> volunteerResponseAbort(@RequestParam Long volunteer_id,
                                                         @RequestParam Long request_id) {
        if(volunteerRepository.getVolunteer(volunteer_id) == null) {
            return new ResponseEntity<>("Вы не являетесь волонтёром!", HttpStatus.BAD_REQUEST);
        }
        updateRequestStatus(request_id, RequestsStatus.OPEN.toString());
        volunteerRepository.setAvailable(volunteer_id, true);
        return new ResponseEntity<>("Вы отменили задачу", HttpStatus.OK);
    }

    @PutMapping("/requests/response-complete")
    public ResponseEntity<String> responseComplete(@RequestParam Long volunteer_id,
                                                   @RequestParam Long request_id) {
        if(volunteerRepository.getVolunteer(volunteer_id) == null) {
            return new ResponseEntity<>("Вы не являетесь волонтёром!", HttpStatus.BAD_REQUEST);
        }
        updateRequestStatus(request_id, RequestsStatus.COMPLETED.toString());
        volunteerRepository.setAvailable(volunteer_id, true);
        volunteerRepository.addCompletedTask(volunteer_id);
        return new ResponseEntity<>("Вы успешно выполнили задачу!", HttpStatus.OK);
    }
}
