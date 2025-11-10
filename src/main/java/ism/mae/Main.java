package ism.mae;



import java.util.Optional;
import java.util.Scanner;

import ism.mae.entity.RoleEnum;
import ism.mae.entity.User;
import ism.mae.repository.UserRepository;
import ism.mae.repository.impl.CategorieRepositoryImpl;
import ism.mae.repository.impl.UserRepositoryImpl;
import ism.mae.service.impl.CategorieServiceImpl;
import ism.mae.service.impl.UserServiceImpl;
import ism.mae.views.AuthView;
import ism.mae.views.RsView;

public class Main {
    public static void main(String[] args) {

          UserRepository userRepository=new UserRepositoryImpl();
          UserServiceImpl userServiceImpl=new UserServiceImpl(userRepository);
         //Connexion
            AuthView authView= new AuthView(userServiceImpl);
            User user= authView.connexion();
            System.out.println("Nom et Prenom : "+user.getName());
            RoleEnum roleUserConnect=user.getRole();
            CategorieRepositoryImpl categorieRepositoryImpl=new CategorieRepositoryImpl();
            CategorieServiceImpl categorieServiceImpl=new CategorieServiceImpl(categorieRepositoryImpl);
            switch (roleUserConnect) {
                case RESPONSABLE_STOCK:
                    RsView view=new RsView(categorieServiceImpl);
                        view.main();
                    break;
            
                default:
                    break;
            }
    }
}