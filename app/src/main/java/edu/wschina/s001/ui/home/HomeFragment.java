package edu.wschina.s001.ui.home;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;

import edu.wschina.s001.BuyTicketActivity;
import edu.wschina.s001.FilmListActivity;
import edu.wschina.s001.MainActivity;
import edu.wschina.s001.R;
import edu.wschina.s001.databinding.FragmentHomeBinding;
import edu.wschina.s001.ui.login.LoginActivity;
import edu.wschina.s001.utils.MyViewPagerAdapter;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    public static HashMap<String,Integer> imgMap = new HashMap<>();

    HttpURLConnection connection1 = null;
    HttpURLConnection connection2 = null;

    Handler handler = new Handler();
    Runnable runnable = new Runnable() {
        @Override
        public void run() {
            binding.viewPager.setCurrentItem((binding.viewPager.getCurrentItem()+1)% MainActivity.imgList.size());
            handler.postDelayed(runnable,2000);
        }
    };

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        binding.viewPager.setAdapter(new MyViewPagerAdapter(MainActivity.imgList));
        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        imgMap.put("img1.jpg",R.drawable.img1);
        imgMap.put("img2.jpg",R.drawable.img2);
        imgMap.put("img3.jpg",R.drawable.img3);
        imgMap.put("img4.jpg",R.drawable.img4);
        imgMap.put("img5.jpg",R.drawable.img5);
        imgMap.put("img6.jpg",R.drawable.img6);
        imgMap.put("img7.jpg",R.drawable.img7);
        imgMap.put("img8.jpg",R.drawable.img8);
        imgMap.put("img9.jpg",R.drawable.img9);
        imgMap.put("img10.jpg",R.drawable.img10);
        imgMap.put("img11.jpg",R.drawable.img11);
        imgMap.put("img12.jpg",R.drawable.img12);
        imgMap.put("img13.jpg",R.drawable.img13);
        imgMap.put("img14.jpg",R.drawable.img14);
        imgMap.put("img15.jpg",R.drawable.img15);
        imgMap.put("img16.jpg",R.drawable.img16);
        imgMap.put("img17.jpg",R.drawable.img17);
        imgMap.put("img18.jpg",R.drawable.img18);
        imgMap.put("img19.jpg",R.drawable.img19);
        imgMap.put("img20.jpg",R.drawable.img20);
        imgMap.put("img21.jpg",R.drawable.img21);



    }

    @Override
    public void onResume() {
        super.onResume();
        handler.post(runnable);
    }

    @Override
    public void onPause() {
        super.onPause();
        binding.viewPager.removeAllViews();
        handler.removeCallbacks(runnable);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
        connection1.disconnect();
        connection1.disconnect();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        AsyncTask<String,Integer, JSONArray> task1 = new AsyncTask<String,Integer,JSONArray>() {
            @Override
            protected JSONArray doInBackground(String[] strings) {
                Log.d("start!","start!!!");
                StringBuilder response = new StringBuilder();
                try {
//                    Log.d("11111111111111111", "doInBackground: 11111111111111111");
                    URL url = new URL(strings[0]);
//                    Log.d("22222222222222222", "doInBackground: 22222222222222222");
                    int responseCode;
//                    do {
//                    connection1 = (HttpURLConnection) url.openConnection();
                    Log.d("33333333333333333", "doInBackground: 33333333333333333");
//                    connection1.setConnectTimeout(3000);

                    connection1 = (HttpURLConnection) url.openConnection();
                    connection1.setConnectTimeout(1000);
                    connection1.connect();

                    Log.d("44444444444444444", "doInBackground: 44444444444444444");
                    responseCode = connection1.getResponseCode();
                    Log.d("dowhile" , "doInBackground: ??????/////////////////");
//                        try {
//                            Thread.sleep(100);
//                        } catch (InterruptedException e) {
//                            e.printStackTrace();
//                        }
//                    } while (responseCode==HttpURLConnection.HTTP_OK);
                    Log.d("code!!!!!!!!", "doInBackground: "+responseCode);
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
                    if (getActivity()!=null){
                        getActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(getActivity(), "连接超时！！！请重启APP！！！", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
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
                binding.allReYing.setTag(jsonArray);
                for (int i = 0; i < jsonArray.length(); i++) {
                    try {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
//                        String picUrl = ;

                        LinearLayout linearLayout = new LinearLayout(getActivity());
                        linearLayout.setOrientation(LinearLayout.VERTICAL);
                        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,LinearLayout.LayoutParams.WRAP_CONTENT));
                        ImageView img = new ImageView(getActivity());
                        img.setLayoutParams(new LinearLayout.LayoutParams(400,600));
//                        Log.d("pic", "onPostExecute: "+jsonObject.getString("film_pic_url").split("/")[3]);
                        img.setImageResource(imgMap.get(jsonObject.getString("film_pic_url").split("/")[3]));
                        linearLayout.addView(img);
                        Button btn = new Button(getActivity());
                        btn.setText("购票");
                        btn.setGravity(Gravity.CENTER);
                        linearLayout.addView(btn);
                        btn.setTag(jsonObject);
                        btn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                try {
                                    Log.d("btn____Click!!!", "onClick: "+((JSONObject)btn.getTag()).getString("film_name"));
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }

                                if(MainActivity.mobile==null) {
                                    getActivity().startActivity(new Intent(getActivity(), LoginActivity.class));
                                }else{
                                    BuyTicketActivity.buyTicketJson = jsonObject;
                                    startActivity(new Intent(getActivity(),BuyTicketActivity.class));
                                }

                            }
                        });
                        binding.reyingLinear.addView(linearLayout);
                        Log.d("!!!!!!!!!!!!!!!!!!!!!!!!!!!", "onPostExecute: "+i);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        task1.execute("http://192.168.1.114:80/MyWebAPI_Day0525/api/film?type=已上架");


        AsyncTask<String,Integer, JSONArray> task2 = new AsyncTask<String,Integer,JSONArray>() {
            @Override
            protected JSONArray doInBackground(String[] strings) {
                Log.d("start!","start!!!");
                StringBuilder response = new StringBuilder();
                try {
                    URL url = new URL(strings[0]);

                    int responseCode;

                    connection2 = (HttpURLConnection) url.openConnection();
                    connection2.setConnectTimeout(1000);
                    connection2.connect();

                    responseCode = connection2.getResponseCode();
                    Log.d("dowhile" , "doInBackground: ??????/////////////////");

                    if(responseCode==HttpURLConnection.HTTP_OK){
                        InputStream is = connection2.getInputStream();
                        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                        String inputLine;

                        while ((inputLine = reader.readLine())!=null){
                            response.append(inputLine);
                        }
                        Log.d("===========>>>>>>>>>",response.toString());
                        is.close();
                        reader.close();
                    }
                    connection2.disconnect();
                } catch (IOException e) {
                    e.printStackTrace();
                    if (getActivity()!=null){
                        getActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(getActivity(), "连接超时！！！请重启APP！！！", Toast.LENGTH_SHORT).show();
                            }
                        });
                    }

                    connection2.disconnect();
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
                binding.allShangYing.setTag(jsonArray);
                for (int i = 0; i < jsonArray.length(); i++) {
                    try {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
//                        String picUrl = ;

                        LinearLayout linearLayout = new LinearLayout(getActivity());
                        linearLayout.setOrientation(LinearLayout.VERTICAL);
                        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,LinearLayout.LayoutParams.WRAP_CONTENT));
                        ImageView img = new ImageView(getActivity());
                        img.setLayoutParams(new LinearLayout.LayoutParams(400,600));
//                        Log.d("pic", "onPostExecute: "+jsonObject.getString("film_pic_url").split("/")[3]);
                        img.setImageResource(imgMap.get(jsonObject.getString("film_pic_url").split("/")[3]));
                        linearLayout.addView(img);
                        TextView textView = new TextView(getActivity());
                        textView.setText("敬请期待");
                        linearLayout.addView(textView);
                        binding.shangyingLinear.addView(linearLayout);
                        Log.d("!!!!!!!!!!!!!!!!!!!!!!!!!!!", "onPostExecute: "+i);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        };

        task2.execute("http://192.168.1.114:80/MyWebAPI_Day0525/api/film?type=待上架");

        binding.searchView.onActionViewExpanded();
//        binding.searchView.setFocusable(false);
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
//                Log.d("search", "onQueryTextSubmit: search!!!");

                AsyncTask<String,Integer, JSONArray> task3 = new AsyncTask<String,Integer,JSONArray>() {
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
                            if (getActivity()!=null){
                                getActivity().runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        Toast.makeText(getActivity(), "连接超时！！！请重启APP！！！", Toast.LENGTH_SHORT).show();
                                    }
                                });
                            }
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
                        if(jsonArray==null){
                            return;
                        }
                        FilmListActivity.filmJsonArray = jsonArray;
                        getActivity().startActivity(new Intent(getActivity(),FilmListActivity.class));
                    }
                };
                task3.execute("http://192.168.1.114:80/MyWebAPI_Day0525/api/film?filmName="+query+"");

                binding.searchView.clearFocus();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                return false;
            }
        });

        binding.allReYing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FilmListActivity.filmJsonArray = (JSONArray) binding.allReYing.getTag();
                startActivity(new Intent(getActivity(),FilmListActivity.class));
            }
        });

        binding.allShangYing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FilmListActivity.filmJsonArray = (JSONArray) binding.allShangYing.getTag();
                startActivity(new Intent(getActivity(),FilmListActivity.class));
            }
        });

    }
}