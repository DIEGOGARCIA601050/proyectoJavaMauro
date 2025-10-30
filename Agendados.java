package Hospital;
/**
 *
 * @author garcd
 */
public class Agendados extends Paciente
{

    String especialista;
    int noCita, noConsultorio;

    public Agendados()
    {
    }

    public Agendados(String especialista, int noCita, int noConsultorio, int cveP, String nom, String dir, String fecha, String hora, long tel)
    {
        super(cveP, nom, dir, fecha, hora, tel);
        this.especialista = especialista;
        this.noCita = noCita;
        this.noConsultorio = noConsultorio;
        
    }

    @Override
    public String toString()
    {
        return super.toString()+ ", especialista=" + especialista + ", noCita=" + noCita + ", noConsultorio=" + noConsultorio + "\n";
    }

}
