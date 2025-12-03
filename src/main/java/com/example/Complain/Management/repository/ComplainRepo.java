package com.example.Complain.Management.repository;

import com.example.Complain.Management.enitity.Complain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplainRepo extends JpaRepository<Complain, Long> {

}
