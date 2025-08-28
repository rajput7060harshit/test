package com.training.portal.Repositroy;

import com.training.portal.Entity.PortalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PortalRepositroy extends JpaRepository<PortalEntity,Integer> {
}
