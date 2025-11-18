package iibs.gestionemp;

import java.util.Scanner;

import iibs.gestionemp.entity.Departement;
import iibs.gestionemp.repository.DepartementRepisitory;
import iibs.gestionemp.repository.impl.DepartementRepositoryV1;
import iibs.gestionemp.services.DepartementService;
import iibs.gestionemp.services.impl.DepartementServiceImpl;

public class Main {
    public static void main(String[] args) {
        //Factory
        DepartementRepisitory departementRepisitory =new DepartementRepositoryV1();
        DepartementService departementService=new DepartementServiceImpl(departementRepisitory);

        //View
        Scanner scanner=new Scanner(System.in);
       
        while (true) {
             System.out.println("Entrer votre choix");
              var choix=scanner.nextInt();
               scanner.nextLine();
               switch (choix) {
                case 1:
                      System.out.println("Entrer le Name");
                      String name=scanner.nextLine();
                      var dept= Departement.builder()
                       .name(name)
                       .build();
                      var result= departementService.creerDepartement(dept);
                      if (result) {
                          System.out.println("Departement avec success");
                      }else{
                         System.out.println("Departement existe deja");
                      }
                    break;
               
                    case 2:
                      departementService.listDepartement().forEach(System.out::println);
                    break;

                

                     default:
                    return;
               }
        }
    }
}