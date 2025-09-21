/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_27_converciones;

/**
 *
 * @author chchc
 */
public class EVA1_27_CONVERCIONES {

    public static void main(String[] args) {
        int temp;
        double tempDec=25.7;
        temp= (int)tempDec;//CASTING
        System.out.println(temp);
           
        
        double tempDec2;
        tempDec2 =temp;
        System.out.println(tempDec2);
        
        
        String code, mensaje;
        code="la temperatura es";
        mensaje = code +temp;//concatenacion
        System.out.println(mensaje);
        
        
    }
}
