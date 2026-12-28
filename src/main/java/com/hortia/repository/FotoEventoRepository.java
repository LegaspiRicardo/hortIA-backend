package com.hortia.repository;

import com.hortia.entity.FotoEvento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FotoEventoRepository extends JpaRepository<FotoEvento, Long>{
   List<FotoEvento> findByEvento_IdOrderByFechaDesc(Long eventoId); 

   Optional<FotoEvento> findByIdAndEvento_Cultivo_Id(
      Long fotoId,
      Long cultivoId
   );
}