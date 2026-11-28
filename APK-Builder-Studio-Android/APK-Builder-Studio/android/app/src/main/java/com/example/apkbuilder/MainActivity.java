
package com.example.apkbuilder;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.text.InputType;

import java.util.regex.Pattern;

public class MainActivity extends Activity {

    int dp(float v) {
        return (int)(v * getResources().getDisplayMetrics().density);
    }

    TextView text(String s, int size) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(Color.WHITE);
        return t;
    }

    boolean contains(String code, String... patterns) {
        for (String p : patterns) {
            if (Pattern.compile(p).matcher(code).find()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(28), dp(20), dp(24));
        root.setBackgroundColor(Color.rgb(16,19,26));
        scroll.addView(root);
        setContentView(scroll);

        TextView title = text("APK Builder Studio", 26);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView intro = text("Android Code Analyzer", 14);
        intro.setGravity(Gravity.CENTER);
        intro.setPadding(0, dp(8), 0, dp(20));
        root.addView(intro);

        root.addView(text("Язык проекта", 18));

        Spinner language = new Spinner(this);
        String[] langs = {"Java", "Kotlin", "JavaScript (WebView)"};
        language.setAdapter(new ArrayAdapter<String>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                langs
        ));
        root.addView(language);

        root.addView(text("Исходный код", 18));

        EditText code = new EditText(this);
        code.setGravity(Gravity.TOP);
        code.setMinLines(10);
        code.setText("// Вставь исходный код сюда\n");
        code.setTextColor(Color.WHITE);
        code.setHintTextColor(Color.LTGRAY);
        code.setInputType(
                InputType.TYPE_CLASS_TEXT |
                InputType.TYPE_TEXT_FLAG_MULTI_LINE
        );
        code.setBackgroundColor(Color.rgb(35,40,52));
        root.addView(code);

        root.addView(text("Найденные разрешения", 18));

        CheckBox camera = new CheckBox(this);
        camera.setText("Камера (CAMERA)");
        camera.setTextColor(Color.WHITE);
        root.addView(camera);

        CheckBox location = new CheckBox(this);
        location.setText("Местоположение (ACCESS_FINE_LOCATION)");
        location.setTextColor(Color.WHITE);
        root.addView(location);

        CheckBox mic = new CheckBox(this);
        mic.setText("Микрофон (RECORD_AUDIO)");
        mic.setTextColor(Color.WHITE);
        root.addView(mic);

        CheckBox internet = new CheckBox(this);
        internet.setText("Интернет (INTERNET)");
        internet.setTextColor(Color.WHITE);
        root.addView(internet);

        Button analyze = new Button(this);
        analyze.setText("Автоматически анализировать код");
        root.addView(analyze);

        TextView result = text("Вставь код и нажми анализ.", 14);
        result.setPadding(0, dp(12), 0, dp(12));
        root.addView(result);

        analyze.setOnClickListener(v -> {

            String source = code.getText().toString();
            String lang = language.getSelectedItem().toString();

            if (source.trim().isEmpty()) {
                result.setText("Ошибка: исходный код пуст.");
                return;
            }

            camera.setChecked(false);
            location.setChecked(false);
            mic.setChecked(false);
            internet.setChecked(false);

            if (lang.equals("Java")) {

                camera.setChecked(contains(source,
                        "Camera",
                        "CameraManager",
                        "android\\.hardware\\.camera"
                ));

                location.setChecked(contains(source,
                        "LocationManager",
                        "LocationListener",
                        "FusedLocationProviderClient",
                        "ACCESS_FINE_LOCATION",
                        "ACCESS_COARSE_LOCATION"
                ));

                mic.setChecked(contains(source,
                        "MediaRecorder",
                        "AudioRecord",
                        "RECORD_AUDIO"
                ));

                internet.setChecked(contains(source,
                        "HttpURLConnection",
                        "Socket",
                        "OkHttpClient",
                        "INTERNET"
                ));

            } else if (lang.equals("Kotlin")) {

                camera.setChecked(contains(source,
                        "Camera",
                        "CameraManager",
                        "android\\.hardware\\.camera"
                ));

                location.setChecked(contains(source,
                        "LocationManager",
                        "LocationListener",
                        "FusedLocationProviderClient",
                        "ACCESS_FINE_LOCATION",
                        "ACCESS_COARSE_LOCATION"
                ));

                mic.setChecked(contains(source,
                        "MediaRecorder",
                        "AudioRecord",
                        "RECORD_AUDIO"
                ));

                internet.setChecked(contains(source,
                        "HttpURLConnection",
                        "Socket",
                        "OkHttpClient",
                        "INTERNET"
                ));

            } else {

                camera.setChecked(false);
                location.setChecked(false);
                mic.setChecked(false);
                internet.setChecked(contains(source,
                        "fetch\\(",
                        "XMLHttpRequest",
                        "https?://"
                ));
            }

            StringBuilder sb = new StringBuilder();
            sb.append("Анализ завершён.\n\n");

            if (camera.isChecked())
                sb.append("• CAMERA\n");

            if (location.isChecked())
                sb.append("• ACCESS_FINE_LOCATION\n");

            if (mic.isChecked())
                sb.append("• RECORD_AUDIO\n");

            if (internet.isChecked())
                sb.append("• INTERNET\n");

            if (!camera.isChecked() &&
                !location.isChecked() &&
                !mic.isChecked() &&
                !internet.isChecked()) {

                sb.append("• Разрешения не обнаружены\n");
            }

            sb.append("\nЭто предварительный анализ ");
            sb.append("по ключевым словам, а не полноценный ");
            sb.append("анализ синтаксиса.");

            result.setText(sb.toString());
        });

        TextView footer = text(
                "APK Builder Studio · Analyzer v0.2",
                12
        );
        footer.setPadding(0, dp(18), 0, 0);
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);
    }
}
