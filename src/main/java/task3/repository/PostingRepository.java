package task3.repository;

import task3.repository.entity.Posting;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface PostingRepository extends JpaRepository<Posting, String>, JpaSpecificationExecutor<Posting> {
}