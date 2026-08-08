package com.bugsphere.bugsphere_backend.security;

import com.bugsphere.bugsphere_backend.entity.User;
import com.bugsphere.bugsphere_backend.enums.RoleType;
import com.bugsphere.bugsphere_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CustomOidcUserService extends OidcUserService {

    private final UserRepository userRepository;

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) {

        OidcUser oidcUser = super.loadUser(userRequest);

        String email = oidcUser.getEmail();
        String name = oidcUser.getFullName();
        String googleId = oidcUser.getSubject();
        String picture = oidcUser.getPicture();

        System.out.println("===== GOOGLE LOGIN SUCCESS =====");
        System.out.println("Email : " + email);
        System.out.println("Name  : " + name);

        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null) {

            user = User.builder()
                    .name(name)
                    .email(email)
                    .password("$2a$10$VOEXlfSuhARrhdutF26OV.JArV8KvSxfTkA.fjQ1QxmBfAKTb4oY2")
                    .googleId(googleId)
                    .profileImage(picture)
                    .role(RoleType.DEVELOPER)
                    .active(true)
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();

            userRepository.save(user);

            System.out.println("New Google user saved successfully.");

        } else {

            user.setGoogleId(googleId);
            user.setProfileImage(picture);
            user.setUpdatedAt(LocalDateTime.now());

            userRepository.save(user);

            System.out.println("Existing user updated successfully.");
        }

        return oidcUser;
    }
}