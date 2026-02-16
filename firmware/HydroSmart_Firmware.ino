#include <WiFi.h>
#include <PubSubClient.h>
#include <ArduinoJson.h>

// --- Configuration ---
const char* ssid = "YOUR_WIFI_SSID";
const char* password = "YOUR_WIFI_PASS";
const char* mqtt_server = "broker.hivemq.com";
const char* device_id = "ESP_01";
const char* publish_topic = "hydro/ESP_01/data";

WiFiClient espClient;
PubSubClient client(espClient);

// --- Pin Definitions ---
const int VOLTAGE_PIN = 34;
const int CURRENT_PIN = 35;
const int RPM_PIN = 32;
const int TEMP_PIN = 33;

void setup() {
  Serial.begin(115200);
  setup_wifi();
  client.setServer(mqtt_server, 1883);
}

void setup_wifi() {
  delay(10);
  Serial.print("Connecting to ");
  Serial.println(ssid);
  WiFi.begin(ssid, password);
  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }
  Serial.println("\nWiFi connected");
}

void reconnect() {
  while (!client.connected()) {
    Serial.print("Attempting MQTT connection...");
    if (client.connect(device_id)) {
      Serial.println("connected");
    } else {
      Serial.print("failed, rc=");
      Serial.print(client.state());
      delay(5000);
    }
  }
}

void loop() {
  if (!client.connected()) {
    reconnect();
  }
  client.loop();

  // Read Sensors (Simulated math for demo)
  float rawVoltage = analogRead(VOLTAGE_PIN);
  float voltage = (rawVoltage / 4095.0) * 25.0; // 0-25V mapping
  
  float rawCurrent = analogRead(CURRENT_PIN);
  float current = (rawCurrent / 4095.0) * 5.0; // 0-5A
  
  float power = voltage * current;
  int rpm = 1000 + random(0, 500); // Simulate RPM fluctuation
  float temp = 25.0 + (power / 10.0); // Simulate heating

  // JSON Serialization
  StaticJsonDocument<256> doc;
  doc["deviceId"] = device_id;
  doc["voltage"] = voltage;
  doc["current"] = current;
  doc["power"] = power;
  doc["rpm"] = rpm;
  doc["temperature"] = temp;
  doc["timestamp"] = millis();

  char buffer[256];
  serializeJson(doc, buffer);

  // Publish
  client.publish(publish_topic, buffer);
  Serial.println(buffer);

  delay(2000); // Update every 2 seconds
}