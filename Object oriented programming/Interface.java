public class Interface {
    public static void main(String[] args) {
        Queen q = new Queen();
        q.moves();

        Deer d = new Deer();
        d.grass();
        d.meat();
    }
    
}

interface Harbivors{
     void grass();
}

interface Carnivor{
    void meat();
}

class Deer implements Harbivors, Carnivor{
    public void grass(){
        System.out.println("Harbivor eats grasses");
    }
    public void meat(){
        System.out.println("eats meats alsoo");
    }
}

interface Chessplayer{
    void moves();
}

class Queen implements Chessplayer{
    public void moves(){
        System.out.println("left, right, up, down, diagonal");
    }
}
class Rook implements Chessplayer{
    public void moves(){
        System.out.println("left, right, up, down");
    }
}
class King implements Chessplayer{
    public void moves(){
        System.out.println("left, right, up, down, diagonal(by 1 step)");
    }
}

