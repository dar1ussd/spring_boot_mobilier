package com.mobilier.Mobilier.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.mobilier.Mobilier.entity.PiesaMobilier;

public interface PiesaMobilierSpringDataRepository extends JpaRepository<PiesaMobilier, Integer>{
	long countByMaterial(String material);
	
	//Metoda pentru a cauta piesele dupa denumire, material si culoare
	List<PiesaMobilier> findByDenumireAndMaterialAndCuloare(String denumire, String material, String culoare);
}