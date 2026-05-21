package com.company;

import net.datafaker.Faker;
import net.datafaker.providers.base.Name;
import org.json.JSONArray;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.DoublePredicate;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        // task1
        task1();

        // task2
        task2();

        // task3
        task3();

        // task_4
        try {
            task4();
        } catch (URISyntaxException | IOException | InterruptedException e) {
            e.printStackTrace();
        }

        // task5
        task5();

        //task6
        task6();

        // task7
        task7();

    }

    public static void task1(){
        int[] arr = {1, -2, 3, -4, -5, 6, 7, -8, 9, -10, 11, -12, -13};

        // bu yerda int primitive type bilan ishlayotkanimiz uchun IntPredicate ishlatyapmiz sababi yengil ishlaydi
        // agar generic type bo'lsa Predicate<T> shunaqasini ishlatsak bo'ladi
        // va xarxil shart bervorsak bo'ladi man 0 dan katta qilganman
        IntPredicate predicate = n -> n > 0;

        System.out.println(myTest(arr, predicate));
    }

    public static int myTest(int[] arr, IntPredicate intPredicate) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (intPredicate.test(i)) sum += arr[i];
        }
        return sum;
    }

    public static void task2() {
        StringToInt stringToInt1 = str -> Integer.parseInt(str); // lambda expression version
        StringToInt stringToInt2 = Integer::parseInt; // method reference version version

        String num = "123";
        System.out.println(stringToInt1.toInt(num));
        System.out.println(stringToInt2.toInt(num));
    }

    public static void task3() {
        List<Employee> employees = getEmployees();
        // inner task1
        // very old
        employees.stream().collect(Collectors.groupingBy(Employee::getPosition)).forEach((department, employeeList) -> {
            System.out.print(department + " >>> ");
            employeeList.stream().max(Comparator.comparingInt(Employee::getAge)).ifPresent(System.out::println);
        });
        System.out.println("---------------------------------------------");
        // very young
        employees.stream().collect(Collectors.groupingBy(Employee::getPosition)).forEach((department, employeeList) -> {
            System.out.print(department + " >>> ");
            employeeList.stream().min(Comparator.comparingInt(Employee::getAge)).ifPresent(System.out::println);
        });

        // inner task2
        employees.stream().collect(Collectors.groupingBy(Employee::getPosition)).forEach((department, employeeList) -> {
            System.out.println(department + " >>> ");
            employeeList.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).forEach(employee -> System.out.println("\t\t\t" + employee));
        });

        //inner task3
        employees.stream().filter(employee -> employee.getAge() > 40).sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(3).forEach(System.out::println);

    }

    public static void task4() throws URISyntaxException, IOException, InterruptedException {
        HttpClient httpClient = HttpClient.newHttpClient();

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(new URI("https://cbu.uz/uz/arkhiv-kursov-valyut/json/"))
//                    .header("Application-Json", "text/json")
                    .GET()
                    .build();


        HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        System.out.println("status code: " + httpResponse.statusCode());
        JSONArray jsonArray = new JSONArray(httpResponse.body());
        jsonArray.forEach(System.out::println);
        httpClient.close();
    }

    public static void task5() {
        System.out.println("""
                
                Functional interface bu ichida faqat 1 ta abstract method bo'lgan interfacega aytiladi
                @FunctionalInterface anatatsiyasi shuning uchun qo'yiladi, yani ichida 1tadan ko'p abstarct method yoza olmasligi uchun
                
                Lambda expression esa shu abstract methodga body qism yozish uchun ishlatiladi sintaksisi quyidagicha
                () -> {} bu yerda () qavslar ichiga abstract method parametriga beriladigan qiymatlar yoziladi
                {} bu qavslar ichiga esa abstract method body qismi yoziladi
                
                Functional interface ni biz 1 ta methodga xar xil vazifa bajartirish uchun ishlatamiz, yani uning nima ish qilishini
                body qismga yozib yuborsak bo'ladi va boshqa joydan yana boshqa vazifa bajarish uchun ham ishlatuvrsak bo'ladi
                
                
                """);

        // example
        Predicate<String> predicate = str -> str.length() > 5;
        // Predeicate dgan interface bor biz uni bron nimani tekshirish uchun ishlatamiz
        // bu yerda kirib kelgan str ni length 5 dan katta bo'lsa tru qaytaradigan qilganmiz

        Consumer<Employee> consumer = employee -> System.out.println(employee);
        // Consumer dagni ham bor bu nimadir qabul qilib xech narsa qaytarmaydi shunaqa dabom eturadi

        // Primitive functional interface lar bor ular generic bo'lmaydi faqat primitive type lar bilan ishlash uchun ishlatiladi
        DoublePredicate predicate1 = num -> num > 1000;
        // DoublePredicate bizga double qiymat bilan ishlash uchun ishlatiladi
        // shunga o'xshash IntPredicate ham bor int type uchun va h.k keturadi
    }

    public static void task6() {
        System.out.println("""
                Stream API da Intermediate operation bu to'plamni streamga o'tkarib keyin bajariladigan amallarga aytiladi
                ular bir nechta bo'lishi mumkin
                
                Terminal operation esa oqimni tugatadigan operationlar bu operatsiyadan keyin intermediate operation bajarib bo'lmaydi
                bu operatsiyala ko'pincha oxirida bizga eng katta nimadr yoki engkichin nmadir yoki nmadrlani yig'indisi kerak bo'lib qolganda ishlatiladi
                
                bulardan keyin intermediate operation bajarib bo'lmasligini sababi terminal operation ishlatilgandan keyin bizga 1 ta qiymat qaytadi qandadr oqim emas 
                
                """);
    }

    public static void task7() {
        System.out.println("""
                Annotations bu compliatorga ogohlantirish yoki belgi berish yoki malumot berish uchun ishlatiladi
                Annotatsiyala yoniga @ qo'yib yoziladi @Example
                masalan @Override dgani bor bu method ustiga qo'yiladi va bu method override bo'lyapti deb compilatorga aytadi
                
                @FunctionalInterface dgani bor bu esa interface ichida 1 ta abstarct method bo'lishini taminlab beradi
                2ta yozsak qizil ko'rsatib qo'yadi va run bo'lmaydi.
                
                @Getter va @Setter degan lari bor bular lombok kutubxonasi orqali keladi bularni class tepasiga qo'ysak
                class ichidagi barcha field larga getter va setter lar yozildi degani
                agar field tepasiga qo'ysak faqat o'sha field ga tegishli degani
                
                @AllArgsConstructor -> barcha qiymatlari bor contstructor bor degani
                @NoArgsConstructor -> qiymat qabul qilmaydigan constructor bor degani
                @Builder -> bu esa builder methodi yozildi degani
                @ToString -> toString() methodi yozildi degani
                
                va bularni ichiga qiymat bersak ham bo'ladi
                masalan @ToString(exclude = {"id"}) exclude yozib array beramiz va ichida field nomlarini yozsak shu field lar chiqmaydi
                @ToString(of = {"fullName", "age"}) of ham array qabul qiladi va faqat ichida yozilgan field lar chiqsin degani
                
                bularni ko'pchiligi qo'shimcha kutubxonalar orqali keladi masalan lombok va keyinchali spring framework da ham kerakli annotatsiyalar bor.
                """);
    }

    public static List<Employee> getEmployees() {
        List<Employee> employeeList = new ArrayList<>();
        Faker faker = new Faker();
        for (int i = 0; i < 500; i++) {
            Name name = faker.name();
            Random random = new Random();
            String gender = "MALE";
            if (random.nextBoolean()) gender = "FEMALE";
            Employee employee = new Employee(UUID.randomUUID().toString(), name.fullName(), random.nextInt(18, 50), faker.job().position(), random.nextDouble(1000, 6000), gender);
            employeeList.add(employee);
        }
        return employeeList;
    }
}