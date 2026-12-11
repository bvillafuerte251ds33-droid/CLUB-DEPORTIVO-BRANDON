package com.clubdeportivo.app.data.dao;
import com.clubdeportivo.app.DatabaseHelper;
import java.util.List;
public class EquipoDao {
 private final DatabaseHelper db; public EquipoDao(DatabaseHelper db){this.db=db;}
 public List<String[]> listar(String filtro){return db.rows("equipos",filtro);}
 public boolean guardar(int actorId,long id,String nombre,String categoria,String dniDelegado){return db.saveTeam(actorId,id,nombre,categoria,dniDelegado);}
 public boolean cambiarEstado(long id,boolean activo,int actorId){return db.setTeamActive(id,activo,actorId);}
}
