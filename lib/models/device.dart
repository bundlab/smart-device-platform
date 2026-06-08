class Device {

  final int id;
  final String deviceName;
  final int battery;
  final bool wifiStatus;
  final bool bluetoothStatus;

  Device({
    required this.id,
    required this.deviceName,
    required this.battery,
    required this.wifiStatus,
    required this.bluetoothStatus
  });

  factory Device.fromJson(
      Map<String,dynamic> json) {

    return Device(
      id: json['id'],
      deviceName: json['deviceName'],
      battery: json['battery'],
      wifiStatus: json['wifiStatus'],
      bluetoothStatus: json['bluetoothStatus'],
    );
  }
}