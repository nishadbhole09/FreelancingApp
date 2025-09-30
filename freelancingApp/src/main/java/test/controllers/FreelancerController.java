package test.controllers;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.tomcat.jni.File;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import test.beans.Freelancer;
import test.beans.PostProject;
import test.beans.Showjobs;
import test.dao.ProjectDaoFile;

@Controller
public class FreelancerController {
	@Autowired
	ProjectDaoFile pd;
	
	// freelancer Register
	@RequestMapping("/registerFreelancer")
	public String  registerpage() {
		return "registerFreelancer";
	}
	//freelancer login
	@RequestMapping("/loginfreelancer")
	public String loginfreelancer() {
	 return "loginfreelancer";
	}
	
	
	@RequestMapping(value="/registerfreelancerdata",method=RequestMethod.POST)
	public String registerdatafreelancer(@ModelAttribute("f1") Freelancer f1,@RequestParam("filename") MultipartFile filename,@RequestParam("email") String email,ModelMap m)throws IOException {
		
		List<Freelancer> emailfreelancer = pd.checkemailfreelancer(email);
		if(f1.getPassword().equals(f1.getCpassword()) && emailfreelancer.isEmpty()) {
		//File outload code start
		String f=filename.getOriginalFilename();
		String path="D:\\Spring Mvc\\FreelancingApp\\freelancingApp\\src\\main\\webapp\\files\\webimages";
		BufferedOutputStream bf=new BufferedOutputStream(new FileOutputStream(path+"/"+f));
		byte[] b=filename.getBytes();
		bf.write(b);
		bf.close();
		f1.setProfilef(f);
	//	file upload code end
		
		pd.registerfreelancer(f1);
		m.addAttribute("messagelogin", "Registration succesfully completed");
		return "loginfreelancer";
	}
		m.addAttribute("messageerror", "Check your password & comform password or email...");
		return "registerFreelancer";
	}
	
	//Loginpage freelancer handler
	
	@RequestMapping(value="/logindata",method=RequestMethod.POST)
	public String logindatafreelancer(@RequestParam("email") String email, @RequestParam("password") String password,ModelMap m,HttpSession s) {
		List<Freelancer> freelancerdata=pd.loginfreelancerdetail(email,password);
		if(freelancerdata.isEmpty()) {
			m.addAttribute("messagefreelancer","you Don't Have An Account or Wrong password try again...");
			return "loginfreelancer";
		}
		s.setAttribute("freelancersession", email);
		s.setAttribute("freelancerdata", freelancerdata);
	  
		return "redirect:/homefreelancer";
		
	}
	
	//Homepage Freelancer handler
	
	@RequestMapping("/homefreelancer")
	public String homefreelancer(HttpSession s1,ModelMap mm) {
		String freelancersession =(String)s1.getAttribute("freelancersession");
		if(freelancersession==null) {
			return "loginfreelancer";
		}
		
		//aa freelancer data present here
		List<Freelancer> freelancerlist=(List<Freelancer>)s1.getAttribute("freelancerdata");
		
		mm.addAttribute("freelancerkey", freelancerlist);
		return "homeFreelancer";
	}
	
	
	//Logout freelancer handler
	
	@RequestMapping("/logoutfrompage")
	public String logoutfreelancer(HttpSession ss) {
		ss.invalidate();
		return "loginfreelancer";
	}
	@RequestMapping("/fprofile")
	public String freelancerprofile(HttpSession s1,ModelMap m) {
	List<Freelancer> freelancerlist=(List<Freelancer>)s1.getAttribute("freelancerdata");
		
		m.addAttribute("freelancerdata", freelancerlist);
		return "fprofile";
	}
	
	@RequestMapping(value="/updatefreelancer",method=RequestMethod.POST)
	public String updatafreelancerprofile(@ModelAttribute("c1") Freelancer c1, @RequestParam("filename") MultipartFile filename) throws IOException {
		String f=filename.getOriginalFilename();
		String path="D:\\\\Spring Mvc\\\\FreelancingApp\\\\freelancingApp\\\\src\\\\main\\\\webapp\\\\files\\\\webimages";
		
		BufferedOutputStream bf=new BufferedOutputStream(new FileOutputStream(path+"/"+f));
        byte b[]=filename.getBytes();
         bf.write(b);
         bf.close();
         
         c1.setProfilef(f);
         pd.updatefprofile(c1);
          
		return "redirect:/logoutfrompage";
	}
	
	@RequestMapping("/Explorejobs")
	public String explorejobs(ModelMap mm) {
		List<Showjobs> showjobsdata = pd.Getalljobsdata();
		mm.addAttribute("jobsdata", showjobsdata);
		
		return "Explorejobs";
		
	}
	
	//explore project
	
	@RequestMapping("/exploreproject")
	public String exploreproject(ModelMap mm) {
		List<PostProject> showallprojectdetail = pd.showallprojectdetail();
		mm.addAttribute("projectinfo", showallprojectdetail);
		return "exploreproject";
	}

}
