package com.example.demo.controllers;

import java.io.IOError;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Empresa;
import com.example.demo.service.EmpresaService;

import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;

@Controller
@RequestMapping("/empresa")
public class EmpresaController {
	
	@Autowired
	private EmpresaService empresaService;
	
	@GetMapping("/list")
	public String list(Model model) {
		List<Empresa> listEmpresas = empresaService.getEmpresaListAll();
		model.addAttribute("empresas", listEmpresas);
		return "empresaList";
	}
	
	@GetMapping("/register")
	public String register() {
		return "empresaRegistrar";
	}
	
	@PostMapping("/register")
	public String registerEmpresa(@RequestParam("nombreEmpresa") String nombre,
			Model model) {
		Empresa empresa = new Empresa();
		empresa.setNombre(nombre);
		empresaService.register(empresa);
		List<Empresa> listEmpresas = empresaService.getEmpresaListAll();
		model.addAttribute("empresas", listEmpresas);
		return "empresaList";
	}
	
	@GetMapping("/edit/{id}")
	public String getEmpresa(@PathVariable Long id, Model model) {
		Empresa empresa = empresaService.getEmpresaById(id);
		model.addAttribute("empresa", empresa);
		return "empresaEditar";
	}
	
	@PostMapping("/edit")
	public String updateEmpresa(@RequestParam("id") Long id,
			@RequestParam("nombreEmpresa") String nombre,
			Model model) {
		Empresa empresa = empresaService.getEmpresaById(id);
		empresa.setNombre(nombre);
		empresaService.update(empresa);
		List<Empresa> listEmpresas = empresaService.getEmpresaListAll();
		model.addAttribute("empresas", listEmpresas);
		return "empresaList";
	}
	
	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id, Model model) {
		empresaService.delete(id);
		List<Empresa> listEmpresas = empresaService.getEmpresaListAll();
		model.addAttribute("empresas", listEmpresas);
		return "empresaList";
	}
	
	
	@GetMapping("/reporte")
	public void report(HttpServletResponse response) throws JRException, 
		IOException{
		
		//  1. Acceder al reporte 
		InputStream jasperStream = 
				this.getClass().getResourceAsStream("/reportes/reportEmpresas.jasper");
		
		// 2.Preparar los datos 
		Map<String, Object> params = new HashMap<>();
		params.put("nombreUsuario", "Jorge Ventura");
		params.put("codigoEmpleado", 1212121212);
		
		//List<Empresa> listEmpresas = new ArrayList<>();
		//listEmpresas.add(new Empresa(1L, "Cibertec"));
		//listEmpresas.add(new Empresa(2L, "Coca Cola"));
		//listEmpresas.add(new Empresa(3L, "Alicorp SAC"));
		
		List<Empresa> listEmpresas = empresaService.getEmpresaListAll();
		
		JRBeanCollectionDataSource datasource = 
				new JRBeanCollectionDataSource(listEmpresas);
		
		JasperReport jasperReport = 
				(JasperReport) JRLoader.loadObject(jasperStream);
		JasperPrint jasperPrint = 
				JasperFillManager.fillReport(jasperReport, params, datasource);
		
		// 3. Configuracion 
		response.setContentType("application/x-pdf");
		response.setHeader("Content-disposition", "filename=reporte.pdf");
		
		// 4. Exportar reporte 
		final OutputStream oStream = response.getOutputStream();
		
		JasperExportManager.exportReportToPdfStream(jasperPrint, oStream);
		
	}
	
	
	
	
}
