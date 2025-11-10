package ism.mae.repository.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ism.mae.entity.Categorie;
import ism.mae.repository.CategorieRepository;

public class CategorieRepositoryImpl implements CategorieRepository {

    @Override
    public boolean insertCategorie(Categorie categorie) {
        // INSERT INTO `categories` (`id`, `name`) VALUES (NULL, 'Pharmaceutiques');
        //JBDC ==>Api (Application Programming Interface) ensemble de d'interfaces et de classe abstraites
        //Driver(Code specifique d'un SGBD)==>  Driver est une implementation de JDBC
          int result=0;
           try {
            Class.forName("com.mysql.cj.jdbc.Driver");
               try {
                Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:8889/mae_2026_gescom_java","root","root");
                PreparedStatement ps= conn.prepareStatement("INSERT INTO `categories` (`id`, `name`) VALUES (NULL, ?)");
                ps.setString(1, categorie.getName());
                result= ps.executeUpdate();//Requete de MAJ(insert, update,delete)
            } catch (SQLException e) {
              
                e.printStackTrace();
            }

           } catch (ClassNotFoundException e) {
           
              e.printStackTrace();
           } 
             return result!=0;
    }

    @Override
    public Optional<Categorie> findCategorieByName(String name) {
        // SELECT * FROM `categories` WHERE `name` like 'Alimentaire';
        //JBDC ==>Api (Application Programming Interface) ensemble de d'interfaces et de classe abstraites
        //Driver(Code specifique d'un SGBD)==>  Driver est une implementation de JDBC
    
            // 1-Ajouter la dependance Driver (pom.xml)
           //Gestion Exception 
            try {
                     // 2-Charger le Driver 
                       Class.forName("com.mysql.cj.jdbc.Driver"); 
                     // 3-Ouvre la connexion a la BD 
                        /*
                        * Connexion con= DriverManger.getConnexion(url,user,password)
                            url: "jdbc:mysql://@server:port/ma_base"
                            Exemple: 
                            windows==>   url: "jdbc:mysql://localhost:3306/ma_base" 
                            mac==>   url: "jdbc:mysql://localhost:8889/ma_base" 
                            user: root
                            password:root
                            La variable con contient la session de connexion 

                        */
                        Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:8889/mae_2026_gescom_java","root","root");
                    
                        // 4-Execute la requete Select
                 /*
                  *   PreaparedStatement 
                          1-Convertir les types java en type Base de Donnee(facultive),elle n'est obligatoire
                            que si dans la requete , il y'a des paratemetres
                          2-Execution de la Requete
                             //a-Preparer la requetes                            1
                                    SELECT * FROM `categories` WHERE `name` like ?;
                                   //? joker: remplace le parametre dans la requete
                                   PreaparedStatement ps=conn.prepareStatement(sql)
                            //b-Convertir les types java en type Base de Donnee
                                ps.setType(pos,valeur);
                                ps.setString(1,name)

                            //c-Executer la Requete
                              ps.executeQuery(); //Executer une requete Select
                  */

                       PreparedStatement ps= conn.prepareStatement("SELECT * FROM `categories` WHERE `name` like ?");
                      ps.setString(1, name);
                      //5-Execution et Recuperation du Resultat
                      /*
                       *  ResultSet rs= ps.executeQuery();
                       *    rs.next(): Verifie est qu'il reste une ligne dans resultset
                       *    true alors il recupere la ligne et le stocke dans rs
                       *    sinon il retourne false
                       */
        
                       ResultSet rs= ps.executeQuery();//Jeu de Resultat avec des types de BD
                       Categorie categorie=null;
                       if (rs.next()) {
                        //rs ==> contient les donnees de la ligne encours(Type de BD)
                        //Convertir les Types de Bd en type Java
                        //rs.getType("coloumName") ==> rs.getInt("id"), rs.getString("name")
                        /*
                         * 
                         */
                          categorie =Categorie.builder()
                          .id(rs.getInt("id"))
                          .name(rs.getString("name"))
                          .build();
                     }

                     return categorie==null ?Optional.empty():Optional.of(categorie) ;
                      
            } catch (Exception e) {
                  System.out.println("Erreur de chargement du Driver");
            }
             return  Optional.empty(); 
            
           
    
    }

    @Override
    public List<Categorie> findAllCategories() {
                   List<Categorie> categories=new ArrayList<>();
                       try {
                          // 2-Charger le Driver 
                           Class.forName("com.mysql.cj.jdbc.Driver");
                          try {
                              // 3-Ouvre la connexion a la BD 
                               Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:8889/mae_2026_gescom_java","root","root");
                              // 4-Execution de la requete
                                PreparedStatement ps= conn.prepareStatement("SELECT * FROM `categories`");
                              //5-Execute et Recupere le Resultat 
                                ResultSet rs= ps.executeQuery();
                                while (rs.next()) {
                                    categories.add(
                                        Categorie
                                            .builder()
                                            .id(rs.getInt("id"))
                                            .name(rs.getString("name"))
                                            .build()
                                    );
                                }
                           } catch (SQLException e) {
                            // TODO Auto-generated catch block
                            e.printStackTrace();
                            }
                       } catch (ClassNotFoundException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                       } 
                       return categories;
      
    }
    
}
