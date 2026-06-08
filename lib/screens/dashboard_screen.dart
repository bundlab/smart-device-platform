import 'package:flutter/material.dart';
import '../services/api_service.dart';

class DashboardScreen extends StatefulWidget {

  const DashboardScreen({super.key});

  @override
  State<DashboardScreen> createState()
      => _DashboardScreenState();
}

class _DashboardScreenState
    extends State<DashboardScreen> {

  List devices = [];

  @override
  void initState() {
    super.initState();
    loadDevices();
  }

  Future<void> loadDevices() async {

    devices =
        await ApiService().getDevices();

    setState(() {});
  }

  @override
  Widget build(BuildContext context) {

    return Scaffold(

      appBar: AppBar(
        title:
            const Text("Smart Devices"),
      ),

      body: ListView.builder(
        itemCount: devices.length,

        itemBuilder: (context,index){

          var d = devices[index];

          return Card(
            child: ListTile(
              title:
                  Text(d["deviceName"]),
              subtitle:
                  Text(
                    "Battery: ${d["battery"]}%"
                  ),
            ),
          );
        },
      ),
    );
  }
}