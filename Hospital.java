package Hospital;

import excepciones.Lecturas;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;

public class Hospital
{
    JFrame x=new JFrame();
    JButton b=new  JButton();
    public static void main(String[] args)
    {
        ArrayList<Paciente> arr = new ArrayList<>();
        int opc1, opc2;
        String mnu1[] =
        {
            "Urgencias", "Agendados", "Consulta general", "Salir"
        };
        String mnu2[] =
        {
            "Altas", "Consultas", "Bajas", "Salir"
        };
        do
        {
            opc1 = Operaciones.pintaMenu(mnu1, "MENU DE PACIENTES");
            switch (opc1)
            {
                case 1:
                case 2:
                    do
                    {
                        opc2 = Operaciones.pintaMenu(mnu2, "MENU PACIENTES: " + mnu1[opc1 - 1]);
                        switch (opc2)
                        {
                            case 1:
                                Operaciones.inserta(null, Operaciones.creaObjetos(null, opc1 - 1), arr);
                                break;
                            case 2:
                                System.out.println(Operaciones.consulta(arr, opc1 - 1));
                                break;
                            case 3:
                                System.out.println("Dame el nombre del paciente a eliminar: ");
                                Operaciones.elimina(null, Operaciones.locaiza(Lecturas.cadena(), opc1 - 1, arr), arr);
                                break;
                            case 4:
                                System.out.println("Regresando....");
                                break;
                            default:
                                System.out.println("Opcion incorrecta...");
                        }
                    } while (opc2 != mnu2.length);
                    break;
                case 3:
                    System.out.println(Operaciones.consultaGral(arr));
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion incorrecta...");
            }
        } while (opc1 != mnu1.length);
    }
}
