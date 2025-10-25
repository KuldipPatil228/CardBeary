package com.example.springSecurityWithSwaggerImplimentation.service.serviceImpl;

import com.example.springSecurityWithSwaggerImplimentation.dto.requestDto.UserPageRequestDTO;
import com.example.springSecurityWithSwaggerImplimentation.entity.SellerProfile;
import com.example.springSecurityWithSwaggerImplimentation.entity.User;
import com.example.springSecurityWithSwaggerImplimentation.repo.SellerProfileRepository;
import com.example.springSecurityWithSwaggerImplimentation.repo.UserRepository;
import com.example.springSecurityWithSwaggerImplimentation.service.UserService;
import com.example.springSecurityWithSwaggerImplimentation.util.SortUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final SellerProfileRepository sellerProfileRepository;

    public UserServiceImpl(UserRepository userRepository, SellerProfileRepository sellerProfileRepository) {
        this.userRepository = userRepository;
        this.sellerProfileRepository = sellerProfileRepository;
    }

    @Override
    public Page<User> getAllUsers(UserPageRequestDTO userPageRequest) {

        // ✅ Correct Pageable with sorting
        Pageable pageable = PageRequest.of(
                userPageRequest.getPage(),
                userPageRequest.getSize(),
                SortUtil.getSort(
                        userPageRequest.getSortBy() != null ? userPageRequest.getSortBy() : "id",
                        userPageRequest.getDirection() != null ? userPageRequest.getDirection() : "asc"
                )
        );

        // ✅ Optional simple filtering by username
        if (userPageRequest.getByName() != null && !userPageRequest.getByName().isBlank()) {
            return userRepository.findByUsernameContainingIgnoreCase(
                    userPageRequest.getByName(),
                    pageable
            );
        }

        // ✅ Optional filtering by role
        if (userPageRequest.getByRole() != null && !userPageRequest.getByRole().isBlank()) {
            return userRepository.findByRole(
                    userPageRequest.getByRole(),
                    pageable
            );
        }

        // ✅ No filters → return all
        return userRepository.findAll(pageable);
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }


    public SellerProfile createSellerProfile(User user, SellerProfile profileData) {
        profileData.setUser(user);
        return sellerProfileRepository.save(profileData);
    }

    public Optional<SellerProfile> getSellerProfileByUserId(Long userId) {
        return Optional.ofNullable(sellerProfileRepository.findByUserId(userId));
    }
}
