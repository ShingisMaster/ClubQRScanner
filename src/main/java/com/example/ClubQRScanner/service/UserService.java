package com.example.ClubQRScanner.service;

import com.example.ClubQRScanner.dto.PatchUserRequest;
import com.example.ClubQRScanner.dto.UserResponse;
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

    public Optional<UserResponse> findUserById(Long id) {
        return userRepository.findById(id)
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getLastName(),
                        user.getFirstName(),
                        user.getMiddleName()
                ));
    }

    public List<UserResponse> findAllUsers(){
        return userRepository.findAll()
                .stream()
                .map (user -> new UserResponse(
                        user.getId(),
                        user.getLastName(),
                        user.getFirstName(),
                        user.getMiddleName()
                ))
                .toList();
    }


    public UserResponse createNewUser(String lastName, String firstName, String middleName){

        User user =  userRepository.save(new User(lastName, firstName, middleName));
        return new UserResponse(user.getId(), user.getLastName(), user.getFirstName(), user.getMiddleName());
    }

    @Transactional
    public UserResponse updateUser (Long id, String lastName, String firstName, String middleName){
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            User usr = user.get();
            usr.setLastName(lastName);
            usr.setFirstName(firstName);
            usr.setMiddleName(middleName);
            return new UserResponse(id, lastName, firstName, middleName);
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


    @Transactional
    public UserResponse patchUser(Long id, PatchUserRequest request) {
        Optional<User> userOptional = userRepository.findById(id);

        if (userOptional.isEmpty()) {
            throw new RuntimeException("Пользователь не найден");
        }

        User user = userOptional.get();

        if (request.lastName().isPresent()) {
            user.setLastName(request.lastName().get());
        }

        if (request.firstName().isPresent()) {
            user.setFirstName(request.firstName().get());
        }

        if (request.middleName().isPresent()) {
            user.setMiddleName(request.middleName().get());
        }

        return new UserResponse(
                user.getId(),
                user.getLastName(),
                user.getFirstName(),
                user.getMiddleName()
        );
    }

}
