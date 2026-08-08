package com.bugsphere.bugsphere_backend.security;

import com.bugsphere.bugsphere_backend.entity.User;
import com.bugsphere.bugsphere_backend.enums.RoleType;
import com.bugsphere.bugsphere_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService
        implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final UserRepository userRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {

        System.out.println("===== GOOGLE LOGIN STARTED =====");

        OAuth2User oauthUser =
                new DefaultOAuth2UserService().loadUser(userRequest);

        System.out.println("Email: " + oauthUser.getAttribute("email"));
        System.out.println("Name : " + oauthUser.getAttribute("name"));

        try {

            String email = oauthUser.getAttribute("email");
            String name = oauthUser.getAttribute("name");
            String googleId = oauthUser.getAttribute("sub");
            String picture = oauthUser.getAttribute("picture");

            userRepository.findByEmail(email)
                    .orElseGet(() -> {

                        User user = User.builder()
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

                        System.out.println("Saving user...");
                        return userRepository.save(user);
                    });

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

        return oauthUser;
    }
}