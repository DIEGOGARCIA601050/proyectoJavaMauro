package Hospital;

public class Paciente
{

    private int cveP;
    private String nom;
    private String dir;
    private String fecha;
    private String hora;
    private long tel;

    public Paciente()
    {
    }

    public Paciente(int cveP, String nom, String dir, String fecha, String hora, long tel)
    {
        this.cveP = cveP;
        this.nom = nom;
        this.dir = dir;
        this.fecha = fecha;
        this.hora = hora;
        this.tel = tel;
    }

    /**
     * @return the cveP
     */
    public int getCveP()
    {
        return cveP;
    }

    /**
     * @param cveP the cveP to set
     */
    public void setCveP(int cveP)
    {
        this.cveP = cveP;
    }

    /**
     * @return the nom
     */
    public String getNom()
    {
        return nom;
    }

    /**
     * @param nom the nom to set
     */
    public void setNom(String nom)
    {
        this.nom = nom;
    }

    /**
     * @return the dir
     */
    public String getDir()
    {
        return dir;
    }

    /**
     * @param dir the dir to set
     */
    public void setDir(String dir)
    {
        this.dir = dir;
    }

    /**
     * @return the fecha
     */
    public String getFecha()
    {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    public void setFecha(String fecha)
    {
        this.fecha = fecha;
    }

    /**
     * @return the hora
     */
    public String getHora()
    {
        return hora;
    }

    /**
     * @param hora the hora to set
     */
    public void setHora(String hora)
    {
        this.hora = hora;
    }

    /**
     * @return the tel
     */
    public long getTel()
    {
        return tel;
    }

    /**
     * @param tel the tel to set
     */
    public void setTel(long tel)
    {
        this.tel = tel;
    }

    @Override
    public String toString()
    {
        return "cveP=" + cveP + ", nom=" + nom + ", dir=" + dir + ", fecha=" + fecha + ", hora=" + hora + ", tel=" + tel;
    }

}
