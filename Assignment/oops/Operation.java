public class Operation{
    public static void main(String args[]){
         Complex c = new Complex(4, 5);
         Complex d = new Complex(6, 7);

         Complex e = Complex.Sum(c, d);
         Complex f = Complex.Diff(c, d);
         Complex g = Complex.Product(c, d);

         e.printComplex();;
         f.printComplex();
         g.printComplex();
    }
}

class Complex{
    int real;
    int img;

    public Complex(int r, int i){
        real = r;
        img = i;
    }
   
    public static Complex Sum(Complex a, Complex b){
        return new Complex((a.real+b.real), (a.img+b.img));
    }
    public static Complex Diff(Complex a, Complex b){
        return new Complex((a.real-b.real), (a.img-b.img));
    }
    public static Complex Product(Complex a, Complex b){
        return new Complex(((a.real*b.real)-(a.img*b.img)), ((a.real*b.real)+(a.img*b.img)));
    }

    public void printComplex(){
        if(real == 0 && img!=0){
            System.out.println(img+"i");
        }else if(img == 0 && real!=0){
            System.out.println(real);
        }else{
            System.out.println(real+"+"+img+"i");
        }
    }

}