package com.company.team.project.application.mobile.jvm.android;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * Activity showing the hierarchy reused by the module.
 *
 * The activity is written in Java because the Kotlin support built into the Android Gradle plugin
 * cannot be used while the Kotlin Gradle plugin of the universe is on the build classpath, and the
 * Kotlin Gradle plugin cannot configure Android targets on the Android Gradle plugin 9.
 */
public class MainActivity extends Activity {

	private static final int BACKGROUND_COLOR = 0xFF06080C;

	private static final int FOREGROUND_COLOR = 0xFFF4F7FB;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);

		LinearLayout layout = new LinearLayout(this);
		layout.setOrientation(LinearLayout.VERTICAL);
		layout.setGravity(Gravity.CENTER);
		layout.setBackgroundColor(BACKGROUND_COLOR);
		layout.setPadding(48, 96, 48, 96);

		layout.addView(textView("Universal Kotlin", 28f, Typeface.DEFAULT_BOLD));
		layout.addView(textView("One language to rule them all!", 16f, Typeface.DEFAULT));
		layout.addView(textView(ExampleMessage.value(), 14f, Typeface.MONOSPACE));

		ScrollView scroll = new ScrollView(this);
		scroll.addView(layout);

		setContentView(scroll);
	}

	private TextView textView(String content, float size, Typeface face) {
		TextView textView = new TextView(this);
		textView.setText(content);
		textView.setTextSize(size);
		textView.setTypeface(face);
		textView.setGravity(Gravity.CENTER);
		textView.setTextColor(FOREGROUND_COLOR);
		textView.setPadding(0, 16, 0, 16);

		return textView;
	}
}
