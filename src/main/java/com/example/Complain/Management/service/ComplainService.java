package com.example.Complain.Management.service;

import com.example.Complain.Management.enitity.Complain;
import com.example.Complain.Management.repository.ComplainRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ComplainService {
    @Autowired
    private ComplainRepo complainRepo;
}
