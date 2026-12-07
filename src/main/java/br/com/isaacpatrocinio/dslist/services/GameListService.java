package br.com.isaacpatrocinio.dslist.services;

import br.com.isaacpatrocinio.dslist.dto.DtoMapper;
import br.com.isaacpatrocinio.dslist.dto.GameListDTO;
import br.com.isaacpatrocinio.dslist.repositories.GameListRepository;
import br.com.isaacpatrocinio.dslist.repositories.GameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GameListService {

	private final GameListRepository gameListRepository;
	private final GameRepository gameRepository;

	public GameListService(GameListRepository gameListRepository, GameRepository gameRepository) {
		this.gameListRepository = gameListRepository;
		this.gameRepository = gameRepository;
	}
	
	@Transactional(readOnly = true)
	public List<GameListDTO> findAll() {
		var list = gameListRepository.findAll();
		return list
				.stream()
				.map(DtoMapper::gameListEntityToDTO)
				.toList();
	}
	
	@Transactional
	public void moveGame(Long listId, int sourceIndex, int destinationIndex) {
		var list = gameRepository.findAllByListId(listId);

		var targetGame = list.remove(sourceIndex);
		list.add(destinationIndex, targetGame);
		
		var min = Math.min(sourceIndex, destinationIndex);
		var max = Math.max(sourceIndex, destinationIndex);
		
		for(int i = min; i <= max; i++) {
			gameListRepository.moveGameOnList(listId, list.get(i).getId(), i);
		}
	}
}
