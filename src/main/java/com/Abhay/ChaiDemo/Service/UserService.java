package com.Abhay.ChaiDemo.Service;

import com.Abhay.ChaiDemo.Entity.User;
import com.Abhay.ChaiDemo.Exception.UserNotFoundException;
import com.Abhay.ChaiDemo.Module.CreateUserDto;
import com.Abhay.ChaiDemo.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
UserRepo repo;
    public CreateUserDto getUserById(Long id) {
      User user= repo.findById(id).
              orElseThrow(()-> new UserNotFoundException("No user found with id: "+id));

      return new CreateUserDto(user.getUserId(),user.getName(),user.getEmail(), user.getPassword());
    }

    public List<CreateUserDto> getAllUsers() {
        return repo.findAll()
                    .stream()
                     .map(user -> new CreateUserDto(
                        user.getUserId(),
                        user.getName(),
                        user.getEmail(),
                             user.getPassword()
                                     ))
                                         .toList();
    }


    public CreateUserDto saveUser(CreateUserDto dto) {
        User user=new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        User savedUser= repo.save(user);

        return new CreateUserDto(
            savedUser.getUserId(),
                savedUser.getName(),
            savedUser.getEmail(),
                savedUser.getPassword()

        );
    }

    public CreateUserDto updateUser(CreateUserDto user, Long id) {
        User existingUser=repo.findById(id).orElse(null);
        if(existingUser!=null){
            existingUser.setName(user.getName());
            existingUser.setEmail(user.getEmail());
            User updatedUser=repo.save(existingUser);

            return new CreateUserDto(updatedUser.getUserId(), updatedUser.getName(),updatedUser.getEmail(), updatedUser.getPassword());
        }

        else return null;
    }

    public void deleteUserById(Long id) {
        repo.deleteById(id);

    }

    public List<CreateUserDto> getUsersPaginated(int page, int pageSize, String direction, String sortBy) {
        Sort sort;
        sort=direction.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():
                Sort.by(sortBy).descending();
        Pageable pageable=PageRequest.of(page,pageSize,sort);
        Page<User> usersPage=repo.findAll(pageable);
        List<CreateUserDto> createUserDtoList =new ArrayList<>();


        usersPage.forEach(user-> createUserDtoList.add(new CreateUserDto(user.getUserId(),user.getName(),user.getEmail(), user.getPassword())));
        return createUserDtoList;
    }
}
