package com.example.Complain.Management.repository;

import com.example.Complain.Management.enitity.ComplainManager;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplainManagerRepo extends JpaRepository<ComplainManager, Long> {
}
