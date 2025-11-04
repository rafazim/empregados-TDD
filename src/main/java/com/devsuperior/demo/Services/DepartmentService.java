package com.devsuperior.demo.Services;

import com.devsuperior.demo.dto.DepartmentDTO;
import com.devsuperior.demo.resources.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository repository;

    public List<DepartmentDTO> findAll() {
        List<DepartmentDTO> list = repository.findAll(Sort.by("name")).stream().map(DepartmentDTO::new).toList();
        return list;
    }
}
