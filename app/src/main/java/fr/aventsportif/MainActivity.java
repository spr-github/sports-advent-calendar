package fr.aventsportif;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class MainActivity extends Activity {
    private final BroadcastReceiver dateReceiver = new BroadcastReceiver() {
        @Override public void onReceive(Context context, Intent intent) {
            showToday();
        }
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
    }

    @Override protected void onResume() {
        super.onResume();
        IntentFilter filter = new IntentFilter();
        filter.addAction(Intent.ACTION_DATE_CHANGED);
        filter.addAction(Intent.ACTION_TIME_CHANGED);
        filter.addAction(Intent.ACTION_TIMEZONE_CHANGED);
        registerReceiver(dateReceiver, filter);
        showToday();
    }

    @Override protected void onPause() {
        unregisterReceiver(dateReceiver);
        super.onPause();
    }

    private void showToday() {
        LocalDate date = LocalDate.now();
        CalendarDay.Period period = CalendarDay.period(date);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(color(R.color.background));
        scroll.setOnApplyWindowInsetsListener((view, insets) -> {
            view.setPadding(insets.getSystemWindowInsetLeft(), insets.getSystemWindowInsetTop(),
                    insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
            return insets.consumeSystemWindowInsets();
        });
        LinearLayout outer = new LinearLayout(this);
        outer.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL);
        outer.setPadding(dp(20), dp(28), dp(20), dp(32));
        scroll.addView(outer);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setGravity(Gravity.CENTER_HORIZONTAL);
        LinearLayout.LayoutParams contentParams = new LinearLayout.LayoutParams(
                Math.min(getResources().getDisplayMetrics().widthPixels - dp(40), dp(560)),
                LinearLayout.LayoutParams.WRAP_CONTENT);
        outer.addView(content, contentParams);

        TextView heading = text(getString(R.string.heading), 13, R.color.secondary_text, true);
        heading.setLetterSpacing(0.12f);
        add(content, heading, 0);
        TextView title = text(getString(R.string.app_name), 29, R.color.text, true);
        add(content, title, 8);

        if (period == CalendarDay.Period.OPEN) {
            showChallenge(content, date);
        } else {
            showClosed(content, period);
        }
        setContentView(scroll);
        scroll.requestApplyInsets();
    }

    private void showChallenge(LinearLayout content, LocalDate date) {
        int day = date.getDayOfMonth();
        String[] names = getResources().getStringArray(R.array.exercise_names);
        String[] descriptions = getResources().getStringArray(R.array.exercise_descriptions);
        String name = names[day - 1];

        TextView label = text(getString(R.string.today), 12, R.color.accent, true);
        label.setLetterSpacing(0.10f);
        add(content, label, 30);
        TextView dateText = text(date.format(DateTimeFormatter.ofPattern("d MMMM", Locale.FRENCH)),
                20, R.color.text, true);
        add(content, dateText, 6);

        ChallengeArt art = new ChallengeArt(this, day);
        art.setContentDescription(getString(R.string.image_description, name));
        LinearLayout.LayoutParams artParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        artParams.topMargin = dp(20);
        content.addView(art, artParams);

        String repetitions = getResources().getQuantityString(R.plurals.repetitions, day, day);
        TextView count = text(repetitions, 34, R.color.accent, true);
        add(content, count, 24);
        TextView exercise = text(name, 25, R.color.text, true);
        add(content, exercise, 10);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(22), dp(20), dp(22), dp(20));
        GradientDrawable background = new GradientDrawable();
        background.setColor(color(R.color.surface));
        background.setCornerRadius(dp(20));
        card.setBackground(background);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        cardParams.topMargin = dp(24);
        content.addView(card, cardParams);

        TextView instructions = text(getString(R.string.instructions), 12, R.color.secondary_text, true);
        instructions.setGravity(Gravity.START);
        instructions.setLetterSpacing(0.08f);
        add(card, instructions, 0);
        TextView description = text(descriptions[day - 1], 17, R.color.text, false);
        description.setGravity(Gravity.START);
        description.setLineSpacing(dp(4), 1f);
        add(card, description, 12);
        TextView safety = text(getString(R.string.safety), 14, R.color.secondary_text, false);
        safety.setLineSpacing(dp(3), 1f);
        add(content, safety, 22);
    }

    private void showClosed(LinearLayout content, CalendarDay.Period period) {
        boolean before = period == CalendarDay.Period.BEFORE;
        TextView title = text(getString(before ? R.string.before_title : R.string.after_title),
                28, R.color.text, true);
        add(content, title, 64);
        TextView message = text(getString(before ? R.string.before_message : R.string.after_message),
                18, R.color.secondary_text, false);
        message.setLineSpacing(dp(5), 1f);
        add(content, message, 18);
    }

    private TextView text(String value, int sizeSp, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(sizeSp);
        view.setTextColor(color(color));
        view.setGravity(Gravity.CENTER);
        if (bold) view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return view;
    }

    private void add(LinearLayout parent, View view, int topDp) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.topMargin = dp(topDp);
        parent.addView(view, params);
    }

    private int color(int resource) {
        return getColor(resource);
    }

    private int dp(float value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
