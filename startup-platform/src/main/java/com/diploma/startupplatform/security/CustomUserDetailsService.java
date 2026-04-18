package com.diploma.startupplatform.security;

import com.diploma.startupplatform.modules.user.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Spring Security uchun foydalanuvchi ma'lumotlarini yuklovchi servis.
 * Email yoki username bo'yicha foydalanuvchini topadi.
 *
 * <p>Alohida class sifatida ajratilgan - SecurityConfig bilan circular
 * dependency'ni oldini olish uchun.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmailOrUsername(username, username)
                .orElseThrow(() -> new UsernameNotFoundException("Foydalanuvchi topilmadi: " + username));
    }
}
