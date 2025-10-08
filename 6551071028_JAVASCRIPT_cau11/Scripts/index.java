var a=654321;
var b;
b=a;
var m=0;
while(a != 0){
    m = m * 10 + a % 10; 
    a =Math.floor(a/10);
 }
document.write(m);