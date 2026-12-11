package com.clubdeportivo.app.data.dao;
import com.clubdeportivo.app.DatabaseHelper;
import java.util.List;
public class PersonaDao {
 private final DatabaseHelper db; public PersonaDao(DatabaseHelper db){this.db=db;}
 public List<DatabaseHelper.Persona> listar(String filtro){return db.getPersonas(filtro);}
 public boolean guardar(int actorId,String dniAnterior,String dni,String nombre,String apellidos,String fechaNacimiento,String tipo,String posicion,String telefono,String correo){return db.savePersona(actorId,dniAnterior,dni,nombre,apellidos,fechaNacimiento,tipo,posicion,telefono,correo);}
 public boolean cambiarEstado(String dni,boolean activo,int actorId){return db.setPersonaActivo(dni,activo,actorId);}
 public boolean eliminar(String dni,int actorId){return db.deletePersona(dni,actorId);}
}
