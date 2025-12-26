package ExerciceArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Employe {
    int mat;
    String name;
    float sal;
    Scanner scanner = new Scanner(System.in);
    ArrayList<Employe> a = new ArrayList();

    
    Employe(int mat, String name, float sal){
        this.mat = mat;
        this.name = name;
        this.sal = sal;
    }

    Employe(){
    }

    void saisie(){

        System.out.println("enter matricule : " );
        mat = scanner.nextInt();
        scanner.nextLine();

        System.out.println("enter name : ");
        name = scanner.nextLine();

        System.out.println("enter salaire : ");
        sal = scanner.nextFloat();


        a.add(new Employe(mat,name,sal));
    }
    void afficher(){
        Iterator<Employe> it = a.iterator();

        while (it.hasNext()){
         Employe d = it.next();
            System.out.println(d.mat + d.name + d.sal);
        }
    }
}
