package com.akraftzenk.springboard.repository;

import com.akraftzenk.springboard.model.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {
    Board findBoardById(long id);
}
