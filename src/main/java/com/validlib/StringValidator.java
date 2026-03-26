package com.validlib;

public class StringValidator {

     public static boolean isNull(String text){
       return text == null;
     }

     public static boolean isNullOrEmpty(String text){

         if(isNull(text)){
             return true;
         }
         return text.isEmpty();
     }

     public static boolean isNullOrBlank(String text){

         if(isNull(text)){
             return true;
         }
         return text.isBlank();
     }

     public static boolean hasMinLen(String text,int minLen){

         if(isNull(text)){
             return false;
         }
         return text.length() >= minLen;
     }

    public static boolean hasMaxLen(String text,int maxLen){

        if(isNull(text)){
            return false;
        }
        return text.length() <= maxLen;
    }

    public static boolean hasLen(String text, int minLen, int maxLen){
         if (isNull(text)){
             return false;
         }
         return text.length() >= minLen && text.length() <= maxLen;
    }


}
