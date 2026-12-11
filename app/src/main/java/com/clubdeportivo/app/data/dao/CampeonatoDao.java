package com.clubdeportivo.app.data.dao;
import com.clubdeportivo.app.DatabaseHelper;
import java.util.List;
public class CampeonatoDao {
 private final DatabaseHelper db; public CampeonatoDao(DatabaseHelper db){this.db=db;}
 public List<String[]> listar(String filtro){return db.rows("campeonatos",filtro);}
 public boolean guardar(int actorId,long id,String nombre,String temporada,String inicio,String fin,String descripcion){return db.saveChamp(actorId,id,nombre,temporada,inicio,fin,descripcion);}
 public boolean cambiarEstado(long id,String estado,int actorId){return db.setChampState(id,estado,actorId);}
}
