var n=18;

function Check(a){
    if( a<2){
        return 0;
    }else if(a==2){
        return 1;
    }else{
        for(var i=2;i<=Math.sqrt(a);i++){
            if(a%i==0){
                return 0;
            }
        }
        return 1;
    }
}

function Lietke(n){
    document.write("chao");
    for (var i=2;i<=n;i++){
        if(Check(i)==1){
            document.write(i);
        }
    }
}
Lietke(n);