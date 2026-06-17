package com.example.myapplication;

import android.Manifest;
import android.content.pm.PackageManager;
import android.icu.text.CaseMap;
import android.location.Location;
import android.location.LocationManager;
import android.media.VolumeShaper;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;


public class MainActivity extends AppCompatActivity {
    LocationManager locationManager;
    TextView textView;
    MapView mapView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        textView = findViewById(R.id.textView1);
        mapView = findViewById(R.id.map);
        Configuration.getInstance().setUserAgentValue(getPackageName());

        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);

        //checagem de permissão
        checkLocationPermission();
        //configuração do location manager
        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0, 0, location -> {
            textView.setText("Latitude: " + location.getLatitude() + "\nLongitude: " + location.getLongitude());

            mapView.setMultiTouchControls(true);
            mapView.getController().setZoom(15.0);
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();
            GeoPoint userLocation = new GeoPoint(latitude, longitude);
            mapView.getController().setCenter(userLocation);
            mapView.getController().setZoom(18.0);
            mapView.getController().animateTo(userLocation);
            Marker marker = new Marker(mapView);
            marker.setPosition(userLocation);
            marker.setTitle("Você está aqui");
            mapView.getOverlays().add(marker);
        });
        //configurar exibição do mapinha no map View


    }

    //onRequestPermissionsResult é chamado quando o usuário responde à solicitação de permissão.
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults){
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if(requestCode == 1){
            if(grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                //Permissao concedida.
            }else{
                //Permissao negada.
            }
        }
    }

    public void checkLocationPermission(){
        if(ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        }
    }

}