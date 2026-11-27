package Registro;

public class Aprendiz {
    
private String nombre ;
private String documento;
private String correo;

public Aprendiz (String nombre, String documento, String correo){
    this.nombre = nombre;
    this.documento = documento;
    this.correo = correo;
}

public String getCorreo (){
return correo;
}
public String getDocumento (){
return documento;
}
public String getNombre (){
return nombre;
}

public void setCorreo(String correo){
    this.correo=correo;
}
public void setDocumento(String documento){
    this.documento=documento;
}
public void setNombre(String nombre){
    this.nombre=nombre;
}

}
