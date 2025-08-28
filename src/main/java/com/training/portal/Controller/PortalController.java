package com.training.portal.Controller;


import com.training.portal.Entity.PortalEntity;
import com.training.portal.Service.PortalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/save")
public class PortalController {

    @Autowired
    private PortalService portalService;
    @PostMapping(value = "createPortal")
    public ResponseEntity<?> createNewPortal(@RequestBody PortalEntity portal){
            PortalEntity createtraning = portalService.createtraning(portal);
            return  new ResponseEntity<>(createtraning, HttpStatus.CREATED);
    }
   @GetMapping(value = "getAllPortal")
    public List<PortalEntity>getAllPortal(){
        return portalService.getAllPortal();

   }
    @GetMapping(value = "/AllPortalById")
    public ResponseEntity<?> getAllPortalById(@RequestParam int id) {
        Optional<PortalEntity> portalById = portalService.getAllPortalById(id);

        if (portalById.isPresent()) {
            return ResponseEntity.ok(portalById.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Portal not found with ID: " + id);
        }
    }

    @PostMapping(value = "updatePortalById")
    public ResponseEntity<String>updatePortalById(@RequestParam int id,@RequestBody PortalEntity portal){
        try{
            PortalEntity  portal1 = portalService.updatePortalById(id , portal);
            return ResponseEntity.ok("Updated Portal successfully");
        } catch (Exception e) {
            return ResponseEntity.ok("Portal not found");
        }
   } 
   @GetMapping(value = "DeleteById")
    private ResponseEntity<String> deletePortalById(@RequestParam int id){
        portalService.deletePortalById(id);
        return ResponseEntity.ok("Deleted successfully");
   }


}
