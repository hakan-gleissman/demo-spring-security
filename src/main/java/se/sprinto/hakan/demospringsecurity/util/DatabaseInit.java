package se.sprinto.hakan.demospringsecurity.util;

import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import se.sprinto.hakan.demospringsecurity.model.AppUser;
import se.sprinto.hakan.demospringsecurity.repository.AppUserRepository;

@Component
public class DatabaseInit {
    private PasswordEncoder passwordEncoder;
    private AppUserRepository appUserRepository;

    public DatabaseInit(PasswordEncoder passwordEncoder, AppUserRepository appUserRepository) {
        this.passwordEncoder = passwordEncoder;
        this.appUserRepository = appUserRepository;
    }

    @PostConstruct
    public void createUser() {
        AppUser appUser = new AppUser();
        appUser.setUsername("hakan");
        appUser.setRole("USER");
        appUser.setPassword(passwordEncoder.encode("password"));
        appUserRepository.save(appUser);

    }
}
