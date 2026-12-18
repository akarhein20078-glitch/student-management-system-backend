package org.demo.studentmanagementsystem.repos;

import org.demo.studentmanagementsystem.models.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Students,Long> {
    
}
