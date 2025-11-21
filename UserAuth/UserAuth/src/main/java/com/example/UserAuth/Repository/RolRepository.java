package com.example.UserAuth.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.UserAuth.Model.Rol;

@Repository
public interface RolRepository extends JpaRepository<Rol, Long> {

}