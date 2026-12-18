package com.myysd255;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.Intent;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Bundle;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import de.hdodenhof.circleimageview.*;
import java.io.*;
import java.io.InputStream;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class HkhdsActivity extends AppCompatActivity {
	
	private ScrollView vscroll1;
	private LinearLayout linear2;
	private CircleImageView circleimageview1;
	private TextView textview25;
	private LinearLayout linear26;
	private TextView textview1;
	private LinearLayout linear15;
	private TextView textview3;
	private LinearLayout linear8;
	private TextView textview19;
	private LinearLayout linear20;
	private TextView textview5;
	private LinearLayout linear12;
	private TextView textview13;
	private LinearLayout linear13;
	private TextView textview14;
	private LinearLayout linear14;
	private TextView textview15;
	private LinearLayout linear16;
	private TextView textview16;
	private LinearLayout linear17;
	private TextView textview21;
	private LinearLayout linear22;
	private TextView textview23;
	private LinearLayout linear23;
	private TextView textview24;
	private LinearLayout linear24;
	private TextView textview17;
	private LinearLayout linear19;
	private TextView textview18;
	
	private Intent i = new Intent();
	private Intent j = new Intent();
	private Intent g = new Intent();
	private Intent s = new Intent();
	private Intent snz = new Intent();
	private Intent h = new Intent();
	private Intent hbh = new Intent();
	private Intent nnn = new Intent();
	private Intent hh = new Intent();
	private Intent bb = new Intent();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.hkhds);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		vscroll1 = findViewById(R.id.vscroll1);
		linear2 = findViewById(R.id.linear2);
		circleimageview1 = findViewById(R.id.circleimageview1);
		textview25 = findViewById(R.id.textview25);
		linear26 = findViewById(R.id.linear26);
		textview1 = findViewById(R.id.textview1);
		linear15 = findViewById(R.id.linear15);
		textview3 = findViewById(R.id.textview3);
		linear8 = findViewById(R.id.linear8);
		textview19 = findViewById(R.id.textview19);
		linear20 = findViewById(R.id.linear20);
		textview5 = findViewById(R.id.textview5);
		linear12 = findViewById(R.id.linear12);
		textview13 = findViewById(R.id.textview13);
		linear13 = findViewById(R.id.linear13);
		textview14 = findViewById(R.id.textview14);
		linear14 = findViewById(R.id.linear14);
		textview15 = findViewById(R.id.textview15);
		linear16 = findViewById(R.id.linear16);
		textview16 = findViewById(R.id.textview16);
		linear17 = findViewById(R.id.linear17);
		textview21 = findViewById(R.id.textview21);
		linear22 = findViewById(R.id.linear22);
		textview23 = findViewById(R.id.textview23);
		linear23 = findViewById(R.id.linear23);
		textview24 = findViewById(R.id.textview24);
		linear24 = findViewById(R.id.linear24);
		textview17 = findViewById(R.id.textview17);
		linear19 = findViewById(R.id.linear19);
		textview18 = findViewById(R.id.textview18);
		
		textview25.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), KkkkkActivity.class);
				startActivity(snz);
			}
		});
		
		textview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), JfssiActivity.class);
				startActivity(snz);
			}
		});
		
		textview3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), KdjasaActivity.class);
				startActivity(snz);
			}
		});
		
		textview19.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), KsjzzhaActivity.class);
				startActivity(snz);
			}
		});
		
		textview5.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), MxzjnzActivity.class);
				startActivity(snz);
			}
		});
		
		textview13.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), BxgkjdActivity.class);
				startActivity(snz);
			}
		});
		
		textview14.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), SkksskActivity.class);
				startActivity(snz);
			}
		});
		
		textview15.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), BdhddhActivity.class);
				startActivity(snz);
			}
		});
		
		textview16.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), KggvActivity.class);
				startActivity(snz);
			}
		});
		
		textview21.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), DddfActivity.class);
				startActivity(snz);
			}
		});
		
		textview23.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), VccActivity.class);
				startActivity(snz);
			}
		});
		
		textview24.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				snz.setAction(Intent.ACTION_VIEW);
				snz.setClass(getApplicationContext(), FfffActivity.class);
				startActivity(snz);
			}
		});
		
		textview17.setOnLongClickListener(new View.OnLongClickListener() {
			@Override
			public boolean onLongClick(View _view) {
				
				return true;
			}
		});
		
		textview17.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				bb.setAction(Intent.ACTION_VIEW);
				bb.setData(Uri.parse("https://f-droid.org/packages/com.termux/⁠"));
				startActivity(bb);
			}
		});
		
		textview18.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				hh.setAction(Intent.ACTION_VIEW);
				hh.setData(Uri.parse("https://play.google.com/store/apps/details?id=ru.iiec.pydroid3"));
				startActivity(hh);
			}
		});
	}
	
	private void initializeLogic() {
	}
	
}