package com.example.HostelManagementApp.Repository;

import com.example.HostelManagementApp.Model.Block;
import com.example.HostelManagementApp.Model.Wing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlockRepo extends JpaRepository<Block, Integer> {

}
