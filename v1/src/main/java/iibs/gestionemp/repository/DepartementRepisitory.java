package iibs.gestionemp.repository;

import java.util.ArrayList;
import java.util.Optional;

import iibs.gestionemp.entity.Departement;

public interface DepartementRepisitory {
    public boolean insert(Departement departement);
    public ArrayList<Departement> selectAll();
    public Optional<Departement> selectByName(String name);
}
