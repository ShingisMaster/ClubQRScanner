package com.example.ClubQRScanner.service;

import com.example.ClubQRScanner.entity.QrCode;
import com.example.ClubQRScanner.entity.User;
import com.example.ClubQRScanner.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {

        this.userRepository = userRepository;
    }

    public Optional<User> findUserById(Long id){
        return userRepository.findById(id);
    }

    public List<User> findAllUsers(){
        return userRepository.findAll();
    }


    public User createNewUser(String lastName, String firstName, String middleName){

        return userRepository.save(new User(lastName, firstName, middleName));
    }

    @Transactional
    public void updateUser (Long id, String lastName, String firstName, String middleName){
        Optional<User> user = findUserById(id);
        if (user.isPresent()) {
            User usr = user.get();
            usr.setLastName(lastName);
            usr.setFirstName(firstName);
            usr.setMiddleName(middleName);
        }
        else {
            throw new RuntimeException("Ошибка обновления: пользователь не найден");

        }

    }


    @Transactional
    public void deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else {
            throw new RuntimeException("Ошибка удаления: пользователь не найден");
        }
    }

}
