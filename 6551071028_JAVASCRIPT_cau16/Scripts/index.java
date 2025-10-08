var HinhTru= new Object();
HinhTru.radius=10;
HinhTru.height=15;
document.write("The tich hinh tru: "+eval("3.14*Math.pow(HinhTru.radius,2)*HinhTru.height")+"<br>");
HinhTru.height=30;
document.write("Dien tich xung quanh: "+eval("2*3.14*Math.pow(HinhTru.radius,2)+3.14*HinhTru.height*HinhTru.radius")+"<br>");