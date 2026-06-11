#include <Wire.h>
#include <LiquidCrystal_I2C.h>
#include <Servo.h>
LiquidCrystal_I2C lcd(0x27, 16, 2);
const int pinApiDigital = 2;
const int pinGetar = 3;	
const int pinSensorGas = A0;
const int pinBuzzer = 7;
const int pinTrig = 8;
const int pinEcho = 9;
const int pinServo = 11;
const int pinIRKeluar = 10;
const int pinLED = 13;
const int ambangGas = 350;
int kuotaMaksimal = 3;
int jumlahKendaraan = 0;
bool pintuTerbuka = false;
Servo servoPintu;
long bacaJarakUltrasonik() {
  digitalWrite(pinTrig, LOW);
  delayMicroseconds(2);
  digitalWrite(pinTrig, HIGH);
  delayMicroseconds(10);
  digitalWrite(pinTrig, LOW);
  long durasi = pulseIn(pinEcho, HIGH);
  long jarak = (durasi * 0.034) / 2;
  return jarak;
}
void bukaPintuPelan() {
  for (int posisi = 0; posisi <= 90; posisi += 2) {
    servoPintu.write(posisi);
    delay(20);
  }
  pintuTerbuka = true;
  lcd.setCursor(0, 1);
  lcd.print("Pintu Terbuka   ");
  Serial.println("Palang pintu terbuka");
}
void tutupPintuPelan() {
  for (int posisi = 90; posisi >= 0; posisi -= 2) {
    servoPintu.write(posisi);
    delay(20);
  }
  pintuTerbuka = false;
  lcd.setCursor(0, 1);
  lcd.print("Pintu Tertutup  ");
  Serial.println("Palang pintu tertutup");
}
void perbaruiLCD() {
  lcd.setCursor(0, 0);
  lcd.print("Kendaraan: ");
  lcd.print(jumlahKendaraan);
  lcd.print("/"); 
  lcd.print(kuotaMaksimal);
}
void bacaSensorKeamanan() {
  int nilaiGas = analogRead(pinSensorGas);
  int nilaiApiDigital = digitalRead(pinApiDigital);
  int statusGetar = digitalRead(pinGetar);
  lcd.clear();
  if (nilaiApiDigital == LOW) {
    digitalWrite(pinBuzzer, HIGH);
    lcd.setCursor(0, 0);
    lcd.print("Api Terdeteksi! ");
    lcd.setCursor(0, 1);
    lcd.print("Segera Hati-Hati");
    Serial.println("Api Terdeteksi! Peringatan!");
  } 
  else if (nilaiGas > ambangGas) {
    digitalWrite(pinBuzzer, HIGH);
    lcd.setCursor(0, 0);
    lcd.print("Gas Terdeteksi! ");
    lcd.setCursor(0, 1);
    lcd.print("Bahaya!         ");
    Serial.println("Gas Terdeteksi! Peringatan!");
  } 
  else if (statusGetar == HIGH) {
    digitalWrite(pinBuzzer, HIGH);
    lcd.setCursor(0, 0);
    lcd.print("Getaran Dirasakan");
    lcd.setCursor(0, 1);
    lcd.print("Waspada!        ");
    Serial.println("Getaran Dirasakan! Peringatan!");
  } 
  else {
    digitalWrite(pinBuzzer, LOW);
    lcd.setCursor(0, 0);
    lcd.print("Status: Normal ");
    lcd.setCursor(0, 1);
    lcd.print("Memantau...    ");
    Serial.println("Semua sistem normal.");
  }
}
void setup() {
  pinMode(pinApiDigital, INPUT);
  pinMode(pinGetar, INPUT);
  pinMode(pinSensorGas, INPUT);
  pinMode(pinTrig, OUTPUT);
  pinMode(pinEcho, INPUT);
  pinMode(pinIRKeluar, INPUT);
  pinMode(pinLED, OUTPUT);
  pinMode(pinBuzzer, OUTPUT);
  servoPintu.attach(pinServo);
  servoPintu.write(0);
  Serial.begin(9600);
  lcd.begin(16, 2);
  lcd.backlight();
  lcd.print("Sistem Siap");
  delay(2000);
  lcd.clear();
  perbaruiLCD();
}
void loop() {
  bacaSensorKeamanan();
  if (digitalRead(pinApiDigital) == HIGH && analogRead(pinSensorGas) <= ambangGas && digitalRead(pinGetar) == LOW) {
    long jarak = bacaJarakUltrasonik();
    if (jarak > 0 && jarak < 20 && !pintuTerbuka) {
      if (jumlahKendaraan < kuotaMaksimal) {
        Serial.println("Kendaraan terdeteksi ingin masuk...");
        bukaPintuPelan();
        delay(3000);
        jumlahKendaraan++;
        Serial.print("Jumlah kendaraan saat ini: ");
        Serial.println(jumlahKendaraan);
        perbaruiLCD();
        tutupPintuPelan();
      } else {
        Serial.println("Kuota penuh, kendaraan tidak dapat masuk.");
        digitalWrite(pinLED, HIGH);
        lcd.setCursor(0, 1);
        lcd.print("Kuota Penuh      ");
      }
    }
    if (digitalRead(pinIRKeluar) == LOW) {
      if (jumlahKendaraan > 0) {
        Serial.println("Kendaraan keluar terdeteksi...");
        bukaPintuPelan();
        delay(3000);
        jumlahKendaraan--;
        Serial.print("Jumlah kendaraan saat ini: ");
        Serial.println(jumlahKendaraan);
        perbaruiLCD();
        tutupPintuPelan();
      } else {
        Serial.println("Tidak ada kendaraan di dalam.");
        lcd.setCursor(0, 1);
        lcd.print("Tidak Ada Kendaran");
      }
    }
  }
  delay(500);
}
