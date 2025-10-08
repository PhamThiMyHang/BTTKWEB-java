var n=11011011;
var i=0;
var s=0;
var temp=n;
while(n!=0){
    s=s+(n%10)*Math.pow(2,i);
    n=Math.floor(n/10);
    i++;
}
document.write(s);