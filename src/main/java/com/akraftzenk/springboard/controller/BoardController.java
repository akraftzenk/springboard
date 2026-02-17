package com.akraftzenk.springboard.controller;

import com.akraftzenk.springboard.dto.request.BoardRequest;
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
    public String index(@PathVariable String boardId) {
        return "board_view.html";
    }

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @PostMapping
    public ResponseEntity<Board> createBoard(@Valid @RequestBody BoardRequest request) {
        Board created = boardService.createBoard(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
