package com.ecommerce.fullstackreactapp.mapper;


import com.ecommerce.fullstackreactapp.dto.SaveUserDTO;
import com.ecommerce.fullstackreactapp.dto.UpdateUserDTO;
import com.ecommerce.fullstackreactapp.dto.UserDTO;
import com.ecommerce.fullstackreactapp.entites.User;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class UserMapper {

    public UserDTO fromEntity(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        userDTO.setEmail(user.getEmail());
        userDTO.setName(user.getName());
        return userDTO;
    }


    public User fromSaveUserDTO(SaveUserDTO saveUserDTO) {
        User user = new User();
        user.setUsername(saveUserDTO.getUsername());
        user.setEmail(saveUserDTO.getEmail());
        user.setName(saveUserDTO.getName());
        return user;
    }


    public  User partialUpdate(UpdateUserDTO updateUserDTO,User user) {
        user.setUsername(updateUserDTO.getUsername());
        user.setEmail(updateUserDTO.getEmail());
        user.setName(updateUserDTO.getName());
        return user;
    }
}
