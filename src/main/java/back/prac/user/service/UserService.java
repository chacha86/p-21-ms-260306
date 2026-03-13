package back.prac.user.service;

import back.prac.DataNotFoundException;
import back.prac.user.dto.UserCreateDto;
import back.prac.user.entity.SiteUser;
import back.prac.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public SiteUser create(UserCreateDto userCreateDto) {
        if (!userCreateDto.password1().equals(userCreateDto.password2())) {
            return null;
        }
        SiteUser user = new SiteUser();
        user.setUsername(userCreateDto.username());
        user.setEmail(userCreateDto.email());
        user.setPassword(passwordEncoder.encode(userCreateDto.password1()));

        this.userRepository.save(user);
        return user;
    }

    public SiteUser getUser(String username) {
        Optional<SiteUser> siteUser = this.userRepository.findByUsername(username);
        if (siteUser.isPresent()) {
            return siteUser.get();
        } else {
            throw new DataNotFoundException("siteuser not found");
        }
    }

    public void deleteUser(String username) {
        Optional<SiteUser> siteUser = this.userRepository.findByUsername(username);
        siteUser.ifPresent(this.userRepository::delete);
    }
}
