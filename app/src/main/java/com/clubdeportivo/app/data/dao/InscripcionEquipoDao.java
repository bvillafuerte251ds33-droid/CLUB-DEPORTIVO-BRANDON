package com.clubdeportivo.app.data.dao;
import com.clubdeportivo.app.DatabaseHelper;
import java.util.List;
public class InscripcionEquipoDao {
 private final DatabaseHelper db; public InscripcionEquipoDao(DatabaseHelper db){this.db=db;}
 public List<String[]> listar(String filtro){return db.rows("inscripciones",filtro);}
 public List<String[]> equiposDisponibles(){return db.choices("equipos");}
 public List<String[]> campeonatosDisponibles(){return db.choices("campeonatos");}
 public boolean inscribir(long equipoId,long campeonatoId,int usuarioId){return db.addInscription(equipoId,campeonatoId,usuarioId);}
 public boolean cambiarEstado(long id,String estado,int usuarioActual){return db.setInscriptionState(id,estado,usuarioActual);}
}
