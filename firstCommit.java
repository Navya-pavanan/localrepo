 class Rect
{
int length;
int breadth;
Rect()
{
    length=10;
    breadth=2;
}
Rect(int length,int breadth)
{
    this.length=length;
    this.breadth=breadth;
}
int calcArea()
{
    int area=length*breadth;
    return area;
}
}

/*  class Room extends Rect
{
  int hieght;
    Room()
    {
        super();
        hieght=2;
    }
    int calcVolume()
    {
        int vol=length*hieght*breadth;
        return vol;
    }
    Room(int x,int y,int z)
    {
        super(x,y);
        hieght=z;
    }
}
*/
public class Rectangle 
{   
    public static void main(String[] args) 
    {
     Rect r1 =new Rect();
     Rect r2 =new Rect(2,5);
           
   // Room r1=new Room();
  //  Room r2=new Room(2,3,4);
    System.out.println("the area is"+r1.calcArea());
    System.out.println("the area is"+r2.calcArea());
   // System.out.println("the volume is"+r2.calcVolume());
    }
}
