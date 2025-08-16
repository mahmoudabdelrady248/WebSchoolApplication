package com.eazybytes.eazyschool.controller;

import com.eazybytes.eazyschool.model.Courses;
import com.eazybytes.eazyschool.model.EazyClass;
import com.eazybytes.eazyschool.model.Person;
import com.eazybytes.eazyschool.repository.CoursesRepository;
import com.eazybytes.eazyschool.repository.EazyClassRepository;
import com.eazybytes.eazyschool.repository.PersonRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final EazyClassRepository classRepository;
    private final PersonRepository personRepository;
    private final CoursesRepository coursesRepository;
    @Autowired
    public AdminController(EazyClassRepository classRepository, PersonRepository personRepository, CoursesRepository coursesRepository){
        this.classRepository = classRepository;
        this.personRepository = personRepository;
        this.coursesRepository = coursesRepository;
    }
    @RequestMapping(value = "/displayClasses", method = RequestMethod.GET)
    public String displayClasses(Model model){
        model.addAttribute("eazyClass", new EazyClass());
        model.addAttribute("eazyClasses", this.classRepository.findAll());
        return "classes";
    }

    @RequestMapping(value = "/addNewClass", method = RequestMethod.POST)
    public String addClass(@Valid @ModelAttribute("eazyClass") EazyClass eazyClass, Errors errors){
        if(errors.hasErrors())
            return "classes";
        if(this.classRepository.save(eazyClass).getClassId() > 0)
            return "redirect:/admin/displayClasses";
        return "classes";
    }

    @RequestMapping(value = "/deleteClass")
    public String deleteClass(@RequestParam(value = "id", required = true) Integer classId){
        EazyClass eazyClass = this.classRepository.findById(classId).get();

        List<Person> persons = eazyClass.getPersons();
        for(Person person : persons){
            person.setEazyClass(null);
            personRepository.save(person);
        }

        this.classRepository.deleteById(classId);
        return "redirect:/admin/displayClasses";
    }

    @RequestMapping(value = "/displayStudents")
    public ModelAndView displayStudents(@RequestParam int classId, @RequestParam(required = false) boolean error, HttpSession httpSession, ModelAndView modelAndView){
        modelAndView.setViewName("students");
        if(error)
            modelAndView.addObject("errorMessage", "Invalid email entered !!");
        modelAndView.addObject("person", new Person());
        EazyClass eazyClass = this.classRepository.findById(classId).get();
        httpSession.setAttribute("eazyClass", eazyClass);
        modelAndView.addObject("eazyClass", eazyClass);
        return modelAndView;
    }
    @RequestMapping(value = "/addStudent")
    public String addStudent(@ModelAttribute("person") Person person, HttpSession httpSession, Errors errors){
        if(errors.hasErrors())
            return "students";
        EazyClass eazyClass = (EazyClass) httpSession.getAttribute("eazyClass");
        Person person1 = this.personRepository.findByEmail(person.getEmail());
        if(person1 == null)
            return "redirect:/admin/displayStudents?classId="+ eazyClass.getClassId() + "&error=true";
        person1.setEazyClass(eazyClass);//add foreign key
        this.personRepository.save(person1);
        return "redirect:/admin/displayStudents?classId="+ eazyClass.getClassId();
    }

    @RequestMapping(value = "/deleteStudent")
    public String deleteStudent(@RequestParam int personId, HttpSession httpSession){
        Person person = this.personRepository.findById(personId).get();
        person.setEazyClass(null);//remove foreign key
        EazyClass eazyClass = (EazyClass) httpSession.getAttribute("eazyClass");
        this.personRepository.save(person);
        return "redirect:/admin/displayStudents?classId="+ eazyClass.getClassId();
    }

    @RequestMapping("/displayCourses")
    public ModelAndView displayCourses(ModelAndView modelAndView){
        modelAndView.setViewName("courses_secure");
        //modelAndView.addObject("courses", this.coursesRepository.getByOrderByNameDesc());
        modelAndView.addObject("courses", this.coursesRepository.findAll(Sort.by("name").descending()));
        modelAndView.addObject("course", new Courses());
        return modelAndView;
    }

    @RequestMapping("/addNewCourse")
    public ModelAndView addCourses(@ModelAttribute("course") Courses course, ModelAndView modelAndView){
        modelAndView.setViewName("redirect:/admin/displayCourses");
        this.coursesRepository.save(course);
        return modelAndView;
    }

    @RequestMapping("/viewStudents")
    public ModelAndView viewStudents(@RequestParam int id, @RequestParam(required = false) boolean error, HttpSession httpSession, ModelAndView modelAndView){
        modelAndView.setViewName("course_students");
        if(error)
            modelAndView.addObject("errorMessage", "Invalid email entered !!");
        Courses course = this.coursesRepository.findById(id).get();
        httpSession.setAttribute("course", course);
        modelAndView.addObject("courses", course);
        modelAndView.addObject("person", new Person());
        return modelAndView;
    }

    @RequestMapping("/addStudentToCourse")
    public ModelAndView addStudentToCourse(@ModelAttribute("person") Person person, HttpSession httpSession, ModelAndView modelAndView){
        Courses course = (Courses) httpSession.getAttribute("course");
        Person person1 = this.personRepository.findByEmail(person.getEmail());
        if(person1 == null){
            modelAndView.setViewName("redirect:/admin/viewStudents?id=" + course.getCourseId() + "&error=true");
            return modelAndView;
        }
        person1.getCourses().add(course);
        this.personRepository.save(person1);
        modelAndView.setViewName("redirect:/admin/viewStudents?id=" + course.getCourseId());
        return modelAndView;
    }

    @RequestMapping("/deleteStudentFromCourse")
    public ModelAndView addStudentToCourse(@RequestParam int personId, HttpSession httpSession, ModelAndView modelAndView){
        Person person = this.personRepository.findById(personId).get();
        Courses course = (Courses) httpSession.getAttribute("course");
        person.getCourses().removeIf(c -> c.getCourseId() == course.getCourseId());
        this.personRepository.save(person);
        modelAndView.setViewName("redirect:/admin/viewStudents?id=" + course.getCourseId());
        return modelAndView;
    }
}
