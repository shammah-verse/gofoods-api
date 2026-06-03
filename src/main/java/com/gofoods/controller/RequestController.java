package com.gofoods.controller;

import com.gofoods.model.Request;
import com.gofoods.service.RequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/requests")
@RequiredArgsConstructor
public class RequestController {

    private final RequestService requestService;

    @GetMapping
    public List<Request> getAll(@RequestParam(required = false) String requesterId) {
        if (requesterId != null) {
            return requestService.getByRequesterId(requesterId);
        }
        return requestService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Request> getById(@PathVariable String id) {
        return requestService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Request create(@RequestBody Request request) {
        return requestService.create(request);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Request> update(@PathVariable String id, @RequestBody Request requestDetails) {
        try {
            return ResponseEntity.ok(requestService.update(id, requestDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        requestService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
