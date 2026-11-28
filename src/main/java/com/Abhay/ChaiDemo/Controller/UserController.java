package com.Abhay.ChaiDemo.Controller;

import com.Abhay.ChaiDemo.Module.CreateUserDto;
import com.Abhay.ChaiDemo.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class UserController {

    @Autowired
    UserService service;

    @GetMapping("/users/{id}")
   public ResponseEntity<CreateUserDto> getUserById(@PathVariable Long id){
    return new ResponseEntity<>(service.getUserById(id), HttpStatus.OK);
    }

   @GetMapping("/users")
    public ResponseEntity<List<CreateUserDto>> getAllUsers(){
        return new ResponseEntity<>(service.getAllUsers(), HttpStatus.OK);
    }

    @GetMapping("/users/paginated")
    public ResponseEntity<List<CreateUserDto>> getUsersPaginated(@RequestParam int page,
                                                                 @RequestParam int pageSize,
                                                                 @RequestParam (defaultValue = "asc") String direction,
                                                                 @RequestParam String sortBy){
        return new ResponseEntity<>(service.getUsersPaginated(page,pageSize,direction,sortBy),HttpStatus.OK);
    }


//    @PostMapping("/users")
//    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto createUserDto) {
//
//        UserDto savedUser = service.saveUser(createUserDto);
//
//        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
//    }

    @PutMapping("/users/{id}")
    public ResponseEntity<?> updateUser(@RequestBody CreateUserDto user, @PathVariable Long id){
CreateUserDto updatedUser=null;
updatedUser=service.updateUser(user,id);
if(updatedUser!=null)
        return new ResponseEntity<>("Updated",HttpStatus.OK);
else return new ResponseEntity<>("Not updated",HttpStatus.NOT_MODIFIED);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUserById(@PathVariable Long id){
        CreateUserDto user=service.getUserById(id);
        if(user!=null){
            service.deleteUserById(id);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
        }else
            return new ResponseEntity<>("Not found",HttpStatus.NOT_FOUND);
    }
}
