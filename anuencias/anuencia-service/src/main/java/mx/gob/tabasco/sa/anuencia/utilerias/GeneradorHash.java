package mx.gob.tabasco.sa.anuencia.utilerias;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.util.Base64;

import javax.xml.bind.DatatypeConverter;

public class GeneradorHash {
	
	public static final String MD5 = "MD5";
	public static final String SHA1 = "SHA-1";
	public static final String SHA256 = "SHA-256";
	public static final String SHA512 = "SHA-512";
	
	public static final String HEX = "HEX";
	public static final String BASE64 = "Base64";
	
	public GeneradorHash() {
		
	}
	
	
	/**
	 * Genera el código hash de un array de bytes, pasando como argumentos el array de bytes y el algoritmo, usando por defecto el sistema de numeración hexadecimal.
	 * 
	 * Los algoritmos disponibles: HashCode.MD5, HashCode.SHA1, HashCode.SHA256 y HashCode.SHA512.
	 * 
	 * @param pByte El array de bytes al que se le generará el código hash
	 * @param pAlgoritmo Algoritmo usado para generador el código hash
	 * @return Una cadena con el código hash generado
	 * @throws Exception java.lang.Exception en caso de generar alguna excepción en la validación de los argumentos
	 */
	public static String obtenerHashByte(byte[] pByte, String pAlgoritmo) {
		return hashByte(pByte, pAlgoritmo, HEX);
	}
	
	
	/**
	 * Genera el código hash de un array de bytes, pasando como argumentos el array de bytes, el algoritmo y sistema de numeración.
	 * 
	 * Los algoritmos disponibles: HashCode.MD5, HashCode.SHA1, HashCode.SHA256 y HashCode.SHA512.
	 * Los sistemas de numeración disponibles: HashCode.HEX y HashCode.BASE64.
	 * 
	 * @param pByte El array de bytes al que se le generará el código hash
	 * @param pAlgoritmo Algoritmo usado para generador el código hash
	 * @param pSistemaNumeracion Sistema de numeración usado para imprimir el código hash
	 * @return Una cadena con el código hash generado
	 * @throws Exception Exception java.lang.Exception en caso de generar alguna excepción en la validación de los argumentos
	 */
	private static String hashByte(byte[] pByte, String pAlgoritmo, String pSistemaNumeracion) {
		String strAlgoritmo = pAlgoritmo.trim();
		
		if (pByte == null) throw new RuntimeException("Array de byte no válido");
		
		if (strAlgoritmo.isEmpty()) throw new RuntimeException("Algoritmo no válido");
		
		if (pSistemaNumeracion.isEmpty()) throw new RuntimeException("Sistema de numeración no válido");
		
		String strHash = null;
		
		if (validarAlgoritmo(strAlgoritmo)) {
			if (validarSistemaNumeracion(pSistemaNumeracion)) {
				strHash = algoritmoHash(pByte, pAlgoritmo, pSistemaNumeracion);
			} else throw new RuntimeException("Sistema de numeración no válido");
		} else throw new RuntimeException("Algoritmo no válido");
		
		return strHash;
	}
	
	public static String obtenerHashArchivo(String pRuta, String pNombreArchivo, String pAlgoritmo, String pSistemaNumeracion) throws IOException, Exception {
		String strRuta = pRuta.trim();
		String strNombreArchivo = pNombreArchivo.trim();
		String strAlgoritmo = pAlgoritmo.trim();
		
		if (strRuta.isEmpty())
			throw new Exception("Path no válida");
		
		if (strNombreArchivo.isEmpty())
			throw new Exception("Archivo no válido");
		
		if (strAlgoritmo.isEmpty())
			throw new Exception("Algoritmo no válido");
		
		if (pSistemaNumeracion.isEmpty())
			throw new Exception("Sistema de numeración no válido");
		
		String strHash = null;
		strRuta = strRuta + "/" + strNombreArchivo;
		
		if (validarAlgoritmo(strAlgoritmo)) {
			if (validarSistemaNumeracion(pSistemaNumeracion)) {
				File archivo = new File(strRuta);
				
				if (archivo.exists()) {
					byte[] byteArchivo = Files.readAllBytes(Paths.get(strRuta));
					strHash = algoritmoHash(byteArchivo, pAlgoritmo, pSistemaNumeracion);
				} else {
					throw new Exception("El archivo no existe");
				}
			} else {
				throw new Exception("Sistema de numeración no válido");
			}
		} else {
			throw new Exception("Algoritmo no válido");
		}
		
		return strHash;
	}
	
	public static String obtenerHashArchivo(String pRutaCompleta, String pAlgoritmo, String pSistemaNumeracion) throws IOException, Exception {
		String strRutaCompleta = pRutaCompleta.trim();
		String strAlgoritmo = pAlgoritmo.trim();
		
		if (strRutaCompleta.isEmpty())
			throw new Exception("Path no válida");
		
		if (strAlgoritmo.isEmpty())
			throw new Exception("Algoritmo no válido");
		
		if (pSistemaNumeracion.isEmpty())
			throw new Exception("Sistema de numeración no válido");
		
		String strHash = null;
		
		if (validarAlgoritmo(strAlgoritmo)) {
			if (validarSistemaNumeracion(pSistemaNumeracion)) {
				File archivo = new File(strRutaCompleta);
				
				if (archivo.exists()) {
					byte[] byteArchivo = Files.readAllBytes(Paths.get(strRutaCompleta));
					strHash = algoritmoHash(byteArchivo, pAlgoritmo, pSistemaNumeracion);
				} else {
					throw new Exception("El archivo no existe");
				}
			} else {
				throw new Exception("Sistema de numeración no válido");
			}
		} else {
			throw new Exception("Algoritmo no válido");
		}
		
		return strHash;
	}
	
	/**
	 * Genera el c�digo hash de una cadena de caracteres, pasando como argumentos la cadena de caracteres, el algoritmo y sistema de numeraci�n.
	 * 
	 * Los algoritmos disponibles: HashCode.MD5, HashCode.SHA1, HashCode.SHA256 y HashCode.SHA512.
	 * Los sistemas de numeraci�n disponibles: HashCode.HEX y HashCode.BASE64.
	 * 
	 * @param pCadena La cadena de caracteres a la que se le generar� el c�digo hash
	 * @param pAlgoritmo Algoritmo usado para generador el c�digo hash del archivo
	 * @param pSistemaNumeracion Sistema de numeraci�n usado para imprimir el c�digo hash del archivo
	 * @return Una cadena con el c�digo hash generado de la cadena de caracteres
	 * @throws Exception java.lang.Exception en caso de generar alguna excepci�n en la validaci�n de los argumentos
	 */
	public static String obtenerHashCadena(String pCadena, String pAlgoritmo, String pSistemaNumeracion) throws Exception {
		return hashCadena(pCadena, pAlgoritmo, pSistemaNumeracion);
	}
	
	/**
	 * Genera el c�digo hash de una cadena de caracteres, pasando como argumentos la cadena de caracteres y el algoritmo, usando por defecto el sistema de numeraci�n hexadecimal.
	 * 
	 * Los algoritmos disponibles: HashCode.MD5, HashCode.SHA1, HashCode.SHA256 y HashCode.SHA512.
	 * 
	 * @param pCadena La cadena de caracteres a la que se le generar� el c�digo hash
	 * @param pAlgoritmo Algoritmo usado para generador el c�digo hash del archivo
	 * @return Una cadena con el c�digo hash generado de la cadena de caracteres
	 * @throws Exception java.lang.Exception en caso de generar alguna excepci�n en la validaci�n de los argumentos
	 */
	public String obtenerHashCadena(String pCadena, String pAlgoritmo) throws Exception {		
		return hashCadena(pCadena, pAlgoritmo, GeneradorHash.HEX);
	}
	
	
	public static String hashCadena(String pCadena, String pAlgoritmo, String pSistemaNumeracion) throws Exception {
		String strCadena = pCadena.trim();
		String strAlgoritmo = pAlgoritmo.trim();
				
		if (strCadena.isEmpty())
			throw new Exception("Cadena no válida");
		
		if (strAlgoritmo.isEmpty())
			throw new Exception("Algoritmo no válido");
		
		if (pSistemaNumeracion.isEmpty())
			throw new Exception("Sistema de numeración no válido");
		
		String strHash = null;
		
		if (validarAlgoritmo(strAlgoritmo)) {
			if (validarSistemaNumeracion(pSistemaNumeracion)) {
				try {
					byte[] byteCadena = strCadena.getBytes("UTF-8");
					strHash = algoritmoHash(byteCadena, pAlgoritmo, pSistemaNumeracion);
				} catch (UnsupportedEncodingException e) {
					throw new Exception("Error en el formato de codificación de caracteres Unicode e ISO");
				}
			} else {
				throw new Exception("Sistema de numeración no válido");
			}
		} else {
			throw new Exception("Algoritmo no válido");
		}
		
		return strHash;
	}
	
	private static boolean validarAlgoritmo(String pAlgoritmo) {
		boolean chk = false;
		
		if (GeneradorHash.MD5.equals(pAlgoritmo) || GeneradorHash.SHA1.equals(pAlgoritmo) || GeneradorHash.SHA256.equals(pAlgoritmo) || GeneradorHash.SHA512.equals(pAlgoritmo)) {
			chk = true;
		}
		
		return chk;
	}
	
	private static boolean validarSistemaNumeracion(String pSistemaNumeracion) {
		boolean chk = false;
		
		if (GeneradorHash.BASE64.equals(pSistemaNumeracion) || GeneradorHash.HEX.equals(pSistemaNumeracion)) {
			chk = true;
		}
		
		return chk;
	}
	
	private static String algoritmoHash(byte[] pByte, String pAlgoritmo, String pSistemaNumeracion) {
		String hashValue = null;
		
		try {
			MessageDigest messageDigest = MessageDigest.getInstance(pAlgoritmo);
			messageDigest.update(pByte);
			
			byte[] digestedBytes = messageDigest.digest();
			
			if (GeneradorHash.BASE64.equals(pSistemaNumeracion)) {
				hashValue = Base64.getEncoder().encodeToString(digestedBytes);
			} else {
				hashValue = DatatypeConverter.printHexBinary(digestedBytes);
			}
		} catch (Exception ex) {
			hashValue = null;
		}
		
		return hashValue;
	}
}
