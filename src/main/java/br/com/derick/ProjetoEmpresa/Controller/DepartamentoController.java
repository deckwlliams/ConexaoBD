package br.com.derick.ProjetoEmpresa.Controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.derick.ProjetoEmpresa.DAO.DepatamentoDAO;
import br.com.derick.ProjetoEmpresa.model.Departamento;

@RestController
public class DepartamentoController {
	
	@Autowired
	private DepatamentoDAO dao;
	
	@GetMapping("/departamento")
	public ArrayList<Departamento>recuperarAll(){
		ArrayList<Departamento> lista;
		//lista = (ArrayList<Departamento>)dao.findAll();
		lista = (ArrayList<Departamento>)dao.findByOrderByNome();
		return lista;
	}

}
