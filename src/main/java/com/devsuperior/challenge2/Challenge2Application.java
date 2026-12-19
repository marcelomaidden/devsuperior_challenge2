package com.devsuperior.challenge2;

import com.devsuperior.challenge2.entities.Atividade;
import com.devsuperior.challenge2.entities.Bloco;
import com.devsuperior.challenge2.entities.Categoria;
import com.devsuperior.challenge2.entities.Participante;
import com.devsuperior.challenge2.repositories.AtividadeRepository;
import com.devsuperior.challenge2.repositories.BlocoRepository;
import com.devsuperior.challenge2.repositories.CategoriaRepository;
import com.devsuperior.challenge2.repositories.ParticipanteRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Set;
import java.util.TimeZone;

@SpringBootApplication
public class Challenge2Application implements CommandLineRunner {

	public static void main(String[] args) {
		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
		SpringApplication.run(Challenge2Application.class, args);
	}

	@Autowired
	AtividadeRepository atividadeRepository;

	@Autowired
    CategoriaRepository categoriaRepository;

	@Autowired
	ParticipanteRepository participanteRepository;

	@Autowired
    BlocoRepository blocoRepository;

	@Override
	@Transactional(readOnly = true)
	public void run(String... args) throws Exception {
		printAtividades();

		printCategorias();

		printParticipantes();
	}

	private void printCategorias() {
		System.out.println();
		System.out.println("=".repeat(100));
		System.out.println("Atividades por categoria");
		System.out.println("=".repeat(100));
		System.out.println();

		categoriaRepository.findAll().forEach(categoria -> {
			printCategoria(categoria);

			categoria.getAtividades().forEach(this::printAtividade);
		});
	}

	private void printAtividades() {
		System.out.println("=".repeat(100));
		System.out.println("Atividades");
		System.out.println("=".repeat(100));
		System.out.println();

		atividadeRepository.findAll().forEach(atividade -> {
			printAtividade(atividade);
			printBlocos(atividade);
			printCategoria(atividade.getCategoria());
			printParticipantes(atividade);
		});
	}

	private void printParticipantes() {
		System.out.println();
		System.out.println("=".repeat(100));
		System.out.println("Atividades por participante");
		System.out.println("=".repeat(100));
		System.out.println();

		participanteRepository.findAll().forEach(participante -> {
			printParticipante(participante);

			participante.getAtividades().forEach(this::printAtividade);
		});
	}

	private void printBlocos(Atividade atividade) {
		System.out.println("=".repeat(100));
		System.out.println("Blocos");
		System.out.println("Inicio | Fim");
		System.out.println("=".repeat(100));

		atividade.getBlocos().forEach(this::printBloco);

		System.out.println();
	}

	private void printBloco(Bloco bloco) {
		System.out.println(bloco.getInicio() + " | " + bloco.getFim());
	}

	private void printParticipantes(Atividade atividade) {
		Set<Participante> participantes = atividade.getParticipantes();

		System.out.println("=".repeat(100));
		System.out.println("Participantes");
		System.out.println("=".repeat(100));
		System.out.println("Nome | Email");

		for(Participante participante : participantes) {
			printParticipante(participante);
		}

		System.out.println();
	}

	private void printParticipante(Participante participante) {
		System.out.println(participante.getNome() + " | " + participante.getEmail());
	}

	private void printAtividade(Atividade atividade) {
		System.out.println("=".repeat(100));
		System.out.println("Atividade");
		System.out.println("=".repeat(100));
		System.out.println("Nome: " + atividade.getNome());
		System.out.println("Descrição: " + atividade.getDescricao());
		System.out.println("Preco: " + atividade.getPreco());
		System.out.println();
	}

	private void printCategoria(Categoria categoria) {
		System.out.println("=".repeat(100));
		System.out.println("Categoria");
		System.out.println("=".repeat(100));
		System.out.println("Descrição: " + categoria.getDescricao());
		System.out.println();
	}
}
