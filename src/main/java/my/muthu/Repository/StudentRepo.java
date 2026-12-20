package my.muthu.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import my.muthu.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer>{
List<Student> findByGenter(String name);
@Query(nativeQuery=true, 
value="SELECT * FROM Student WHERE Genter=:Genter AND Technology=:Technology")
List<Student> findByGenterAndTechnology(@Param("Genter") String genter,
		@Param("Technology") String technology);
}
