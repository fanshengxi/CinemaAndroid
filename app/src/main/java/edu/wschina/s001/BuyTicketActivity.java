package edu.wschina.s001;

import androidx.appcompat.app.AppCompatActivity;

import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.google.android.material.tabs.TabLayout;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import edu.wschina.s001.databinding.ActivityBuyTicketBinding;
import edu.wschina.s001.ui.home.HomeFragment;

public class BuyTicketActivity extends AppCompatActivity {

    public static JSONObject buyTicketJson = null;

    ActivityBuyTicketBinding binding;
    HttpURLConnection connection1 = null;

    FragmentManager fm;
    FragmentTransaction ft;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityBuyTicketBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        fm = getFragmentManager();

        try {
            binding.filmBuyImg.setImageResource(HomeFragment.imgMap.get(buyTicketJson.getString("film_pic_url").split("/")[3]));
            binding.filmBuyName.setText(buyTicketJson.getString("film_name"));

            AsyncTask<String,Integer, JSONArray> task1 = new AsyncTask<String,Integer,JSONArray>() {
                @Override
                protected JSONArray doInBackground(String[] strings) {
                    Log.d("start!","start!!!");
                    StringBuilder response = new StringBuilder();
                    try {
                        URL url = new URL(strings[0]);
                        int responseCode;

                        connection1 = (HttpURLConnection) url.openConnection();
                        connection1.setConnectTimeout(1000);
                        connection1.connect();

                        responseCode = connection1.getResponseCode();
                        if(responseCode==HttpURLConnection.HTTP_OK){
                            InputStream is = connection1.getInputStream();
                            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                            String inputLine;

                            while ((inputLine = reader.readLine())!=null){
                                response.append(inputLine);
                            }
                            is.close();
                            reader.close();
                            Log.d("===========>>>>>>>>>",response.toString());
                        }
                        connection1.disconnect();
                    } catch (IOException e) {
                        e.printStackTrace();
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(BuyTicketActivity.this, "连接超时！！！请重启APP！！！", Toast.LENGTH_SHORT).show();
                            }
                        });
                        connection1.disconnect();
                    }
                    if(response.length()==0) Log.d("ddddddddd", "doInBackground: dddddddddddd");
                    else {

                    }
                    try {
                        return new JSONArray(response.toString());
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return null;
                    }
                }

                @Override
                protected void onPostExecute(JSONArray jsonArray) {
                    super.onPostExecute(jsonArray);
                    Log.d("?????", "onPostExecute: finish======================>");
                    Log.d("null?", "onPostExecute: "+(jsonArray==null));
                    if(jsonArray==null){
                        return;
                    }
                    for (int i = 0; i < jsonArray.length(); i++) {
                        try {
                            JSONObject jsonObject = jsonArray.getJSONObject(i);
//                        String picUrl = ;

                            if (jsonObject.getInt("enum_type")==1&&jsonObject.getInt("enum_id")==buyTicketJson.getInt("film_type_id")){
                                binding.filmBuyType.setText(jsonObject.getString("enum_value"));
                            }

                            Log.d("!!!!!!!!!!!!!!!!!!!!!!!!!!!", "onPostExecute: "+i);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            };
            task1.execute("http://192.168.1.114:80/MyWebAPI_Day0525/api/dict");
        } catch (JSONException e) {
            e.printStackTrace();
        }

        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("2023-05-26"));
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("2023-05-27"));
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("2023-05-28"));
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("2023-05-29"));
        ft = fm.beginTransaction();
        FilmPlanFragment frag = new FilmPlanFragment();
        ft.add(R.id.buyTicketFrag,frag);
        ft.show(frag);
        ft.commit();

        binding.buyTicketRoot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ChosePlanActivity.chosePlanJson = buyTicketJson;
                startActivity(new Intent(BuyTicketActivity.this,ChosePlanActivity.class));
            }
        });

    }
}