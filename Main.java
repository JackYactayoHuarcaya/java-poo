import java.util.Scanner;

import application.UsuarioCreate;
import application.UsuarioReadAll;
import domain.Usuario;
import infrastructure.UsuarioInfrastructure;
import presentation.UsuarioController;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UsuarioInfrastructure usuarioInfrastructure = new UsuarioInfrastructure();
        UsuarioCreate usuarioCreate = new UsuarioCreate(usuarioInfrastructure);
        UsuarioReadAll usuarioReadAll = new UsuarioReadAll(usuarioInfrastructure);
        UsuarioController usuarioController = new UsuarioController(usuarioCreate, usuarioReadAll);
        Boolean task = true;
        // run task
        while (task) {
            System.out.println("Que deseas hacer? \n 1. leer usuarios \n 2. crear usuario");
            int opr = scanner.nextInt();
            switch (opr) {
                case 1:
                    usuarioReadAll.execute().forEach(u -> System.out.println(u.getNombre() + " " + u.getEdad()));
                    break;
                case 2:
                    System.out.print("Escribir el nombre: ");
                    String nombre = scanner.next();
                    System.out.print("Escribir la edad: ");
                    int edad = scanner.nextInt();
                    // nuevo usuario
                    Usuario newUsuario = new Usuario(nombre, edad);
                    usuarioController.create(newUsuario);
                    break;
                case 0:
                    task = false;
                    scanner.close();
                    break;
                default:
                    System.out.println("task finish");
                    break;
            }
        }
    }
}