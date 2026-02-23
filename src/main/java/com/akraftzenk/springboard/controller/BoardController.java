package com.akraftzenk.springboard.controller;

import com.akraftzenk.springboard.dto.request.BoardRequest;
import com.akraftzenk.springboard.dto.request.UpdateBoardRequest;
import com.akraftzenk.springboard.model.Board;
import com.akraftzenk.springboard.service.BoardService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/board")
public class BoardController {
    private final BoardService boardService;

    @GetMapping(value = "/{boardId}")
    public ResponseEntity<Board> getBoard(@PathVariable long boardId) {
        Board board = boardService.findBoard(boardId);

        if (board == null) {
            return ResponseEntity.notFound().build();
        }

        // TODO: Authenticate the user, validate that they own the board.

        // return this boards data
        return ResponseEntity.ok(board);
    }

    @PutMapping(value = "/{boardId}")
    public ResponseEntity<Board> updateBoard(@PathVariable long boardId,
                                             @Valid @RequestBody UpdateBoardRequest request) {

        // TODO: Authenticate the user, validate that they own the board;

        Board updated = boardService.updateBoard(boardId, request);
        return ResponseEntity.ok(updated);
    }

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @PostMapping
    public ResponseEntity<Board> createBoard(@Valid @RequestBody BoardRequest request) {
        Board created = boardService.createBoard(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping(value = "/{boardId}")
    public ResponseEntity<Void> deleteBoard(@PathVariable long boardId) {
        boardService.deleteBoard(boardId);
        return ResponseEntity.noContent().build();
    }
}
