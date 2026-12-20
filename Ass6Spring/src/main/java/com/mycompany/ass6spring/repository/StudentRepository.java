// Name: Sabah Fadous
// ID: 220222361

package com.mycompany.ass6spring.repository;

import com.mycompany.ass6spring.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository
        extends JpaRepository<Student, Integer> {

}