package college;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CollegeManagement {
    public static void main(String[] args) {

        List<Student> studentList = Stream.of(
                new Student("Ramesh",3,"A","CSE",91f),
                new Student("Suresh",3,"A","CSE",92f),
                new Student("Rajesh",3,"A","CSE",93f),
                new Student("Harish",3,"A","CSE",54f),
                new Student("Kamalesh",3,"A","CSE",25f),
                new Student("Rajiv",3,"A","ECE",86f),
                new Student("Aarav",3,"A","ECE",87f),
                new Student("Diya",3,"A","ECE",98f),
                new Student("Rohan",3,"A","ECE",97f),
                new Student("Meera",3,"A","ECE",62f),
                new Student("Arjun",3,"A","AIDS",74f),
                new Student("Kavya",3,"A","AIDS",93f),
                new Student("Ishan",3,"A","AIDS",69f),
                new Student("Ananya",3,"A","AIDS",42f),
                new Student("Vihaan",3,"A","AIDS",93f),
                new Student("Sanvi",3,"A","CSBS",72f),
                new Student("Aditya",3,"A","CSBS",82f),
                new Student("Pranav",3,"A","CSBS",94f),
                new Student("Ishita",3,"A","CSBS",60f),
                new Student("Nisha",3,"A","CSBS",83f))
                .collect(Collectors.toList());



        Map<String,String> topperByDepartment = studentList.stream()
                .collect(Collectors.groupingBy(
                        s->s.getDepartment(),
                        Collectors.collectingAndThen(
                                Collectors.maxBy((s1,s2)->Float.compare(s1.getPercentage(), s2.getPercentage())),
                                s -> s.get().getStudentName())));

        System.out.println("Toppers By Department : " +topperByDepartment);
    }
}
