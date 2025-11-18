package iibs.gestionemp.repository.impl;

import java.util.ArrayList;
import java.util.Optional;

import iibs.gestionemp.entity.Departement;
import iibs.gestionemp.repository.DepartementRepisitory;

public class DepartementRepositoryV1 implements DepartementRepisitory {
      private ArrayList<Departement> departements=new ArrayList<>();

      @Override
      public boolean insert(Departement departement){
        return departements.add(departement);
     }

        @Override
     public ArrayList<Departement> selectAll(){
        return departements;
     }
        @Override
     public Optional<Departement> selectByName(String name){
        for (Departement departement : departements) {
              if (name.equals(departement.getName())) {
                  return Optional.of(departement);
              }
        }
        return Optional.empty();
     }
}
