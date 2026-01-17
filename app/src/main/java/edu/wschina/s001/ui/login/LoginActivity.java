package edu.wschina.s001.ui.login;

import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import edu.wschina.s001.MainActivity;
import edu.wschina.s001.databinding.ActivityLoginBinding;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());



        binding.loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("999", "onClick: 6666Click!!!");
                String username = binding.username.getText().toString();
                String passwd = binding.password.getText().toString();
                if(username==null||username.isEmpty()||passwd==null||passwd.isEmpty()){
                    Toast.makeText(LoginActivity.this, "账号或密码不得为空", Toast.LENGTH_SHORT).show();
                    return;
                }
                AsyncTask<String,Integer,Boolean> task = new AsyncTask<String, Integer, Boolean>() {
                    @Override
                    protected Boolean doInBackground(String... strings) {
                        StringBuilder stringBuilder = new StringBuilder();
                        try {
                            URL url = new URL(strings[0]);
                            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                            connection.setConnectTimeout(1000);
                            connection.connect();

                            if (connection.getResponseCode()==200){
                                InputStream is = connection.getInputStream();
                                BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                                String inputLine = "";
                                while ((inputLine = reader.readLine())!=null){
                                    stringBuilder.append(inputLine);
                                }
                                Log.d("loginStatus", "doInBackground: "+stringBuilder.toString());
//                                if (!stringBuilder.toString().isEmpty())
                                    return Boolean.parseBoolean(stringBuilder.toString());
//                                else
//                                    return false;
                            }

                        } catch (IOException e) {
                            e.printStackTrace();
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(LoginActivity.this, "连接超时！！！请重新登录！！！", Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                        return false;
                    }

                    @Override
                    protected void onPostExecute(Boolean aBoolean) {
                        super.onPostExecute(aBoolean);
//                        Toast.makeText(LoginActivity.this, aBoolean.toString(), Toast.LENGTH_SHORT).show();
                        if (aBoolean){
                            Toast.makeText(LoginActivity.this, "登陆成功", Toast.LENGTH_SHORT).show();
                            MainActivity.mobile = username;
                            LoginActivity.this.finish();
                        }else{
                            Toast.makeText(LoginActivity.this, "登陆失败,账号或密码错误", Toast.LENGTH_SHORT).show();
                        }
                    }
                };
                task.execute("http://192.168.1.114:80/MyWebAPI_Day0525/api/users?username="+username+"&&password="+passwd+"");
            }
        });

    }
}