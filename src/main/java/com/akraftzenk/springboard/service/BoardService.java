package com.akraftzenk.springboard.service;

import com.akraftzenk.springboard.dto.request.BoardRequest;
import com.akraftzenk.springboard.dto.request.UpdateBoardRequest;
import com.akraftzenk.springboard.model.Board;
import com.akraftzenk.springboard.repository.BoardRepository;
import org.springframework.stereotype.Service;

@Service
public class BoardService {
    private BoardRepository boardRepository;

    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    public Board findBoard(long boardId) {
        //return boardRepository.findById(boardId).orElseThrow(() -> new ResourceNotFoundException());
        return boardRepository.findBoardById(boardId);
    }

    public Board createBoard(BoardRequest boardRequest) {
        Board board = new Board();
        board.setName(boardRequest.getName());

        return boardRepository.save(board);
    }

    public Board updateBoard(long boardId, UpdateBoardRequest request) {
        Board board = findBoard(boardId);

        if (board == null) {
            return null;
        }

        if (request.getName() != null) board.setName(request.getName());

        return boardRepository.save(board);
    }

    public void deleteBoard(long boardId) {
        Board board = boardRepository.findBoardById(boardId);

        if (board == null) {
            return;
        }

        boardRepository.delete(board);
    }
}
