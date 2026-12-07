package br.com.isaacpatrocinio.dslist.controllers;

import br.com.isaacpatrocinio.dslist.dto.GameListDTO;
import br.com.isaacpatrocinio.dslist.dto.GameMinDTO;
import br.com.isaacpatrocinio.dslist.dto.ReplacementDTO;
import br.com.isaacpatrocinio.dslist.services.GameListService;
import br.com.isaacpatrocinio.dslist.services.GameService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/lists")
public class GameListController {

	private final GameListService gameListService;
	private final GameService gameService;

	public GameListController(GameListService gameListService, GameService gameService) {
		this.gameListService = gameListService;
		this.gameService = gameService;
	}

	@GetMapping
	public List<GameListDTO> findAll() {
		return gameListService.findAll();
	}

	@GetMapping("/{listId}/games")
	public List<GameMinDTO> findAllGamesByListId(@PathVariable Long listId) {
		return gameService.findAllGamesByListId(listId);
	}
	
	@PostMapping("/{listId}/move")
	public void moveGameOnList(@PathVariable Long listId, @RequestBody ReplacementDTO dto) {
		gameListService.moveGame(listId, dto.sourceIndex(), dto.destinationIndex());
	}
}
