var now=new Date()
var ngay="";
ngay="Ngay: "+now.getDate();
ngay=ngay + "/"+now.getMonth();
ngay=ngay+"/"+now.getFullYear();
var Gio;
Gio="Gio: "+ now.getHours();
Gio=Gio+":"+now.getMinutes();
Gio=Gio+":"+now.getSeconds();
document.write(ngay + Gio);
alert((ngay +" "+ Gio));