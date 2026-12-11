package com.clubdeportivo.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "club_deportivo.db";
    private static final int DB_VERSION = 2;
    public DatabaseHelper(Context context) { super(context, DB_NAME, null, DB_VERSION); }
    @Override public void onConfigure(SQLiteDatabase db) { super.onConfigure(db); db.setForeignKeyConstraintsEnabled(true); }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE personas (dni TEXT PRIMARY KEY NOT NULL, nombre TEXT NOT NULL, apellidos TEXT NOT NULL, fecha_nacimiento TEXT, activo INTEGER NOT NULL DEFAULT 1, tipo TEXT NOT NULL DEFAULT 'JUGADOR', posicion TEXT, telefono TEXT, correo TEXT)");
        db.execSQL("CREATE TABLE usuarios (id INTEGER PRIMARY KEY AUTOINCREMENT, dni TEXT UNIQUE, email TEXT NOT NULL UNIQUE, password_hash TEXT NOT NULL, rol TEXT NOT NULL CHECK(rol IN ('ADMIN','DELEGADO','JUGADOR')), activo INTEGER NOT NULL DEFAULT 1, FOREIGN KEY(dni) REFERENCES personas(dni) ON DELETE SET NULL ON UPDATE CASCADE)");
        createSportsTables(db);
        ContentValues p = new ContentValues();
        p.put("dni", "70000001"); p.put("nombre", "Brandon"); p.put("apellidos", "Villafuerte Pompilla"); p.put("fecha_nacimiento", "2006-05-12"); p.put("tipo", "JUGADOR"); p.put("posicion", "Mediocampista"); p.put("telefono", "999111222"); p.put("correo", "brandon@clubdemo.com"); db.insert("personas", null, p);
        p = new ContentValues(); p.put("dni", "70000002"); p.put("nombre", "Carlos"); p.put("apellidos", "Quispe Huaman"); p.put("fecha_nacimiento", "1990-02-20"); p.put("tipo", "DELEGADO"); p.put("telefono", "988111222"); p.put("correo", "carlos@clubdemo.com"); db.insert("personas", null, p);
        insertSeedUser(db, "", "admin@clubdemo.com", "123456", "ADMIN");
        insertSeedUser(db, "70000001", "brandon@clubdemo.com", "123456", "JUGADOR");
        insertSeedUser(db, "70000002", "carlos@clubdemo.com", "123456", "DELEGADO");
    }
    private void insertSeedUser(SQLiteDatabase db, String dni, String email, String password, String role) {
        ContentValues v = new ContentValues(); v.put("dni", dni.isEmpty() ? null : dni); v.put("email", email); v.put("password_hash", hash(password)); v.put("rol", role); v.put("activo", 1); db.insert("usuarios", null, v);
    }
    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) createSportsTables(db);
    }
    private void createSportsTables(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS equipos (id INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT NOT NULL COLLATE NOCASE UNIQUE, categoria TEXT NOT NULL, delegado_dni TEXT, activo INTEGER NOT NULL DEFAULT 1, creado_en TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY(delegado_dni) REFERENCES personas(dni) ON DELETE SET NULL ON UPDATE CASCADE)");
        db.execSQL("CREATE TABLE IF NOT EXISTS campeonatos (id INTEGER PRIMARY KEY AUTOINCREMENT, nombre TEXT NOT NULL COLLATE NOCASE, temporada TEXT NOT NULL, fecha_inicio TEXT NOT NULL, fecha_fin TEXT NOT NULL, descripcion TEXT, estado TEXT NOT NULL DEFAULT 'ACTIVO' CHECK(estado IN ('ACTIVO','FINALIZADO','CANCELADO')), UNIQUE(nombre,temporada), CHECK(fecha_fin >= fecha_inicio))");
        db.execSQL("CREATE TABLE IF NOT EXISTS inscripciones (id INTEGER PRIMARY KEY AUTOINCREMENT, equipo_id INTEGER NOT NULL, campeonato_id INTEGER NOT NULL, fecha_inscripcion TEXT NOT NULL DEFAULT CURRENT_DATE, estado TEXT NOT NULL DEFAULT 'PENDIENTE' CHECK(estado IN ('PENDIENTE','APROBADA','RECHAZADA')), usuario_id INTEGER, UNIQUE(equipo_id,campeonato_id), FOREIGN KEY(equipo_id) REFERENCES equipos(id) ON DELETE RESTRICT, FOREIGN KEY(campeonato_id) REFERENCES campeonatos(id) ON DELETE RESTRICT, FOREIGN KEY(usuario_id) REFERENCES usuarios(id) ON DELETE SET NULL)");
    }
    public static String hash(String value) {
        try {
            byte[] salt = new byte[16]; new SecureRandom().nextBytes(salt);
            PBEKeySpec spec = new PBEKeySpec(value.toCharArray(), salt, 120000, 256);
            byte[] key = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            return Base64.encodeToString(salt, Base64.NO_WRAP) + "$" + Base64.encodeToString(key, Base64.NO_WRAP);
        } catch (Exception e) { throw new IllegalStateException("No se pudo proteger la contraseña", e); }
    }
    public static boolean verifyPassword(String password, String stored) {
        try {
            String[] parts = stored.split("\\$", 2); if (parts.length != 2) return false;
            byte[] salt = Base64.decode(parts[0], Base64.NO_WRAP);
            byte[] expected = Base64.decode(parts[1], Base64.NO_WRAP);
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 120000, 256);
            byte[] actual = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            if (actual.length != expected.length) return false;
            int diff = 0; for (int i=0;i<actual.length;i++) diff |= actual[i] ^ expected[i]; return diff == 0;
        } catch (Exception e) { return false; }
    }
    public User login(String email, String password) {
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor c = db.rawQuery("SELECT id,dni,email,rol,activo,password_hash FROM usuarios WHERE lower(email)=lower(?)", new String[]{email.trim()})) {
            if (c.moveToFirst() && c.getInt(4) == 1 && verifyPassword(password, c.getString(5))) return new User(c.getInt(0), c.isNull(1) ? "" : c.getString(1), c.getString(2), c.getString(3));
        } return null;
    }
    public List<Persona> getPersonas(String filtro) {
        List<Persona> list = new ArrayList<>(); SQLiteDatabase db = getReadableDatabase();
        String q = "%" + (filtro == null ? "" : filtro.trim()) + "%";
        try (Cursor c = db.rawQuery("SELECT dni,nombre,apellidos,fecha_nacimiento,tipo,posicion,telefono,correo,activo FROM personas WHERE dni LIKE ? OR nombre LIKE ? OR apellidos LIKE ? ORDER BY apellidos,nombre", new String[]{q,q,q})) {
            while (c.moveToNext()) list.add(new Persona(c.getString(0),c.getString(1),c.getString(2),c.getString(3),c.getString(4),c.getString(5),c.getString(6),c.getString(7),c.getInt(8)==1));
        } return list;
    }
    private boolean isAdmin(int userId) { try(Cursor c=getReadableDatabase().rawQuery("SELECT rol,activo FROM usuarios WHERE id=?",new String[]{String.valueOf(userId)})){return c.moveToFirst()&&c.getInt(1)==1&&"ADMIN".equals(c.getString(0));} }
    public boolean savePersona(int actorId,String oldDni, String dni, String nombre, String apellidos, String fechaNacimiento, String tipo, String posicion, String telefono, String correo) {
        if(!isAdmin(actorId)) return false;
        ContentValues v = new ContentValues(); v.put("dni",dni); v.put("nombre",nombre); v.put("apellidos",apellidos); v.put("fecha_nacimiento",fechaNacimiento); v.put("tipo",tipo); v.put("posicion",posicion); v.put("telefono",telefono); v.put("correo",correo);
        SQLiteDatabase db = getWritableDatabase(); if (oldDni == null) { v.put("activo",1); return db.insert("personas",null,v) != -1; }
        return db.update("personas",v,"dni=?",new String[]{oldDni}) > 0;
    }
    public boolean deletePersona(String dni,int actorId) { if(!isAdmin(actorId))return false;return getWritableDatabase().delete("personas","dni=?",new String[]{dni}) > 0; }
    public int count(String table) { try(Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM "+(table.equals("usuarios")?"usuarios":"personas"),null)){ return c.moveToFirst()?c.getInt(0):0; } }
    public List<String[]> getUsers() { List<String[]> a=new ArrayList<>(); try(Cursor c=getReadableDatabase().rawQuery("SELECT id,email,rol,activo FROM usuarios ORDER BY id",null)){while(c.moveToNext())a.add(new String[]{c.getString(0),c.getString(1),c.getString(2),c.getString(3)});} return a; }
    public boolean addUser(int actorId,String dni,String email,String pass,String rol) { if(!isAdmin(actorId))return false;if(!dni.isEmpty()&&!("ADMIN".equals(rol))){try(Cursor c=getReadableDatabase().rawQuery("SELECT tipo,activo FROM personas WHERE dni=?",new String[]{dni})){if(!c.moveToFirst()||c.getInt(1)!=1||!rol.equals(c.getString(0)))return false;}}ContentValues v=new ContentValues();v.put("dni",dni.isEmpty()?null:dni);v.put("email",email);v.put("password_hash",hash(pass));v.put("rol",rol);v.put("activo",1);return getWritableDatabase().insert("usuarios",null,v)!=-1; }
    public boolean changePassword(int id,String pass,int actorId) { if(id!=actorId&&!isAdmin(actorId))return false;ContentValues v=new ContentValues();v.put("password_hash",hash(pass));return getWritableDatabase().update("usuarios",v,"id=?",new String[]{String.valueOf(id)})>0; }
    public int countAll(String table) {
        String safe = table.equals("equipos") ? "equipos" : table.equals("campeonatos") ? "campeonatos" : table.equals("inscripciones") ? "inscripciones" : table.equals("personas") ? "personas" : "usuarios";
        try (Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM "+safe,null)) { return c.moveToFirst()?c.getInt(0):0; }
    }
    public int countActive(String table) {String safe=table.equals("equipos")?"equipos":table.equals("campeonatos")?"campeonatos":table.equals("personas")?"personas":"usuarios";String where=safe.equals("campeonatos")?"estado='ACTIVO'":"activo=1";try(Cursor c=getReadableDatabase().rawQuery("SELECT COUNT(*) FROM "+safe+" WHERE "+where,null)){return c.moveToFirst()?c.getInt(0):0;}}
    public List<String[]> rows(String table, String filter) {
        List<String[]> out=new ArrayList<>(); SQLiteDatabase d=getReadableDatabase(); String q="%"+(filter==null?"":filter.trim())+"%";
        String sql;
        if(table.equals("equipos")) sql="SELECT e.id,e.nombre,e.categoria,COALESCE(p.nombre||' '||p.apellidos,'Sin delegado'),e.activo FROM equipos e LEFT JOIN personas p ON p.dni=e.delegado_dni WHERE e.nombre LIKE ? OR e.categoria LIKE ? ORDER BY e.nombre";
        else if(table.equals("campeonatos")) sql="SELECT id,nombre,temporada,fecha_inicio||' al '||fecha_fin,estado,COALESCE(descripcion,'') FROM campeonatos WHERE nombre LIKE ? OR temporada LIKE ? ORDER BY fecha_inicio DESC";
        else sql="SELECT i.id,e.nombre,c.nombre,i.fecha_inscripcion,i.estado FROM inscripciones i JOIN equipos e ON e.id=i.equipo_id JOIN campeonatos c ON c.id=i.campeonato_id WHERE e.nombre LIKE ? OR c.nombre LIKE ? ORDER BY i.id DESC";
        try(Cursor c=d.rawQuery(sql,new String[]{q,q})){while(c.moveToNext()){if(table.equals("campeonatos"))out.add(new String[]{c.getString(0),c.getString(1),c.getString(2),c.getString(3),c.getString(4),c.getString(5)});else out.add(new String[]{c.getString(0),c.getString(1),c.getString(2),c.getString(3),c.getString(4)});}} return out;
    }
    public List<String[]> rowsForUser(String table,String filter,String dni){if(dni==null||dni.isEmpty())return rows(table,filter);List<String[]> out=new ArrayList<>();String q="%"+(filter==null?"":filter.trim())+"%";String sql;if(table.equals("equipos"))sql="SELECT e.id,e.nombre,e.categoria,COALESCE(p.nombre||' '||p.apellidos,'Sin delegado'),e.activo FROM equipos e LEFT JOIN personas p ON p.dni=e.delegado_dni WHERE (e.nombre LIKE ? OR e.categoria LIKE ?) AND e.delegado_dni=? ORDER BY e.nombre";else if(table.equals("inscripciones"))sql="SELECT i.id,e.nombre,c.nombre,i.fecha_inscripcion,i.estado FROM inscripciones i JOIN equipos e ON e.id=i.equipo_id JOIN campeonatos c ON c.id=i.campeonato_id WHERE (e.nombre LIKE ? OR c.nombre LIKE ?) AND e.delegado_dni=? ORDER BY i.id DESC";else return rows(table,filter);try(Cursor c=getReadableDatabase().rawQuery(sql,new String[]{q,q,dni})){while(c.moveToNext())out.add(new String[]{c.getString(0),c.getString(1),c.getString(2),c.getString(3),c.getString(4)});}return out;}
    public boolean saveTeam(int actorId,long id,String name,String category,String delegateDni) { if(!isAdmin(actorId))return false;
        ContentValues v=new ContentValues();v.put("nombre",name.trim());v.put("categoria",category.trim());if(delegateDni==null||delegateDni.isEmpty())v.putNull("delegado_dni");else v.put("delegado_dni",delegateDni);
        return id==0?getWritableDatabase().insertOrThrow("equipos",null,v)>0:getWritableDatabase().update("equipos",v,"id=?",new String[]{String.valueOf(id)})>0;
    }
    public boolean setTeamActive(long id,boolean active,int actorId){if(!isAdmin(actorId))return false;ContentValues v=new ContentValues();v.put("activo",active?1:0);return getWritableDatabase().update("equipos",v,"id=?",new String[]{String.valueOf(id)})>0;}
    public boolean saveChamp(int actorId,long id,String name,String season,String start,String end,String desc){if(!isAdmin(actorId))return false;ContentValues v=new ContentValues();v.put("nombre",name.trim());v.put("temporada",season.trim());v.put("fecha_inicio",start);v.put("fecha_fin",end);v.put("descripcion",desc);return id==0?getWritableDatabase().insert("campeonatos",null,v)>0:getWritableDatabase().update("campeonatos",v,"id=?",new String[]{String.valueOf(id)})>0;}
    public boolean setChampState(long id,String state,int actorId){if(!isAdmin(actorId))return false;ContentValues v=new ContentValues();v.put("estado",state);return getWritableDatabase().update("campeonatos",v,"id=?",new String[]{String.valueOf(id)})>0;}
    public List<String[]> choices(String table){return choices(table, "");}
    public List<String[]> choices(String table,String delegateDni){List<String[]> a=new ArrayList<>();String sql;String[] args;
        if(table.equals("equipos") && delegateDni!=null && !delegateDni.isEmpty()){sql="SELECT id,nombre FROM equipos WHERE activo=1 AND delegado_dni=? ORDER BY nombre";args=new String[]{delegateDni};}
        else if(table.equals("equipos")){sql="SELECT id,nombre FROM equipos WHERE activo=1 ORDER BY nombre";args=new String[]{};}
        else {sql="SELECT id,nombre FROM campeonatos WHERE estado='ACTIVO' ORDER BY nombre";args=new String[]{};}
        try(Cursor c=getReadableDatabase().rawQuery(sql,args)){while(c.moveToNext())a.add(new String[]{c.getString(0),c.getString(1)});}return a;}
    public boolean addInscription(long team,long champ,int user){SQLiteDatabase d=getWritableDatabase();try(Cursor u=d.rawQuery("SELECT dni,rol,activo FROM usuarios WHERE id=?",new String[]{String.valueOf(user)})){if(!u.moveToFirst()||u.getInt(2)!=1||"JUGADOR".equals(u.getString(1)))return false;if("DELEGADO".equals(u.getString(1))){try(Cursor t=d.rawQuery("SELECT 1 FROM equipos WHERE id=? AND delegado_dni=? AND activo=1",new String[]{String.valueOf(team),u.isNull(0)?"":u.getString(0)})){if(!t.moveToFirst())return false;}}}ContentValues v=new ContentValues();v.put("equipo_id",team);v.put("campeonato_id",champ);v.put("usuario_id",user);return d.insert("inscripciones",null,v)>0;}
    public boolean setInscriptionState(long id,String state,int userId){SQLiteDatabase d=getWritableDatabase();if(userId>=0){try(Cursor u=d.rawQuery("SELECT dni,rol FROM usuarios WHERE id=? AND activo=1",new String[]{String.valueOf(userId)})){if(!u.moveToFirst()||"JUGADOR".equals(u.getString(1)))return false;if("DELEGADO".equals(u.getString(1))){try(Cursor i=d.rawQuery("SELECT 1 FROM inscripciones i JOIN equipos e ON e.id=i.equipo_id WHERE i.id=? AND e.delegado_dni=?",new String[]{String.valueOf(id),u.isNull(0)?"":u.getString(0)})){if(!i.moveToFirst())return false;}}}}ContentValues v=new ContentValues();v.put("estado",state);return d.update("inscripciones",v,"id=?",new String[]{String.valueOf(id)})>0;}
    public boolean setUserActive(int id,boolean active,int actorId){if(!isAdmin(actorId)||(!active&&id==actorId))return false;if(active){try(Cursor c=getReadableDatabase().rawQuery("SELECT p.activo FROM usuarios u LEFT JOIN personas p ON p.dni=u.dni WHERE u.id=?",new String[]{String.valueOf(id)})){if(c.moveToFirst()&&!c.isNull(0)&&c.getInt(0)==0)return false;}}ContentValues v=new ContentValues();v.put("activo",active?1:0);return getWritableDatabase().update("usuarios",v,"id=?",new String[]{String.valueOf(id)})>0;}
    public boolean setPersonaActivo(String dni, boolean activo,int actorId) { if(!isAdmin(actorId))return false;SQLiteDatabase d=getWritableDatabase();d.beginTransaction();try{ContentValues v=new ContentValues();v.put("activo",activo?1:0);d.update("personas",v,"dni=?",new String[]{dni});if(!activo)d.execSQL("UPDATE usuarios SET activo=0 WHERE dni=?",new Object[]{dni});d.setTransactionSuccessful();return true;}finally{d.endTransaction();} }
    public static class User { public int id; public String dni,email,role; User(int i,String d,String e,String r){id=i;dni=d;email=e;role=r;} }
    public static class Persona { public String dni,nombre,apellidos,fechaNacimiento,tipo,posicion,telefono,correo; public boolean activo; Persona(String d,String n,String a,String f,String t,String p,String tel,String c,boolean ac){dni=d;nombre=n;apellidos=a;fechaNacimiento=f;tipo=t;posicion=p;telefono=tel;correo=c;activo=ac;} }
}
