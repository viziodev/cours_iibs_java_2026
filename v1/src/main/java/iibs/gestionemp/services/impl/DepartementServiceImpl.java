package iibs.gestionemp.services.impl;

import java.util.ArrayList;
import java.util.Optional;

import iibs.gestionemp.entity.Departement;
import iibs.gestionemp.repository.DepartementRepisitory;
import iibs.gestionemp.services.DepartementService;

public class DepartementServiceImpl  implements DepartementService{
    /*
     * A depend de B ie il y'a au moins  une methode de A qui utilise une methode de b
     * SOLID (Open close Principle )
     * Couplage Faible
     */


     private DepartementRepisitory departementRepository;

     public DepartementServiceImpl(DepartementRepisitory departementRepository) {
      this.departementRepository = departementRepository;
   }


     @Override
     public boolean creerDepartement(Departement departement){
      var optDept=departementRepository.selectByName(departement.getName());
        if (optDept.isEmpty()) {
            return departementRepository.insert(departement);
        }
        return false;
       
     }


    @Override
     public ArrayList<Departement> listDepartement(){
        return departementRepository.selectAll();
     }


    
}
