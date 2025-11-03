package com.gyojincompany.board;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/boards")
public class BoardController {
	
	@Autowired
	private BoardRepository boardRepository;
	
	@PostMapping
    public Board create(@RequestBody Board board) {
        return boardRepository.save(board);
    }

    @GetMapping
    public List<Board> list() {
    	System.out.println("list 호출!");
        return boardRepository.findAll();
    }

}
