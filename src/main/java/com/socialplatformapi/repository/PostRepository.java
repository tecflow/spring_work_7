package com.socialplatformapi.repository;

import com.socialplatformapi.model.Post;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findAllBy(Pageable pageable);
    List<Post> findAllByPosterUsername(String username, Pageable pageable);

    @Modifying
    @Transactional
    @Query("DELETE FROM Post p WHERE p.poster.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);

}

