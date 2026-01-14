package com.pm.login_register.Service;


import com.pm.login_register.Repository.UserProfileRepository;
import com.pm.login_register.Repository.UserRepository;
import com.pm.login_register.dto.ProfileRequest;
import com.pm.login_register.dto.RegisterRequest;
import com.pm.login_register.entity.User;
import com.pm.login_register.entity.UserProfile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegisterService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserProfileRepository userProfileRepository;
    public RegisterService(UserRepository userRepository, PasswordEncoder passwordEncoder,UserProfileRepository userProfileRepository){
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.userProfileRepository =userProfileRepository;
    }

    public void register(RegisterRequest request){

        if(userRepository.existsByUsername(request.getUsername())){
            throw new RuntimeException("Username not exist!!!");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");

        UserProfile userProfile = new UserProfile();
        userProfile.setUser(user);
        userProfile.setEmail(request.getEmail());
        userProfile.setImage(request.getImage());
        userProfile.setFullname(request.getFullname());

        user.setProfile(userProfile);

        userRepository.save(user);

    }

    public UserProfile getProfile(Long id){
        UserProfile profile = userProfileRepository.findByUserId(id)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        UserProfile u = new UserProfile(
                profile.getUser().getId(),
                profile.getFullname(),
                profile.getImage(),
                profile.getEmail()
        );
        return u;
    }

    public UserProfile updateProfile(Long id , ProfileRequest request){
        UserProfile profile = userProfileRepository.findByUserId(id).orElseThrow(() -> new RuntimeException("Not found"));
        System.out.println(id + ":" + request.getEmail());
        profile.setFullname(request.getFullname());
        profile.setImage(request.getImage());
        profile.setEmail(request.getEmail());

        userProfileRepository.save(profile);

        return profile;
    }

}
