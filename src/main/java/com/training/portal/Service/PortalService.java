package com.training.portal.Service;

import com.training.portal.Entity.PortalEntity;
import com.training.portal.Repositroy.PortalRepositroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PortalService {

    @Autowired
    private PortalRepositroy portalRepositroy;

    public PortalEntity createtraning(PortalEntity portal) {
        PortalEntity save = portalRepositroy.save(portal);
        return save;
    }

    public List<PortalEntity> getAllPortal() {
        return portalRepositroy.findAll();
    }
    public Optional<PortalEntity> getAllPortalById(int id) {
        return portalRepositroy.findById(id);
    }

    public PortalEntity updatePortalById(int id, PortalEntity portal) {
        Optional<PortalEntity> byId = portalRepositroy.findById(id);
        if (byId.isPresent()) {
            PortalEntity portal1 = byId.get();
            portal1.setFunctional(portal.getFunctional());
            portal1.setBuilding(portal.getBuilding());
            portal1.setNo_of_faculty(portal.getNo_of_faculty());
            portal1.setNo_of_faculty_contractual(portal.getNo_of_faculty_contractual());
            portal1.setNo_of_other_staff(portal.getNo_of_other_staff());
            portal1.setNo_of_seats_in_Hostel(portal.getNo_of_seats_in_Hostel());
            portal1.setTraining_Halls_No(portal.getTraining_Halls_No());
            portal1.setTraining_Halls_capacity(portal.getTraining_Halls_capacity());
            portal1.setComputer_Lab_No(portal.getComputer_Lab_No());
            portal1.setComputer_Lab_capacity(portal.getComputer_Lab_capacity());
            portal1.setDining_Halls_Capacity(portal.getDining_Halls_Capacity());
            portal1.setNo_Of_Kitchens(portal.getNo_Of_Kitchens());
            portal1.setAuditorium_Committee_Room_No(portal.getAuditorium_Committee_Room_No());
            portal1.setAuditorium_Committee_Room_Capacity(portal.getAuditorium_Committee_Room_Capacity());
            portal1.setRemarks(portal.getRemarks());
            return portalRepositroy.save(portal1);
        } else {
            throw new RuntimeException("Portal not found");
        }
    }
   public void deletePortalById(int id){
        Optional<PortalEntity> byId = portalRepositroy.findById(id);
        if(byId.isPresent()){
            portalRepositroy.deleteById(id);
        }
   }


}


