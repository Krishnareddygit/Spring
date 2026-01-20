package com.Employee.practice1.Repositories;

import com.Employee.practice1.Models.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post,Integer> {

    public List<Post> findAllByUserId(Integer userId);

//    @Query(value = "select * from post as p left join comments as c on p.id = c.post_id", nativeQuery = true)
    @Query("select p from Post p left join Comments c on p = c.post")
    public List<Post> getPostsAndComments(Integer userId);

//    @Query("select p from Post p left join (select com from Comments com limit :end offset :start) c on p = c.post where p.id = postId")
//    public Post getPaginatedComments(@Param("postId") Integer postId, @Param("start") Integer start, @Param("end") Integer end);

    @Query("select p from Post p order by size(p.comments) desc")
    public List<Post> getSortedPostswrtComments();
}
