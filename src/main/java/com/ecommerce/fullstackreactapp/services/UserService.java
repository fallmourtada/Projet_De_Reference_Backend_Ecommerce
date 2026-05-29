package com.ecommerce.fullstackreactapp.services;

import com.ecommerce.fullstackreactapp.dto.SaveUserDTO;
import com.ecommerce.fullstackreactapp.dto.UpdateUserDTO;
import com.ecommerce.fullstackreactapp.dto.UserDTO;
import com.ecommerce.fullstackreactapp.entites.User;

import java.util.List;

public interface UserService {

   UserDTO getUserById(Long id);

   UserDTO saveUser(SaveUserDTO saveUserDTO);

   List<UserDTO> getUsers();

   void  deleteUser(Long id);

   UserDTO updateUser(Long userId, UpdateUserDTO updateUserDTO);
}
