package org.lokray;

import org.lokray.dao.AlumnoDAO;
import org.lokray.entity.Alumno;

public class Main
{
	public static void main(String[] args)
	{
		AlumnoDAO dao = new AlumnoDAO();

		Alumno nuevo = new Alumno();
		nuevo.setNombre("Laura");
		nuevo.setEdad(5);

		dao.insertar(nuevo);
	}
}