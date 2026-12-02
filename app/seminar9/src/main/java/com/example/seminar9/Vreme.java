package com.example.seminar9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class Vreme extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_vreme);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private static final String API_KEY = "PUNE_AICI_API_KEY";

    public void verificaVreme(View view) {
        EditText etOras = findViewById(R.id.etOras);
        String oras = etOras.getText().toString().trim();

        Executor executor= Executors.newSingleThreadExecutor();
        Handler handler=new Handler(Looper.getMainLooper());
        executor.execute(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection conn=null;
                String mesaj;
                try{
                    String link="https://dataservice.accuweather.com/locations/v1/cities/search?apikey="
                            +API_KEY+"&q="+URLEncoder.encode(oras,"UTF-8");
                    URL url=new URL(link);
                    conn=(HttpURLConnection) url.openConnection();
                    if(conn.getResponseCode()==HttpURLConnection.HTTP_OK){
                        BufferedReader reader=new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder builder=new StringBuilder();
                        String linie;
                        while((linie=reader.readLine())!=null){
                            builder.append(linie);
                        }
                        JSONArray vector=new JSONArray(builder.toString());
                        JSONObject obiect=vector.getJSONObject(0);
                        mesaj=obiect.getString("Key");

                    } else {
                        mesaj="Eroare HTTP: "+conn.getResponseCode();
                    }
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                    mesaj="Link invalid";
                } catch (IOException e) {
                    e.printStackTrace();
                    mesaj="Eroare de retea: "+e.getMessage();
                } catch (JSONException e) {
                    e.printStackTrace();
                    mesaj="Orasul nu a fost gasit";
                } finally {
                    if(conn!=null){
                        conn.disconnect();
                    }
                }
                final String text=mesaj;
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(Vreme.this,text,Toast.LENGTH_LONG).show();
                    }
                });
            }
        });
    }
}