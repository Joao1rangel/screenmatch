package br.com.alura.screenmatch;

import br.com.alura.screenmatch.model.DadosEpisodiio;
import br.com.alura.screenmatch.model.DadosSerie;
import br.com.alura.screenmatch.model.DadosTemporada;
import br.com.alura.screenmatch.service.ConsumoApi;
import br.com.alura.screenmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var consumoApi = new ConsumoApi();
		var json = consumoApi.obterDados("https://www.omdbapi.com/?t=Gilmore+Girls&apikey=2ad37036");
		System.out.println(json);
		//json = consumoApi.obterDados("");
		//System.out.println(json);
		ConverteDados conversor = new ConverteDados();
		DadosSerie dadoserie = conversor.obterDados(json, DadosSerie.class);
		System.out.println(dadoserie);
		json = consumoApi.obterDados("https://www.omdbapi.com/?t=Gilmore+Girls&season=1&episode=2&apikey=2ad37036");
		DadosEpisodiio dadosepisodio = conversor.obterDados(json, DadosEpisodiio.class);
		System.out.println(dadosepisodio);

		List<DadosTemporada> temporadas = new ArrayList<>();

		for (int i = 1;
			 i<=dadoserie.totalTemporadas();
			 i++) {
			json = consumoApi.obterDados("https://www.omdbapi.com/?t=Gilmore+Girls&season=" + i + "&apikey=2ad37036");
			DadosTemporada dadosTemporada = conversor.obterDados(json, DadosTemporada.class);
			temporadas.add(dadosTemporada);

		}
		temporadas.forEach(System.out::println);

	}
}
