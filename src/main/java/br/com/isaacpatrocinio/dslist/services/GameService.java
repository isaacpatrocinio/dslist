package br.com.isaacpatrocinio.dslist.services;

import br.com.isaacpatrocinio.dslist.dto.DtoMapper;
import br.com.isaacpatrocinio.dslist.dto.GameDTO;
import br.com.isaacpatrocinio.dslist.dto.GameMinDTO;
import br.com.isaacpatrocinio.dslist.repositories.GameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GameService {

	private final GameRepository gameRepository;

	public GameService(GameRepository gameRepository) {
		this.gameRepository = gameRepository;
	}

	@Transactional(readOnly = true)
	public List<GameMinDTO> findAll() {
		var list = gameRepository.findAll();
		return list
				.stream()
				.map(DtoMapper::gameEntityToMinDTO)
				.toList();
	}

	@Transactional(readOnly = true)
	public GameDTO findById(Long id) {
		var optionalEntity = gameRepository.findById(id);
		var optionalDto = optionalEntity.stream().map(DtoMapper::gameEntityToDTO);
		return optionalDto
				.findFirst()
				.orElse(null);
	}

	public List<GameMinDTO> findAllGamesByListId(Long listId) {
		var gameProjectionList = gameRepository.findAllByListId(listId);
		return gameProjectionList
				.stream()
				.map(DtoMapper::gameMinProjectionToMinDTO)
				.toList();
	}
}
