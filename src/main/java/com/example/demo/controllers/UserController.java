package com.example.demo.controllers;

import com.example.demo.models.UserModel;
import com.example.demo.services.UserServices;
import org.apache.catalina.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("user")
public class UserController {

    ArrayList<UserModel> users = new ArrayList<>();


    @GetMapping
    public ResponseEntity<ArrayList<UserModel>> getUsers() {
        return ResponseEntity.status(200).body(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserModel> getUser(@PathVariable String id){
        for (UserModel user : users) {
            if (user.getId().equals(id)) {
                return ResponseEntity.status(200).body(user);
            }
        }
                return ResponseEntity.status(404).build();
    }

    @PostMapping()
    public ResponseEntity<UserModel> crearUsuario(@RequestBody UserModel usuario){

        this.users.add(usuario);
        return ResponseEntity.ok(usuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserModel> modificarUsuario(@PathVariable String id, @RequestBody UserModel usuario){
        for (UserModel user : users) {
            if (user.getId().equals(id)) {
                user = usuario;
                return ResponseEntity.status(200).body(user);
            }
        }
        return ResponseEntity.status(404).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarUsuario(@PathVariable String id){
        for (UserModel user : users) {
            if (user.getId().equals(id)) {
                users.remove(user);
                return ResponseEntity.status(200).body("Eliminado");
            }
        }
        return ResponseEntity.status(404).build();
    }

}
