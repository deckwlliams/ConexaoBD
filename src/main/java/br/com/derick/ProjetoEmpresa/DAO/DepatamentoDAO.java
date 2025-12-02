package br.com.derick.ProjetoEmpresa.DAO;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import br.com.derick.ProjetoEmpresa.model.Departamento;

public interface DepatamentoDAO extends CrudRepository<Departamento, Integer>{
	
	
	
public List<Departamento> findByOrderByNome();
public List<Departamento> findByOrderByNumeroIdDesc();

}
