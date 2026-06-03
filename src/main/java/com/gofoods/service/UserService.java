package com.gofoods.service;

import com.gofoods.model.User;
import com.gofoods.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public Optional<User> getById(String id) {
        return userRepository.findById(id);
    }

    public User create(User user) {
        return userRepository.save(user);
    }

    public User update(String id, User userDetails) {
        return userRepository.findById(id).map(user -> {
            user.setName(userDetails.getName());
            if (userDetails.getDisplayName() != null) {
                user.setDisplayName(userDetails.getDisplayName());
            }
            if (userDetails.getAvatarFileId() != null) {
                user.setAvatarFileId(userDetails.getAvatarFileId());
            }
            if (userDetails.getBio() != null) {
                user.setBio(userDetails.getBio());
            }
            if (userDetails.getPhone() != null) {
                user.setPhone(userDetails.getPhone());
            }
            if (userDetails.getEmail() != null) {
                user.setEmail(userDetails.getEmail());
            }
            if (userDetails.getPasswordHash() != null) {
                user.setPasswordHash(userDetails.getPasswordHash());
            }
            
            if (userDetails.getLocation() != null) {
                user.setPlaceName(userDetails.getLocation().getPlaceName());
                if (userDetails.getLocation().getLat() != null && userDetails.getLocation().getLng() != null) {
                    org.locationtech.jts.geom.GeometryFactory geometryFactory = new org.locationtech.jts.geom.GeometryFactory(new org.locationtech.jts.geom.PrecisionModel(), 4326);
                    user.setLocationGeometry(geometryFactory.createPoint(new org.locationtech.jts.geom.Coordinate(userDetails.getLocation().getLng(), userDetails.getLocation().getLat())));
                }
            }

            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("User not found with id " + id));
    }

    public void delete(String id) {
        userRepository.deleteById(id);
    }
}
