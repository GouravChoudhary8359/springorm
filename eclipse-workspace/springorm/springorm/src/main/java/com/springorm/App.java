package com.springorm;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springorm.dao.StudentDao;
import com.springorm.entities.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
      ApplicationContext con = new ClassPathXmlApplicationContext("config.xml");
           StudentDao sd =  con.getBean("studentDao",StudentDao.class); 
           
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		boolean go = true;
		while(go) {
			System.out.println("................. Welcome to my Spring orm project ................");
		System.out.println(" Press 1 for insert new student");
		System.out.println(" Press 2 for get student detail by id ");
		System.out.println(" Press 3 for get all student");
		System.out.println(" Press 4 for delete  student record ");
		System.out.println(" Press 5 update student detail ");
		System.out.println(" Press 6 for exit");
		
		try {
			  
			int input = Integer.parseInt(br.readLine()) ;
			switch(input) {
			case 1:
				  System.out.println("Enter Student Id:");
				    int uid = Integer.parseInt(br.readLine());

				    System.out.println("Enter Student Name:");
				    String uname = br.readLine();

				    System.out.println("Enter Student City:");
				    String ucity = br.readLine();

				    Student student = new Student(uid, uname, ucity);

				    int result = sd.insert(student);

				    System.out.println("Student inserted successfully with id: " + result);
				break;
			case 2:
				 System.out.println("Enter Student Id:");
				    int studentId = Integer.parseInt(br.readLine());

				    Student singleStudent = sd.getStudent(studentId);

				    if (singleStudent != null) {
				        System.out.println("--------------------------------");
				        System.out.println("Id   : " + singleStudent.getStudentId());
				        System.out.println("Name : " + singleStudent.getStudentName());
				        System.out.println("City : " + singleStudent.getStudentCity());
				        System.out.println("--------------------------------");
				    } else {
				        System.out.println("Student not found!");
				    }
				break;
			case 3:
				 List<Student> allStudents = sd.getAllStudent();

				    if (allStudents.isEmpty()) {
				        System.out.println("No students found!");
				    } else {
				        System.out.println("------- All Students -------");

				        for (Student s : allStudents) {
				            System.out.println("--------------------------------");
				            System.out.println("Id   : " + s.getStudentId());
				            System.out.println("Name : " + s.getStudentName());
				            System.out.println("City : " + s.getStudentCity());
				        }

				        System.out.println("--------------------------------");
				    }
				break;
			case 4:
				  System.out.println("Enter Student Id to delete:");
				    int deleteId = Integer.parseInt(br.readLine());

				    Student deleteStudent = sd.getStudent(deleteId);

				    if (deleteStudent != null) {
				        sd.deleteStudent(deleteId);
				        System.out.println("Student deleted successfully.");
				    } else {
				        System.out.println("Student not found!");
				    }
				break;
			case 5:
				 System.out.println("Enter Student Id to update:");
				    int updateId = Integer.parseInt(br.readLine());

				    Student oldStudent = sd.getStudent(updateId);

				    if (oldStudent != null) {

				        System.out.println("Enter New Name:");
				        String newName = br.readLine();

				        System.out.println("Enter New City:");
				        String newCity = br.readLine();

				        oldStudent.setStudentName(newName);
				        oldStudent.setStudentCity(newCity);

				        sd.updateStudent(oldStudent);

				        System.out.println("Student updated successfully.");

				    } else {
				        System.out.println("Student not found!");
				    }
				break;
			case 6:
				go = false;
				break;
					
			}
			
			
		}catch(Exception e) {
			System.out.println(" iNvalid input , try with another choice ");
			System.out.println(e.getMessage());
		}
		
		}
		
		System.out.println(" Thanks for using this application ....");
          
           
    }
}
