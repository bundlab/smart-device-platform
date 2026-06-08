import 'dart:convert';
import 'package:http/http.dart' as http;

class ApiService {

  static const baseUrl =
      "http://127.0.0.1:8086";

  Future<List<dynamic>> getDevices() async {

    final response =
        await http.get(
          Uri.parse('$baseUrl/devices'),
        );

    return jsonDecode(response.body);
  }
}
