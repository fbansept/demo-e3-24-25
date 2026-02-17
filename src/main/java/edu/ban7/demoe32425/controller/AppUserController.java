package edu.ban7.demoe32425.controller;

import edu.ban7.demoe32425.dao.AppUserDao;
import edu.ban7.demoe32425.model.AppUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@CrossOrigin
public class AppUserController {

    @Autowired
    private AppUserDao appUserDao;

    @GetMapping("/user/list")
    public List<AppUser> getAll() {

        return appUserDao.findAll();

    }

    @GetMapping("/user/{id}")
    public ResponseEntity<AppUser> get(@PathVariable int id) {

        Optional<AppUser> optionalAppUser = appUserDao.findById(id);

        if(optionalAppUser.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(optionalAppUser.get(), HttpStatus.OK);
    }

    @PostMapping("/user")
    public ResponseEntity<AppUser> save(@RequestBody AppUser newAppUser) {
        appUserDao.save(newAppUser);
        return new ResponseEntity<>(newAppUser, HttpStatus.CREATED);
    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable int id) {

        Optional<AppUser> optionalAppUser = appUserDao.findById(id);

        if(optionalAppUser.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        appUserDao.deleteById(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

    @PutMapping("/user/{id}")
    public ResponseEntity<AppUser> update(
            @PathVariable int id,
            @RequestBody AppUser modifiedAppUser) {

        modifiedAppUser.setId(id);

        Optional<AppUser> optionalAppUser = appUserDao.findById(id);

        if(optionalAppUser.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        appUserDao.save(modifiedAppUser);

        return new ResponseEntity<>(modifiedAppUser, HttpStatus.OK);

    }


}
