package com.ecommerce.user.service;

import com.ecommerce.user.dto.AddressDTO;
import com.ecommerce.user.dto.UserRequest;
import com.ecommerce.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import com.ecommerce.user.model.Address;
import com.ecommerce.user.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ecommerce.user.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    //  private List<model.User> userList = new ArrayList<>();
    private Long nextId = 1L;
    @Autowired
    private UserRepository userRepository;

    public List<UserResponse> fetchAllUsers() {
        //  List<model.User> userList = userRepository.findAll();
        return userRepository.findAll()
                .stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    private UserResponse mapToUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setUserRole(user.getUserRole());

        if (user.getAddress() != null) {
            AddressDTO add = new AddressDTO();
            add.setCity(user.getAddress().getCity());
            add.setCountry(user.getAddress().getCountry());
            add.setState(user.getAddress().getState());
            add.setStreet(user.getAddress().getStreet());
            add.setZipcode(user.getAddress().getZipcode());
            response.setAddressDTO(add);
        }
        return response;
    }

    public void addUser(UserRequest userRequest) {
        //user.setId(nextId++);
        User user = new User();
        updateUserFromRequest(userRequest, user);
        userRepository.save(user);
        //return userList;
    }

    public User updateUserFromRequest(UserRequest userRequest, User user) {
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        if (userRequest.getAddress() != null) {
            Address address = new Address();
            address.setCity(userRequest.getAddress().getCity());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setState(userRequest.getAddress().getState());
            address.setStreet(userRequest.getAddress().getStreet());
            address.setZipcode(userRequest.getAddress().getZipcode());
            user.setAddress(address);
        }
        return user;
    }

    public Optional<UserResponse> fetchUsers(Long id) {
       /* for (model.User user : userList) {
            if (user.getId().equals(id)) {
                return user;
            }
        }*/
        //return userList.stream().filter(user -> user.getId().equals(id)).findFirst();
        return userRepository.findById(id).map(this::mapToUserResponse);
    }

    public boolean updateUser(UserRequest userRequest, Long id) {
        /*return userList.stream().filter(u -> u.getId().equals(id)).findFirst()
                .map(existingUser -> {
                    existingUser.setFirstName(user.getFirstName());
                    existingUser.setLastName(user.getLastName());
                    return true;
                }).orElse(false);
    }*/
        return userRepository.findById(id)
                .map(existingUser -> {
                    /*existingUser.setFirstName(user.getFirstName());
                    existingUser.setLastName(user.getLastName());*/
                    updateUserFromRequest(userRequest,existingUser);
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);

    }
}
