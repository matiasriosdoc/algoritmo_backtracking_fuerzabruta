package model;

import java.util.List;

public class Administrador extends Thread{

	List<Empleado> empleados;
	List<Incompatibilidad> incompatibilidades;

	public Administrador(List<Empleado> empleados, List<Incompatibilidad> incompatibilidades) {
		this.empleados = empleados;
		this.incompatibilidades = incompatibilidades;
	}

	
	@Override
	public void run() {
		GestorCompatibilidad gestor = new GestorCompatibilidad();
		for(Incompatibilidad tupla: this.incompatibilidades) {
			gestor.registrarEmpleadosIncompatibles(tupla.getEmpleado1(), tupla.getEmpleado2());
		}
		
		
		for(Empleado empleado: this.empleados) {
			
		}
	}
	public boolean sonIncompatibles(Empleado empleado1, Empleado empleado2) {
		
//		for (Incompatibilidad inc : incompatibilidades) {
//			boolean caso1 = inc.getEmpleado1().equals(empleado1) && inc.getEmpleado2().equals(empleado2);
//			boolean caso2 = inc.getEmpleado2().equals(empleado2) && inc.getEmpleado1().equals(empleado1);
//			if (caso1 || caso2) {
//				return true;
//			}
//		}
//		return false;
	}

}
