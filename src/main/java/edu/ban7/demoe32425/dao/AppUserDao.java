package edu.ban7.demoe32425.dao;

import edu.ban7.demoe32425.model.AppUser;
import edu.ban7.demoe32425.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppUserDao extends JpaRepository<AppUser,Integer> {



}
