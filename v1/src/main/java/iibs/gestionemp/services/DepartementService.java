package iibs.gestionemp.services;

import java.util.ArrayList;


import iibs.gestionemp.entity.Departement;

public interface DepartementService {
      public boolean creerDepartement(Departement departement);
       public ArrayList<Departement> listDepartement();
     
}
