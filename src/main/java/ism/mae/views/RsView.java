package ism.mae.views;

import java.util.List;
import java.util.Scanner;

import ism.mae.entity.Categorie;
import ism.mae.service.CategorieService;

public  class RsView {

    private CategorieService categorieService;
    private  Scanner scanner=new Scanner(System.in);

    public RsView(CategorieService categorieService) {
        this.categorieService = categorieService;
    }
    private RsView(){
    }
    public   Categorie saisieCategorie(){
        String libelle;
        do {
            System.out.println("Entrer le Name de la categorie");
          libelle=scanner.nextLine();
        } while (libelle.equals(""));
          return Categorie.builder()
                          .name(libelle)
                          .build();
             
    }

   public  void afficheCategories(List<Categorie>categories){
       for (Categorie categorie : categories) {
            System.out.println(categorie);
       }
   }

   public  int  menu(){
        System.out.println("1-Ajouter Categorie");
        System.out.println("2-Lister toutes les Categories");
        System.out.println("5-Deconnexion");
        System.out.println("Faites votre choix");
        return scanner.nextInt();
   }

   public  void main(){
         int choix;
      do {
           choix= menu();
           scanner.nextLine();
          switch (choix) {
             case 1:
  
                  Categorie categorie=saisieCategorie();
                  if (categorieService.getCategorieByName(categorie.getName()).isPresent()) {
                      System.out.println("Cette Categorie existe Deja");
                  }else{
                      categorieService.addCategorie(categorie);
                  }
                  
                break;
          case 2:
                List<Categorie> categories=categorieService.getAllCategories();
               afficheCategories(categories);
               break;
            default:
                break;
          }
      } while (choix!=5);
   }

       
}
