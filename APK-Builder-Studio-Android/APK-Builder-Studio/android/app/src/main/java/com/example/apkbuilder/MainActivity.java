package com.example.apkbuilder;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.text.InputType;

public class MainActivity extends Activity {
    int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density); }
    TextView text(String s, int size) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(Color.WHITE); return t;
    }
    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20),dp(28),dp(20),dp(24)); root.setBackgroundColor(Color.rgb(16,19,26));
        scroll.addView(root); setContentView(scroll);
        TextView title = text("APK Builder Studio", 26); title.setGravity(Gravity.CENTER); root.addView(title);
        TextView intro = text("Создание Android-проектов · прототип", 14); intro.setGravity(Gravity.CENTER); intro.setPadding(0,dp(8),0,dp(20)); root.addView(intro);
        root.addView(text("Язык проекта",18));
        Spinner language = new Spinner(this);
        String[] langs = {"Java", "Kotlin", "JavaScript (WebView)"};
        language.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, langs)); root.addView(language);
        root.addView(text("Исходный код",18));
        EditText code = new EditText(this); code.setGravity(Gravity.TOP); code.setMinLines(8); code.setText("// Вставь исходный код сюда\n"); code.setTextColor(Color.WHITE); code.setHintTextColor(Color.LTGRAY); code.setInputType(InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_FLAG_MULTI_LINE); code.setBackgroundColor(Color.rgb(35,40,52)); root.addView(code);
        root.addView(text("Предварительная проверка разрешений",18));
        CheckBox camera = new CheckBox(this); camera.setText("Камера (CAMERA)"); camera.setTextColor(Color.WHITE); root.addView(camera);
        CheckBox location = new CheckBox(this); location.setText("Местоположение (ACCESS_FINE_LOCATION)"); location.setTextColor(Color.WHITE); root.addView(location);
        CheckBox mic = new CheckBox(this); mic.setText("Микрофон (RECORD_AUDIO)"); mic.setTextColor(Color.WHITE); root.addView(mic);
        CheckBox internet = new CheckBox(this); internet.setText("Интернет (INTERNET)"); internet.setTextColor(Color.WHITE); root.addView(internet);
        Button analyze = new Button(this); analyze.setText("Проверить код"); root.addView(analyze);
        TextView result = text("Анализатор пока демонстрационный. Выбранные разрешения будут показаны здесь.",14); result.setPadding(0,dp(12),0,dp(12)); root.addView(result);
        analyze.setOnClickListener(v -> {
            StringBuilder sb = new StringBuilder("Отмеченные разрешения:\n");
            if(camera.isChecked()) sb.append("• CAMERA\n"); if(location.isChecked()) sb.append("• ACCESS_FINE_LOCATION\n"); if(mic.isChecked()) sb.append("• RECORD_AUDIO\n"); if(internet.isChecked()) sb.append("• INTERNET\n");
            if(sb.toString().equals("Отмеченные разрешения:\n")) sb.append("• ничего не выбрано\n");
            sb.append("\nАвтоматический анализ и сборка APK из введённого кода ещё не подключены."); result.setText(sb.toString());
        });
        TextView footer = text("Версия 0.1 · интерфейс-прототип",12); footer.setPadding(0,dp(18),0,0); footer.setGravity(Gravity.CENTER); root.addView(footer);
    }
}
