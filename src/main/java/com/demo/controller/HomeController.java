package com.demo.controller;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.demo.model.Question;

import jakarta.servlet.http.HttpSession;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Controller
public class HomeController {

ChatClient  chatClient;
   HomeController(ChatClient.Builder build)
   {
	   this.chatClient=build.build();
   }

	@GetMapping("/")
	public String home(ModelMap model,HttpSession session)
	{
		String s1="""
				give output  in row json form
				generate random 5 java question
				do not use any  extra thing why ,how , is
				do not  any extra things apart from question and answers
				 give output in true false only ,change line after one  line
				CRITERIA :
				 output give in raw  valid raw json
				 do not add any extra things like intoduction
				 do not include markdown
				 do not add any extra teext before and after json

				    question answer would be acording to  given  instruction
				   1, "qno":(Integer donot skip any question from 1 to 5)
				   2, "question":(String)
				   3,"ans":(boolean)

				 and output would we like that
				 example
				 [
				 {
				 "qno" : 1,
				 "question" :"java is pure object oriented programming"?,
				 "ans": false
				}
				]
				"""
				 ;

	String s12=	chatClient.prompt(s1).call().content();
	ObjectMapper mapper=new ObjectMapper();
  List<Question> list=	mapper.readValue(s12,new TypeReference <List<Question>>(){});
  session.setAttribute("current_Question",list);
  session.setAttribute("count", 0);

  model.addAttribute("current_Question",list.get(0));
	System.out.println(s12);
		return "question";

	}
	@GetMapping("/next")
	public String  home2(ModelMap model,HttpSession session,@RequestParam("a1") boolean aiAns)
	{

		 List<Question> list=(List<Question>)session.getAttribute("current_Question");
		 int count=(int) session.getAttribute("count");
		 list.get(count).setUserAns(aiAns);
		 
		 if(aiAns==list.get(count).isAns())
		  {
			 list.get(count).setMarks(1);
		  }
		 if(count==4)
		 {
			 int c=0;
			 for(Question q:list)
			 {
				 c=c+q.getMarks();
			 }
			 model.addAttribute("total",c);
			 return "result";
		 }
		 session.setAttribute("count",++count);
		 model.addAttribute("current_Question",list.get(count));
		 return "question";
	}

}
