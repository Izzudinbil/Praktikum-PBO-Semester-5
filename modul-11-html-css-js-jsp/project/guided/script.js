var a;
var nama = 'Budi';
nama = 1;

var data = ['satu', 2, true];
var arr2 = [[1, 2], ['satu', 'dua']];

data[2];
arr2[1][0];
data[10];

data.push('d');
data.pop();
data.length;

var objek_kosong = {}; 
var mobil = {  
    "warna-badan": "merah",  
    "nomor-polisi": "BK1234AB" 
};

var jadwal = { 
  platform: 34, 
  telah_berangkat: false, 
  tujuan: "Medan", 
  asal: "Jakarta"  
};

var jadwal = {     
    platform: 34,      
    telah_berangkat: false,      
    asal: { 
            kode_kota: "MDN", 
            nama_kota: "Medan", 
            waktu: "2013-12-29 14:00"  
        },      
    tujuan: { 
            kode_kota: "JKT", 
            nama_kota: "Jakarta", 
            waktu: "2013-12-29 17.30"  
            }  
}; 

mobil["warna-badan"];
jadwal.platform;

mobil["warna-badan"] = "pink";
mobil["warna-badan"];

/* ---------- Menampilkan hasil ke console dan ke halaman ---------- */
console.log("a =", a);
console.log("nama =", nama);
console.log("data =", data);
console.log("arr2 =", arr2);
console.log("data.length =", data.length);
console.log("mobil =", mobil);
console.log("jadwal =", jadwal);

var barisOutput = [
    "a            = " + a,
    "nama         = " + nama,
    "data         = " + JSON.stringify(data),
    "arr2         = " + JSON.stringify(arr2),
    "data[2]      = " + data[2],
    "arr2[1][0]   = " + arr2[1][0],
    "data[10]     = " + data[10],
    "data.length  = " + data.length,
    "mobil        = " + JSON.stringify(mobil),
    "jadwal.platform         = " + jadwal.platform,
    "jadwal.telah_berangkat = " + jadwal.telah_berangkat,
    "jadwal.asal.nama_kota   = " + jadwal.asal.nama_kota,
    "jadwal.tujuan.nama_kota = " + jadwal.tujuan.nama_kota
].join("\n");

var panel = document.createElement("pre");
panel.id = "output-js";
panel.textContent = "Output script.js\n" + barisOutput;
panel.style.cssText = "background:#1e1e1e;color:#d4d4d4;border:1px solid #444;" +
    "padding:12px 16px;margin:20px;font-family:Consolas,monospace;" +
    "font-size:13px;line-height:1.5;white-space:pre-wrap;word-break:break-word;";
document.body.appendChild(panel);
