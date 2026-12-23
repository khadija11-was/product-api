package oi.hamadeni.productapi.service;

import oi.hamadeni.productapi.dao.UserRepository;
import oi.hamadeni.productapi.model.Utilisateur;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Utilisateur utilisateur= userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("utilisateur non trouve"));

        return User.builder()      //User implemente UserDetails
                .username(utilisateur.getEmail())
                .password(utilisateur.getPassword())
                .roles(utilisateur.getRole())  //ceci ajoute auto ROLE_
                .build();
    }
}
