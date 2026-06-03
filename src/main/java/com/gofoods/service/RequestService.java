package com.gofoods.service;

import com.gofoods.model.Request;
import com.gofoods.repository.RequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RequestService {

    private final RequestRepository requestRepository;

    public List<Request> getAll() {
        return requestRepository.findAll();
    }

    public Optional<Request> getById(String id) {
        return requestRepository.findById(id);
    }

    public List<Request> getByRequesterId(String requesterId) {
        return requestRepository.findByRequesterId(requesterId);
    }

    public Request create(Request request) {
        return requestRepository.save(request);
    }

    public Request update(String id, Request requestDetails) {
        return requestRepository.findById(id).map(request -> {
            request.setRequesterId(requestDetails.getRequesterId());
            request.setFoodItemId(requestDetails.getFoodItemId());
            request.setStatus(requestDetails.getStatus());
            request.setMessage(requestDetails.getMessage());
            return requestRepository.save(request);
        }).orElseThrow(() -> new RuntimeException("Request not found with id " + id));
    }

    public void delete(String id) {
        requestRepository.deleteById(id);
    }
}
