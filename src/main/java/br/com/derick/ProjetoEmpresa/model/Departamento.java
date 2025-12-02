package br.com.derick.ProjetoEmpresa.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_departamento")
public class Departamento {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_depto")
	private int numeroId;
	
	public int getNumeroId() {
		return numeroId;
	}
	public void setNumeroId(int numeroId) {
		this.numeroId = numeroId;
	}
	
	@Column(name = "nome_depto", length = 50, nullable = false)
	private String nome;

	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	

}
