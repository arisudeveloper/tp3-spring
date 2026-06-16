package br.edu.infnet.tp3.loader;

import br.edu.infnet.tp3.model.Instrutor;
import br.edu.infnet.tp3.model.Plano;
import br.edu.infnet.tp3.repository.InstrutorRepository;
import br.edu.infnet.tp3.repository.PlanoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final PlanoRepository planoRepository;
    private final InstrutorRepository instrutorRepository;

    public DataLoader(PlanoRepository planoRepository, InstrutorRepository instrutorRepository) {
        this.planoRepository = planoRepository;
        this.instrutorRepository = instrutorRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Plano planoBasico = new Plano("Básico", 50.00);
        Plano planoPremium = new Plano("Premium", 100.00);
        planoRepository.save(planoBasico);
        planoRepository.save(planoPremium);

        Instrutor instrutor1 = new Instrutor("Alice Silva", "CREF 122456-G/RJ");
        Instrutor instrutor2 = new Instrutor("Aline Ferreira", "CREF 654921-G/RJ");
        instrutorRepository.save(instrutor1);
        instrutorRepository.save(instrutor2);
    }
}