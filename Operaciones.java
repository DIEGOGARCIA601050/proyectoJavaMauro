/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hospital;

import cjb.ci.Mensajes;
import excepciones.Lecturas;
import java.util.ArrayList;
import javax.swing.JFrame;

/**
 *
 * @author ptorr
 */
public class Operaciones
{

    public static int pintaMenu(String[] mnu, String cad)
    {
        System.out.println("======= " + cad + "=======");
        for (int i = 0; i < mnu.length; i++)
        {
            System.out.println((i + 1) + ".-" + mnu[i]);
        }
        System.out.println("");
        return Lecturas.entero(true);
    }

    public static void inserta(JFrame jf, Paciente p, ArrayList<Paciente> arr)
    {
        if (p != null)
        {
            arr.add(p);
            Mensajes.exito(jf, "El dato fue insertado correctamente");
        } else
        {
            Mensajes.error(jf, "No se puede insertar el dato");
        }
    }

    public static Paciente creaObjetos(JFrame jf, int opc)
    {
        int cveP, numcita, numconsultorio;
        String nom, dir, fecha, hora, especialista, gradoU, motivo;
        long tel;

        Paciente obj = null;
        System.out.println("Dame la clave del paciente: ");
        cveP = Lecturas.entero(true);
        System.out.println("Dame el nombre del paciente: ");
        nom = Lecturas.cadena();
        System.out.println("Dame la direccion del paciente: ");
        dir = Lecturas.cadena();
        System.out.println("Dame el telefono del paciente: ");
        tel = Lecturas.entero(true);
        System.out.println("Dame la fecha de atencion: ");
        fecha = Lecturas.cadena();
        System.out.println("Dame la hora de atencion: ");
        hora = Lecturas.cadena();

        if (opc == 0)
        {
            System.out.println("Dame el grado de urgencia: ");
            gradoU = Lecturas.cadena();
            System.out.println("Dame el motivo de urgencia: ");
            motivo = Lecturas.cadena();
            obj = new Urgencias(gradoU, motivo, cveP, nom, dir, fecha, hora, tel);
        } else
        {
            System.out.println("Dame el especialista que buscas:");
            especialista = Lecturas.cadena();
            System.out.println("Dame el numero de cita:");
            numcita = Lecturas.entero();
            System.out.println("Dame el consultorio:");
            numconsultorio = Lecturas.entero();
            obj = new Agendados(especialista, numcita, numconsultorio, cveP, nom, dir, fecha, hora, tel);
        }
        return obj;
    }

    public static String consultaGral(ArrayList<Paciente> arr)
    {
        String s = "";

        for (int i = 0; i < arr.size(); i++)
        {
            s += arr.get(i).toString();
        }
        if (s.equals(""))
        {
            s += "No hay datos en el arreglo";
        }

        return s;
    }

    public static String consulta(ArrayList<Paciente> arr, int opc)
    {
        String s = "";

        for (int i = 0; i < arr.size(); i++)
        {
            if (arr.get(i) instanceof Urgencias && opc == 0)
            {
                s += arr.get(i).toString();
            } else
            {
                if (arr.get(i) instanceof Agendados && opc == 1)
                {
                    s += arr.get(i).toString();
                }
            }
        }
        if (s.equals(""))
        {
            s += "No hay datos en el arreglo";
        }
        return s;
    }

    public static int locaiza(String nom, int opc, ArrayList<Paciente> arr)
    {
        try
        {
            for (int i = 0; i < arr.size(); i++)
            {
                if (arr.get(i).getNom().equals(nom) && opc == 0 && arr.get(i) instanceof Urgencias)
                {
                    return i;
                } else
                {
                    if (arr.get(i).getNom().equals(nom) && opc == 1 && arr.get(i) instanceof Agendados)
                    {
                        return i;
                    }
                }
            }
        } catch (Exception e)
        {
            return -1; //no hay datos
        }
        return -2; //indica que no se encontro
    }

    public static void elimina(JFrame jf, int pos, ArrayList<Paciente> arr)
    {
        if (pos == - 1 || pos == -2)
        {
            Mensajes.error(jf, "No hay datos o no se encontró el paciente");
        } else
        {
            arr.remove(pos);
            Mensajes.exito(jf, "Dato eliminado correctamente");
        }
    }
}
