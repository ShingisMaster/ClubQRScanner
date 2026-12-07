package com.example.ClubQRScanner.service;

import com.example.ClubQRScanner.dto.user.CreateUserRequest;
import com.example.ClubQRScanner.dto.user.PatchUserRequest;
import com.example.ClubQRScanner.dto.user.UpdateUserRequest;
import com.example.ClubQRScanner.dto.user.UserResponse;
import com.example.ClubQRScanner.entity.User;
import com.example.ClubQRScanner.exception.UserNotFoundException;
import com.example.ClubQRScanner.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    private UserResponse mapToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getLastName(),
                user.getFirstName(),
                user.getMiddleName()
        );
    }

    public UserService(UserRepository userRepository) {

        this.userRepository = userRepository;
    }


    @Transactional(readOnly = true)
    public Optional<UserResponse> findUserById(Long id) {
        return userRepository.findById(id).map(this::mapToResponse);
    }


    @Transactional(readOnly = true)
    public List<UserResponse> findAllUsers(){
        return userRepository.findAll().stream().map(this::mapToResponse).toList();
    }



    @Transactional
    public UserResponse createNewUser(CreateUserRequest request){

        User user =  userRepository.save(new User(request.lastName(), request.firstName(), request.middleName()));
        return  mapToResponse(user);
    }

    @Transactional
    public UserResponse updateUser (Long id, UpdateUserRequest request){
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            User usr = user.get();
            usr.setLastName(request.lastName());
            usr.setFirstName(request.firstName());
            usr.setMiddleName(request.middleName());
            return mapToResponse(usr);
        }
        else {
            throw new UserNotFoundException("Пользователь с ID " + id + " не найден");
        }

    }


    @Transactional
    public void deleteUser(Long id) {

        Optional<User> userOptional = userRepository.findById(id);

        if (userOptional.isPresent()) {

            userRepository.delete(userOptional.get());

        } else {
            throw new UserNotFoundException("Пользователь с ID " + id + " не найден");
             }
    }


    @Transactional
    public UserResponse patchUser(Long id, PatchUserRequest request) {
        Optional<User> userOptional = userRepository.findById(id);

        if (userOptional.isEmpty()) {
            throw new UserNotFoundException("Пользователь с ID " + id + " не найден");
        }

        User user = userOptional.get();

        if (request.lastName() != null) {
            user.setLastName(request.lastName());
        }

        if (request.firstName() != null) {
            user.setFirstName(request.firstName());
        }

        if (request.middleName() != null) {
            user.setMiddleName(request.middleName());
        }

        return mapToResponse(user);
    }

}
