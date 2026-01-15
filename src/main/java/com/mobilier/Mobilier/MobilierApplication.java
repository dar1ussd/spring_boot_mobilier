package com.mobilier.Mobilier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.List;
import java.util.Scanner;
import com.mobilier.Mobilier.repository.PiesaMobilierSpringDataRepository;
import jakarta.persistence.EntityNotFoundException;
import com.mobilier.Mobilier.entity.PiesaMobilier;

@SpringBootApplication
public class MobilierApplication implements CommandLineRunner {
	
	@Autowired
	PiesaMobilierSpringDataRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(MobilierApplication.class, args);
	}

	@Override
	public void run(String...args)throws Exception {
		//~~~~~~~~~~~~~~~~~~~~~~~~~~a
		System.out.println("--------JPA--------");
		System.out.println("\nContinutul initial al tabelei piese mobilier: ");
		repository.findAll().forEach(System.out::println);
		
		//~~~~~~~~~~~~~~~~~~~~b
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Introduceti codul produsului: ");
		int cod_produs = scanner.nextInt();
		scanner.nextLine(); //consume the new line
		
		System.out.print("Introduceti denumirea piesei: ");
		String denumire = scanner.nextLine();
		
		System.out.print("Introduceti materialul piesei: ");
		String material = scanner.nextLine();
		
		System.out.print("Introduceti culoarea piesei: ");
		String culoare = scanner.nextLine();
		
		PiesaMobilier mobilierNou = new PiesaMobilier(cod_produs, denumire, material, culoare);
		repository.save(mobilierNou);
		
		//~~~~~~~~~~~~~~~~~~~~~~c
		System.out.println("\nMobilierul cu id-ul 1235: " + repository.findById(1234));
		System.out.println("\nSe sterge mobilierul cu id-ul 1235");
		try {
			repository.deleteById(1235);
		}catch(EntityNotFoundException e) {
			System.out.println("Piesa cu id-ul 1235 nu a fost gasita.");
		}
		
		//~~~~~~~~~~~~~~~~~~~~~~d
		System.out.print("Introdu materialul pt care se va calcula nr: ");
		String materialul = scanner.nextLine();
		long numarPiese = repository.countByMaterial(materialul);
		System.out.println("Numarul de piese din materialul " + materialul + ": " + numarPiese);
		
		//~~~~~~~~~~~~~~~~~~~~~~~~~~e
		System.out.print("Introduceti denumiera piesei: ");
		String denumireaCauta = scanner.nextLine();
		
		System.out.print("Introduceti materialul piesei: ");
		String materialCauta = scanner.nextLine();
		
		System.out.print("Introduceti culoarea piesei: ");
		String culoareCauta = scanner.nextLine();
		
		List<PiesaMobilier> pieseGasite = repository.findByDenumireAndMaterialAndCuloare(denumireaCauta, materialCauta, culoareCauta);
		pieseGasite.forEach(System.out::println);
	} 
}
