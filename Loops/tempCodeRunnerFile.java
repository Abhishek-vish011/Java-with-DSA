 boolean isPrime = true;
        for(int i=2;i<=n-1;i++){
            if(n%i==0){
               isPrime = false;
               break;
            }
        }
        if(isPrime==true){
            System.out.print( n+" Prime Number");
        }else{
             System.out.print(n+" Not Prime Number");
        }