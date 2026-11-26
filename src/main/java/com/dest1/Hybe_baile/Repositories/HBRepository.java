package com.dest1.Hybe_baile.Repositories;

import com.dest1.Hybe_baile.Entities.HybeBaile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HBRepository extends JpaRepository<HybeBaile, Integer>{
}
