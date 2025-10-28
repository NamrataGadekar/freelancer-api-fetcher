package com.Service;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.Model.Budget;
import com.Model.Project;

//This Service Layer returns Model List

@Service
public class FreelancerService {

	private static final String API_URL ="https://www.freelancer.com/api/projects/0.1/projects/active/?query=java&limit=5";
	
	
	
	public List<Project> fetchJavaProjects()
	{
		RestTemplate restTemplate = new RestTemplate();
		String response=restTemplate.getForObject(API_URL, String.class);
		
		JSONObject jsonResponse=new JSONObject(response);
		JSONArray projectsArray=jsonResponse.getJSONObject("result").getJSONArray("projects");
		
		List<Project> projects=new ArrayList<>();
		
		for(int i=0;i<projectsArray.length();i++)
		{
			JSONObject obj=projectsArray.getJSONObject(i);
			Project project=new Project();
			
			project.setId(obj.getInt("id"));
			project.setTitle(obj.getString("title"));
			
			//budget Object
			if(obj.has("budget") && !obj.isNull("budget"))
			{
				JSONObject budgetjson=obj.getJSONObject("budget");
				Budget budget=new Budget();
				budget.setMinimum(budgetjson.optDouble("minimum",0));
				budget.setMaximum(budgetjson.optDouble("maximum",0));
				project.setBudget(budget);
			}
			
			project.setUrl("https://www.freelancer.com/projects/" + project.getId());
			projects.add(project);
		}
	
		return projects;
	}
	
}
