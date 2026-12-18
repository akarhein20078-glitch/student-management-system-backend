package org.demo.studentmanagementsystem.repos;

import org.demo.studentmanagementsystem.models.Teachers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepo extends JpaRepository<Teachers, Long> {

}
