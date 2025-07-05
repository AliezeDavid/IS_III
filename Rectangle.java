//By now you know that the rectangle class is the child class and the shape is the parent class
public class Rectangle extends Shape{
    @Override
//This is where we override the get area method and it ha arguments of type
// length and breadth and they're both of type Double
    void getArea(double length, double Breadth) {
        super.getArea(length,Breadth);
        System.out.println("The area of the Rectangle is "+length * Breadth);
    }

    //Now like i said you won't be told everything in programming you should start thinking out of the box
    // especially when working with OOP questions
    //However this one of the case scenarios of wht I mean now you should know a square has 4 sides that are equal
    // hence we have a method of checking if the shape is a square now we have parameters length and breadth now
    void is_Square(double length, double Breadth){

        //So because a square has 4 sides we say if length == breadth
        // since the length & breadth of a square is equal if yes it prints else it prints the other block
        if (length == Breadth){


            System.out.println("The shape is a Square");
        }
        else{
            System.out.println("The shape is not a Square");
        }
    }
//Now this method as you can see is to resize the shape so basically that's what we have done
    //i know you are super smart so i need not tell you everything look at the code and give it logical meaning
    void shape_resize(double newlength, double newBreadth){
        double new_length = newlength;
        double new_Breadth = newBreadth;

        System.out.println("The New length and Breadth is "+new_length +"and "+new_Breadth +" respectively");
    }

    @Override
    public void  Color(String Color){
        System.out.println("The color of the shape is "+Color);
    }
}
