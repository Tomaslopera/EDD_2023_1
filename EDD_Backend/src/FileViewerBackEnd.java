import java.io.File;

public class FileViewerBackEnd {
	
	public class CompressedFileChecker {
		
	    public static boolean isFileCompressed(String filePath) { // Ingresa la dirección o ruta del archivo
	    	File file = new File(filePath);
	        String extension = getFileExtension(file.getName());
	        
	        if (extension.equalsIgnoreCase("compr"))
	        	return true;
	       	else
	       		return false;
	    }	

	    private static String getFileExtension(String fileName) {
	        int Index = fileName.lastIndexOf(".");
	        if (Index == -1 || Index == fileName.length() - 1) { 
	        	/* Se verifica si el Indice es -1 o si el punto está al final del archivo para comprobar
	        		que la extensión sea valida, si es invalida retorna ("") */
	            return "";
	        }
	        return fileName.substring(Index + 1); /* Se implementa para retornar la subcadena que se 
	         											encuentra despues del punto */
	    }
	}

}