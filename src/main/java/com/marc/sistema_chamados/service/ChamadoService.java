package com.marc.sistema_chamados.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.marc.sistema_chamados.model.Chamado;
import com.marc.sistema_chamados.model.PrioridadeChamado;
import com.marc.sistema_chamados.model.StatusChamado;

@Service
public class ChamadoService {

	private List<Chamado> chamados = new ArrayList<>();
	private Long contadorId = 1L;

	public List<Chamado> listar() {
	    return chamados.stream()
	            .sorted((c1, c2) -> c2.getPrioridade().ordinal() - c1.getPrioridade().ordinal())
	            .toList();
		}


	public Chamado criar(Chamado chamado) {

		if (chamado.getTitulo() == null || chamado.getTitulo().isBlank()) {
			throw new IllegalArgumentException("Por favor insira um título");
		}

		if (chamado.getDescricao() == null || chamado.getDescricao().isBlank()) {
			throw new IllegalArgumentException("Por favor insira uma descrição");
		}

		chamado.setId(contadorId++);
		chamado.setStatus(StatusChamado.ABERTO);

		if (chamado.getPrioridade() == null) {
			chamado.setPrioridade(PrioridadeChamado.MEDIA);
		}

		chamados.add(chamado);
		return chamado;
	}

	public void fechar(Long id) {
	    for (Chamado c : chamados) {
	        if (c.getId().equals(id)) {
	            c.setStatus(StatusChamado.FECHADO);
	            return;
	        }
	    }
	}

}