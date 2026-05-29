package com.ecommerce.fullstackreactapp.services;

import com.ecommerce.fullstackreactapp.dto.SaveUserDTO;
import com.ecommerce.fullstackreactapp.dto.UpdateUserDTO;
import com.ecommerce.fullstackreactapp.dto.UserDTO;
import com.ecommerce.fullstackreactapp.entites.User;
import com.ecommerce.fullstackreactapp.exception.ResourceNotFoundException;
import com.ecommerce.fullstackreactapp.mapper.UserMapper;
import com.ecommerce.fullstackreactapp.repositories.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
@Transactional
@Slf4j
public class UserServiceImpl implements UserService{
    private UserMapper userMapper;
    private UserRepository userRepository;

    @Override
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        UserDTO userDTO = userMapper.fromEntity(user);

        return userDTO;
    }

    @Override
    public UserDTO saveUser(SaveUserDTO saveUserDTO) {

        User user = userMapper.fromSaveUserDTO(saveUserDTO);

        User user1 =  userRepository.save(user);

        UserDTO userDTO = userMapper.fromEntity(user1);

        return userDTO;
    }

    @Override
    public List<UserDTO> getUsers() {
        List<User> userList = userRepository.findAll();

        List<UserDTO>  userDTOList = userList.stream().map(userMapper::fromEntity)
                .collect(Collectors.toList());

        return userDTOList;
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        userRepository.delete(user);
        log.info("User Avec id: " + id + " a ete supprimer avec Success");

    }



    @Override
    public UserDTO updateUser(Long userId, UpdateUserDTO updateUserDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        User user1 = userMapper.partialUpdate(updateUserDTO, user);

        return userMapper.fromEntity(userRepository.save(user1));
    }
}
