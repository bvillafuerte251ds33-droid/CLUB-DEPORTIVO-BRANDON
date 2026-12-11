package com.clubdeportivo.app.data.dao;
import com.clubdeportivo.app.DatabaseHelper;
import java.util.List;
public class UsuarioDao {
 private final DatabaseHelper db; public UsuarioDao(DatabaseHelper db){this.db=db;}
 public DatabaseHelper.User autenticar(String correo,String clave){return db.login(correo,clave);}
 public List<String[]> listar(){return db.getUsers();}
 public boolean crear(int actorId,String dni,String correo,String clave,String rol){return db.addUser(actorId,dni,correo,clave,rol);}
 public boolean cambiarEstado(int id,boolean activo,int usuarioActual){return db.setUserActive(id,activo,usuarioActual);}
 public boolean cambiarClave(int id,String clave,int actorId){return db.changePassword(id,clave,actorId);}
}
