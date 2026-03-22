package com.local.database.db_explorer.service;

import com.local.database.db_explorer.dto.UserDTO;
import com.local.database.db_explorer.model.entity.Profile;
import com.local.database.db_explorer.model.entity.User;
import com.local.database.db_explorer.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public UserDTO getUserWithProfile(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        Profile profile = user.getProfile();
        if (profile != null) {
            dto.setProfileId(profile.getId());
            dto.setProfileFirstName(profile.getFirstName());
            dto.setProfileLastName(profile.getLastName());
        }
        return dto;
    }

    public String deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
        return "success";
    }
}
