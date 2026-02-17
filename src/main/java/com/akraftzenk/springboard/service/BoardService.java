package com.akraftzenk.springboard.service;

import com.akraftzenk.springboard.dto.request.BoardRequest;
import com.akraftzenk.springboard.model.Board;
import com.akraftzenk.springboard.repository.BoardRepository;
import org.springframework.stereotype.Service;

@Service
public class BoardService {
    private BoardRepository boardRepository;

    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    public Board createBoard(BoardRequest boardRequest) {
        Board board = new Board();
        board.setName(boardRequest.getName());

        return boardRepository.save(board);
    }
}
