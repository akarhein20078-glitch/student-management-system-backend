package org.demo.studentmanagementsystem.repos;

import org.demo.studentmanagementsystem.models.Classes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassRepo extends JpaRepository<Classes, Long> {

}
