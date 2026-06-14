package com.example.sampleProject1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyFirst{
    @GetMapping("/hello/{name}")

    public String sampleMethod(@PathVariable String name){
        return "Hii "+name;
    }
}

@RestController
class Add{
    @GetMapping("add/{num1}/{num2}/{name}")

    public String addNum(@PathVariable int num1, @PathVariable int num2, @PathVariable String name){
        String name1=name.toLowerCase();

        if(name1.equals("addition")){
            return "Addition result is: "+ (num1+num2);
        }else if(name1.equals("subtraction")){
            return "Subtraction result is: "+ (num1-num2);
        }else if(name1.equals("multiplication")){
            return "multiplication result is: "+ (num1*num2);
        }else{
            return "division result is: "+ (num1/num2);
        }
    }

    @GetMapping("sub/{n1}/{n2}")

    public String subNum(@PathVariable int n1, @PathVariable int n2){
        int res=n1-n2;
        return "Subtraction result is: "+ res;
    }

    @GetMapping("name/{name1}")

    public String name(@PathVariable String name1){
        String n=name1.toLowerCase();
        if(n.equals("leelavathy")){
            return "This is my name";
        }else{
            return "This is not my name";
        }
    }


    // git remote add origin https://github.com/Leela-28d/SpringBasics.git


    @GetMapping("/cal/oddEven/{a}/{b}")

    public String oddEven(@PathVariable int a, @PathVariable int b){
        int res=a+b;
        if(res%2!=0){
            return "Sum: ODD";
        }else{
            return "Sum: EVEN";
        }
    }


    @GetMapping("/climate/{c}")

    public String checkClimate(@PathVariable int c){
        if(c<0){
            return "Shivering";
        }else if(c>=0 && c<15){
            return "Chill";
        }else if(c>=15 && c<24){
            return "Happy";
        }else if(c>=24 && c<30){
            return "Towards Hot";
        }else if(c>=30 && c<32){
            return "Hotter";
        }else{
            return "OMG!!";
        }
    }

    @GetMapping("/intro/{name}/{city}/{course}")

    public String intro(@PathVariable String name, @PathVariable String city, @PathVariable String course){
        return "Hello, I am "+name+" from "+city+", Welcome to "+course;
    }

}

@Controller
class A{
    @GetMapping("/hello")
    @ResponseBody

    public String sayHello(){
        return "<center><h1>Hello Everyone...!</h1></center><br>" +
                "<center><p>This is my first Spring Application..</p></center>" +
                "<center><img src='https://i.pinimg.com/1200x/21/3b/b8/213bb8895993d9d1c0cd42127b09666d.jpg' width=40%><center>";
    }

}



@RestController
class B{
    @GetMapping("/hellooo")
//    @ResponseBody

    public String sayHello(){
        return "<center><h1>Hello Everyone...!</h1></center><br>" +
                "<center><p style='color:blue; font-family:cursive;'>This is my first Spring Application..</p></center>" +
                "<center><img src='https://i.pinimg.com/1200x/21/3b/b8/213bb8895993d9d1c0cd42127b09666d.jpg' width=40%><center>";
    }
}


//---------------------------------------------------------------------------
@Controller

class Sample{
    @GetMapping("samplePage")
    @ResponseBody

    public String Sam(){
        return "<style> *{font-family:cursive; } button{border-radius:30px; background-color:yellow; }</style>"+
                 "<center><h1>Welcome to my Website Guyzz</h1></center>" +
                "<center><img id='image' src='penguin.jpg' width=20%></center><br>"+
                "<center><button onclick='dance()'>Dance penguin</button></center>" +
                "<center><video id='dancePen' width=600 muted playsinline style='display:none;'><source src='/dance_vdo.mp4' type='video/mp4'></video></center>"+
                "<script>function dance(){let vdo=document.getElementById('dancePen'); let img=document.getElementById('image'); img.style.display='none';vdo.style.display='block'; vdo.play(); }</script>";
    }
}
//----------------------------------------------------------------


@RestController

class CalC{
    @GetMapping("/calc/{a}/{b}")
    public String calC(@PathVariable int a,@PathVariable int b){
        StringBuilder sb=new StringBuilder();

        sb.append("Addition ").append(a+b).append("\n");
        sb.append("Subtraction ").append(a-b).append("\n");
        sb.append("Multiplication ").append(a*b).append("\n");
        if(b!=0){
            sb.append("Quotient ").append(a/b).append("\n");
            sb.append("Remainder ").append(a%b).append("\n");
        }else{
            sb.append("Quotient division by 0 not allowed.\n");
            sb.append("Remainder division by 0 not allowed.\n");
        }
        return "<pre>"+sb.toString()+"</pre>";
        //<pre> is used to preserve the format in which the above
        //strings are being appended to the string builder(that "\n" new linefeed)
    }
}