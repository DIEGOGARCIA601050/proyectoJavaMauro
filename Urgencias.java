/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hospital;

/**
 *
 * @author LSE
 */
public class Urgencias extends Paciente
{
    String gradoU, motivo;

    public Urgencias(String gradoU, String motivo, int cveP, String nom, String dir, String fecha, String hora, long tel)
    {
        super(cveP, nom, dir, fecha, hora, tel);
        this.gradoU = gradoU;
        this.motivo = motivo;
    }

    @Override
    public String toString()
    {
        return super.toString()+ ", gradoU=" + gradoU + ", motivo=" + motivo + "\n";
    }
    
}
