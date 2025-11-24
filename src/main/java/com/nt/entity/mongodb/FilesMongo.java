package com.nt.entity.mongodb;



import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;
@Document(collection = "files_tbl")
public class FilesMongo {

	@Id
	private String id;
	private String fileName;
	private String filtype;
	private byte[] data;
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getFiltype() {
		return filtype;
	}
	public void setFiltype(String filtype) {
		this.filtype = filtype;
	}
	public byte[] getData() {
		return data;
	}
	public void setData(byte[] data) {
		this.data = data;
	}
	
	
}
