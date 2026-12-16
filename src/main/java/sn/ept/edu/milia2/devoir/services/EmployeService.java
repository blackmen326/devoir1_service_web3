package sn.ept.edu.milia2.devoir.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.ept.edu.milia2.devoir.entities.Employe;
import sn.ept.edu.milia2.devoir.repository.EmployeRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeService {
    private final EmployeRepository employeRepository;


    public List<Employe> getAllEmployes() {
        return employeRepository.findAll();
    }
}
