/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examengit2;

/**
 *
 * @author Evaristo
 */
public class ExamenGit2  {

     // atributos de la clase sintonizador;
	double frecuencia;  

	// constructores  
   ExamenGit2(){  // constructores  
        frecuencia=80;
    }
    Examenit2( double frecuencia){
        this.frecuencia=frecuencia;
    }
      // ahora vamos a crear los metodos de la clase
    // lo que es capas de hacer, en este caso es subir o bajar la frecuencia 0,5Mhz
    
	double up(){

       if (frecuencia == 108){
           frecuencia = 80;
       }else{ frecuencia = frecuencia + 0.5;}
        return(frecuencia);
    }

    double down(){
    if (frecuencia == 80){
        frecuencia = 108;
    }else{ frecuencia = frecuencia - 0.5;}
    return(frecuencia);
    
    }  
        
     void display(){
        System.out.println(" SINTONIZANDO LA FRECUENCIA "+ frecuencia +" MHz");
    
    }
    
}

