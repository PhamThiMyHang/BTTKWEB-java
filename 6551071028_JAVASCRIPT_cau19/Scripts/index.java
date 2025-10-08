var Tgoc=2500000;
var L=0.05;
var n=5;
var temp=n;
var T=Tgoc;
while(temp>0){
    T=T+L*T;
    temp=temp-1;
}
document.write("So tien phai tra sau "+n+"nam la: "+T);