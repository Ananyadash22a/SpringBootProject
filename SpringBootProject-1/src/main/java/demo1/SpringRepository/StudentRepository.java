package demo1.SpringRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import demo1.pojo.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{
			
}
