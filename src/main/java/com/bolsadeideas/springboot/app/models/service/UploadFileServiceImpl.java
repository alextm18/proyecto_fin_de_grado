package com.bolsadeideas.springboot.app.models.service;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.FileSystemUtils;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadFileServiceImpl implements IUploadFileService {

	private final static String UPLOADS_FOLDER = "uploads";

	@Override
	public Resource load(String filename) throws MalformedURLException {
		Path pathFoto = getPath(filename);
		Resource recurso = null;

		recurso = new UrlResource(pathFoto.toUri());
		if (!recurso.exists() || !recurso.isReadable()) {
			throw new RuntimeException("Error: no se puede cargar la imagen: " + pathFoto.toString());
		}

		return recurso;
	}

	@Override
	public String copy(MultipartFile file) throws IOException{
		
	String uniqueFilname = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
	Path rootPath = getPath(uniqueFilname);
	
	//try {
		/*
			byte[] bytes = foto.getBytes();
			Path rutaCompleta = Paths.get(rootPath + "//" + foto.getOriginalFilename());
			Files.write(rutaCompleta, bytes);
		*/
	Files.copy(file.getInputStream(), rootPath);
		
		//flash.addFlashAttribute("info","Has subido correctamente '" + uniqueFilname + "'");
		//cliente.setFoto(uniqueFilname);
	
		//} catch (IOException e) {
		// TODO Auto-generated catch block
		//e.printStackTrace();
	//}

		return uniqueFilname;
	}

	@Override
	public boolean delete(String filename) {
		
		Path rootParh = getPath(filename);
		File archivo = rootParh.toFile();

		if (archivo.exists() && archivo.canRead()) {
			if (archivo.delete()) {
				return true;
			}
		}
		return false;
	}

	public Path getPath(String filename) {
		return Paths.get(UPLOADS_FOLDER).resolve(filename).toAbsolutePath();
	}

	@Override
	public void deleteAll() {
		FileSystemUtils.deleteRecursively(Paths.get(UPLOADS_FOLDER).toFile());
	}

	@Override
	public void init() throws IOException {
		Files.createDirectory(Paths.get(UPLOADS_FOLDER));
		
	}
}
