package test.controllers;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.view.RedirectView;

import test.beans.Company;
import test.beans.PostProject;
import test.beans.Postjob;
import test.dao.ProjectDaoFile;

@Controller
public class CompanyController {
	
	@Autowired
	private ProjectDaoFile pd;
	
	//Register Mapping
	@RequestMapping("/registerCompany")
	public String Registerpage() {
		return "registerCompany";
		
	}
	
	//login Mapping
	@RequestMapping("/loginCompany")
	public String loginCompany() {
		return "loginCompany";
	}
	
	//RegisterMapping and Handler
	
	@RequestMapping(value="/registerCompany",method=RequestMethod.POST)
	public String registerCompany(@ModelAttribute("c1") Company c1,@RequestParam("filename") MultipartFile filename,ModelMap m) throws IOException {
		
		if(c1.getPassword().equals(c1.getCpassword())) {
		    
			//file upload code start
		// for file name
		String f=filename.getOriginalFilename();
		//for file storage
		String path="D:\\Spring Mvc\\FreelancingApp\\freelancingApp\\src\\main\\webapp\\files\\webimages";
		
		//concat of filename and file storage
		BufferedOutputStream bf=new BufferedOutputStream(new FileOutputStream(path+"/"+f));
		
		byte b[]=filename.getBytes();
		bf.write(b);
		bf.close();
		
		c1.setProfilec(f);
		pd.registercompany(c1);
		
		m.put("registerMassege", "Registration Successfully Completed ...!");
		
		return "loginCompany";
		}
		m.put("registererror", "Somthing Went Wrong ...!");
		return "registerCompany";
		}
	
	//Login handler mapping
	@RequestMapping(value="/loginCompany",method=RequestMethod.POST)
	 public String loginHandler(@RequestParam("email") String email, @RequestParam("password") String password,ModelMap m,HttpSession h1) {
		//Company data present
		List<Company> companydata=pd.logincheck(email,password);

		if(companydata.isEmpty()) {
			
			m.put("loginerror", "Somthing Went Wrong ...!");

			return "loginCompany";
		}
		h1.setAttribute("SessionData",email);
		h1.setAttribute("Companydata", companydata);
		
		return "redirect:/homeCompany";
	 }
	
//	//home company mapping
	@RequestMapping("/homeCompany")
	public String homeCompany(HttpSession h1, ModelMap mm) {
		String sessionKey=(String)h1.getAttribute("SessionData");
		if(sessionKey==null) {
			return "loginCompany";
		}
		
		//companydata
     List<Company> companydatalist =(List<Company>) h1.getAttribute("Companydata");
    mm.addAttribute("companykey", companydatalist);
		return "homeCompany";
	}
	@RequestMapping("/logoutCompany")
	public String logoutCompany(HttpSession h1) {
		h1.invalidate();
		return "loginCompany";
	}
	@RequestMapping("/profilec")
	public String companyProfile(HttpSession h1,ModelMap mm) {
	     List<Company> companydatalist =(List<Company>) h1.getAttribute("Companydata");
	     mm.addAttribute("companykey", companydatalist);
		return "profilec";
		
	}
	@RequestMapping(value="/updateprofilec",method=RequestMethod.POST)
	public String updateprofile(@ModelAttribute("c1") Company c1,@RequestParam("filename") MultipartFile filename, ModelMap mm) throws IOException  {
		String f=filename.getOriginalFilename();
		//for file storage
		String path="D:\\Spring Mvc\\FreelancingApp\\freelancingApp\\src\\main\\webapp\\files\\webimages";
		
		//concat of filename and file storage
		BufferedOutputStream bf=new BufferedOutputStream(new FileOutputStream(path+"/"+f));
		
		byte b[]=filename.getBytes();
		bf.write(b);
		bf.close();
		
		c1.setProfilec(f);
		pd.updatedataprofile(c1);
		mm.addAttribute("profilem","Profile is Sucessfully Updated Login Now");
		return "loginCompany";
	}
	
	@RequestMapping("/postjob")
	public String postjobpage(HttpSession h1,ModelMap mm) {
		 List<Company> companydatalist =(List<Company>) h1.getAttribute("Companydata");
	     mm.addAttribute("companykey", companydatalist);
		return "postjob";
	}
    @RequestMapping(value="/postjobb",method=RequestMethod.POST)
	public String postjobdata(@ModelAttribute("c1") Postjob c1) {
		 pd.postjobdetails(c1);
		 return  "postjob";
	}
    
    
    @RequestMapping("/postproject")
    public String postproject(HttpSession s1,ModelMap mm) {
    	List<PostProject> companydatalist = (List<PostProject>) s1.getAttribute("Companydata");
    	mm.addAttribute("companykkey", companydatalist);
    	return "postproject";
    	
    }
    
    @RequestMapping(value="/postproject",method=RequestMethod.POST)
    public String postProjectdetails(@ModelAttribute("c1") PostProject c1,@RequestParam("filename") MultipartFile filename) throws IOException {
    
    	String f=filename.getOriginalFilename();
    	
    	String path="D:\\\\Spring Mvc\\\\FreelancingApp\\\\freelancingApp\\\\src\\\\main\\\\webapp\\\\files\\\\webimages";
    	
    	BufferedOutputStream bf=new BufferedOutputStream(new FileOutputStream(path+"/"+f));
    	
    	byte[] b=filename.getBytes();
    	bf.write(b);
    	bf.close();
    	
    	c1.setProjectpdf(f);
    	pd.postprojectdata(c1);
    return "postproject";
	
		
	}
}


