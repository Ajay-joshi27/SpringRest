package com.ajay.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ajay.Entity.UserTable;
@Repository
public interface Userrepo extends JpaRepository<UserTable, Integer> {

}
