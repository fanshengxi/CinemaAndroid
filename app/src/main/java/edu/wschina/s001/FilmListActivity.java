package edu.wschina.s001;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import edu.wschina.s001.bean.FilmListItem;
import edu.wschina.s001.databinding.ActivityFilmListBinding;
import edu.wschina.s001.ui.home.HomeFragment;
import edu.wschina.s001.utils.MyListViewAdapter;

public class FilmListActivity extends AppCompatActivity {

    public static JSONArray filmJsonArray = null;
    ActivityFilmListBinding binding;
    ArrayList<FilmListItem> list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityFilmListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        for (int i = 0; i < filmJsonArray.length(); i++) {
            try {
                JSONObject jsonObject = filmJsonArray.getJSONObject(i);
                FilmListItem item = new FilmListItem();
                int imgRes = HomeFragment.imgMap.get(jsonObject.getString("film_pic_url").split("/")[3]);
                item.setImg(imgRes);
                item.setName(jsonObject.getString("film_name"));
                item.setScore("6.5");
                list.add(item);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        Log.d("???length()???", "onCreate: "+list.size());
        binding.filmListView.setLayoutManager(new LinearLayoutManager(this));
        binding.filmListView.setAdapter(new MyListViewAdapter(list,this));


    }
}