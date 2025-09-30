package test.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import test.beans.Company;
import test.beans.Freelancer;
import test.beans.PostProject;
import test.beans.Postjob;
import test.beans.Showjobs;

public class ProjectDaoFile {
	JdbcTemplate t1;

	public JdbcTemplate getT1() {
		return t1;
	}

	public void setT1(JdbcTemplate t1) {
		this.t1 = t1;
	}

	public void registercompany(Company c1) {
	  t1.update("insert into company (name,email,number,website,password,cpassword,profilec) values ('"+c1.getName()+"','"+c1.getEmail()+"','"+c1.getNumber()+"','"+c1.getWebsite()+"','"+c1.getPassword()+"','"+c1.getCpassword()+"','"+c1.getProfilec()+"')");
		
	}


	public List<Company> logincheck(String email, String password) {
		return t1.query("select * from company where email='"+email+"'and password='"+password+"'",new RowMapper<Company>() {

			@Override
			public Company mapRow(ResultSet rs, int rowNum) throws SQLException {
                Company c1=new Company();
                c1.setId(rs.getInt(1));
                c1.setName(rs.getString(2));
                c1.setEmail(rs.getString(3));
                c1.setNumber(rs.getInt(4));
                c1.setWebsite(rs.getString(5));
                c1.setPassword(rs.getString(6));
                c1.setCpassword(rs.getString(7));
                c1.setProfilec(rs.getString(8));
                c1.setAbout(rs.getString(9));
				return c1;
			}
			
		});
		
	}

	//register company code
	public void  updatedataprofile(Company c1) {
		t1.update("update company set name='"+c1.getName()+"',email='"+c1.getEmail()+"',number='"+c1.getNumber()+"',website='"+c1.getWebsite()+"',profilec='"+c1.getProfilec()+"',about='"+c1.getAbout()+"' where id='"+c1.getId()+"'");
		
	}

	//register freelacer code
	public void registerfreelancer(Freelancer f1) {

		  t1.update("insert into freelancer (name,email,number,date,linkedin,education,profilef,charge,gender,skills,password) values ('"+f1.getName()+"','"+f1.getEmail()+"','"+f1.getNumber()+"','"+f1.getDate()+"','"+f1.getLinkedin()+"','"+f1.getEducation()+"','"+f1.getProfilef()+"','"+f1.getCharge()+"','"+f1.getGender()+"','"+f1.getSkills()+"','"+f1.getPassword()+"')");
	}

	//freelancer login detail
	public List<Freelancer> loginfreelancerdetail(String email, String password) {
		return t1.query("select * from freelancer where email='"+email+"'and password='"+password+"'",new RowMapper<Freelancer>() {

			@Override
			public Freelancer mapRow(ResultSet rs, int rowNum) throws SQLException {
                Freelancer f1=new Freelancer();
                f1.setId(rs.getInt(1));
                f1.setName(rs.getString(2));
                f1.setEmail(rs.getString(3));
                f1.setNumber(rs.getString(4));
                f1.setDate(rs.getDate(5));
                f1.setLinkedin(rs.getString(6));
                f1.setEducation(rs.getString(7));
                f1.setProfilef(rs.getString(8));
                f1.setCharge(rs.getNString(9));
                f1.setGender(rs.getNString(10));
                f1.setSkills(rs.getNString(11));
                f1.setPassword(rs.getNString(12));
              

				return f1;
			}
			
		});
		
	}

	public List<Freelancer> checkemailfreelancer(String email) {
		return t1.query("select * from freelancer where email='"+email+"'", new RowMapper<Freelancer>() {

			@Override
			public Freelancer mapRow(ResultSet rs, int rowNum) throws SQLException {
				Freelancer f1=new Freelancer();
				f1.setEmail(rs.getString(3));
				return f1;
			}
			
			
		});
	
		
	}
     
	//update freelancer details
	public void updatefprofile(Freelancer c1) {
	      t1.update("update freelancer set  name='"+c1.getName()+"',email='"+c1.getEmail()+"',number='"+c1.getNumber()+"',linkedin='"+c1.getLinkedin()+"',education='"+c1.getEducation()+"',profilef='"+c1.getProfilef()+"',charge='"+c1.getCharge()+"',skills='"+c1.getSkills()+"' where id='"+c1.getId()+"'");
		
	}

	//post job details
	public void postjobdetails(Postjob c1) {
     t1.update("insert into postjob (name,email,description,title,skills,salary,role) values ('"+c1.getName()+"','"+c1.getEmail()+"','"+c1.getDescription()+"','"+c1.getTitle()+"','"+c1.getSkills()+"','"+c1.getSalary()+"','"+c1.getRole()+"')");
		
	}

	public List<Showjobs> Getalljobsdata() {
		return t1.query("select * from postjob right join company on postjob.name=company.name where postjob.name Is NOT NULL Order BY RAND()", new RowMapper<Showjobs>() {

			@Override
			public Showjobs mapRow(ResultSet rs, int rowNum) throws SQLException {
		  Showjobs ss=new Showjobs();
		    ss.setId(rs.getInt(1));
		    ss.setProfilec(rs.getNString(16));
		    ss.setCompanyname(rs.getNString(2));
		    ss.setPosition(rs.getNString(5));
		    ss.setSkills(rs.getNString(6));
				return ss;
			}
		});
	    
		
	}

	public void postprojectdata(PostProject c1) {
     t1.update("insert into postproject (projectdes,ptitle,projectpdf, proskills,probudget,cname,cemail) values('"+c1.getProjectd()+"','"+c1.getProjectt()+"','"+c1.getProjectpdf()+"','"+c1.getProjects()+"','"+c1.getProjectb()+"','"+c1.getName()+"','"+c1.getEmail()+"')");
		
	}

	public List<PostProject> showallprojectdetail() {
		return t1.query("select * from postproject", new RowMapper<PostProject>(){

			@Override
			public PostProject mapRow(ResultSet rs, int rowNum) throws SQLException {
		     PostProject p1=new PostProject();
		     p1.setId(rs.getInt(1));
		     p1.setProjectd(rs.getString(2));
		     p1.setProjectt(rs.getString(3));
		     p1.setName(rs.getString(7));
		     p1.setProjects(rs.getString(5));
		     p1.setProjectpdf(rs.getString(4));
				return p1;
			}
			
		});
	
		
	}


	


	
}

	
