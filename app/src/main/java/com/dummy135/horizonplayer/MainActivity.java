package com.dummy135.horizonplayer;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class MainActivity extends Activity {
    private static final int BACKGROUND = Color.rgb(17, 19, 23);
    private static final int SURFACE = Color.rgb(29, 32, 38);
    private static final int PRIMARY = Color.rgb(246, 247, 249);
    private static final int SECONDARY = Color.rgb(153, 160, 171);
    private static final int ACCENT = Color.rgb(0, 168, 190);

    private FrameLayout pageHost;
    private TextView libraryTab;
    private TextView nowPlayingTab;
    private int currentPage = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        window.setStatusBarColor(BACKGROUND);
        window.setNavigationBarColor(BACKGROUND);
        window.getDecorView().setSystemUiVisibility(0);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BACKGROUND);
        root.setPadding(dp(24), dp(22), dp(24), dp(18));

        TextView brand = text("HORIZON PLAYER", 12, SECONDARY, Typeface.BOLD);
        brand.setLetterSpacing(0.12f);
        root.addView(brand, matchWrap());

        TextView heading = text("음악", 34, PRIMARY, Typeface.NORMAL);
        heading.setPadding(0, dp(22), 0, dp(18));
        root.addView(heading, matchWrap());

        LinearLayout tabs = new LinearLayout(this);
        tabs.setOrientation(LinearLayout.HORIZONTAL);
        libraryTab = tab("라이브러리");
        nowPlayingTab = tab("지금 재생");
        tabs.addView(libraryTab, new LinearLayout.LayoutParams(0, dp(48), 1));
        tabs.addView(nowPlayingTab, new LinearLayout.LayoutParams(0, dp(48), 1));
        root.addView(tabs);

        View divider = new View(this);
        divider.setBackgroundColor(Color.rgb(48, 52, 60));
        root.addView(divider, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(1)));

        pageHost = new FrameLayout(this);
        LinearLayout.LayoutParams pageParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1);
        pageParams.topMargin = dp(8);
        root.addView(pageHost, pageParams);

        libraryTab.setOnClickListener(v -> showPage(0, true));
        nowPlayingTab.setOnClickListener(v -> showPage(1, true));

        setContentView(root);
        showPage(0, false);
    }

    private void showPage(int page, boolean animate) {
        if (page == currentPage && pageHost.getChildCount() > 0) return;
        currentPage = page;
        libraryTab.setTextColor(page == 0 ? PRIMARY : SECONDARY);
        nowPlayingTab.setTextColor(page == 1 ? PRIMARY : SECONDARY);
        libraryTab.setBackground(tabBackground(page == 0));
        nowPlayingTab.setBackground(tabBackground(page == 1));

        View content = page == 0 ? createLibraryPage() : createNowPlayingPage();
        pageHost.removeAllViews();
        pageHost.addView(content, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        if (animate) {
            content.setAlpha(0f);
            content.setTranslationY(dp(10));
            content.animate().alpha(1f).translationY(0f).setDuration(220).start();
        }
    }

    private View createLibraryPage() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);

        TextView section = text("내 음악", 20, PRIMARY, Typeface.BOLD);
        section.setPadding(0, dp(20), 0, dp(8));
        page.addView(section, matchWrap());

        TextView description = text("기기에 있는 음악을 한곳에서 감상하세요.", 14, SECONDARY, Typeface.NORMAL);
        page.addView(description, matchWrap());

        FrameLayout empty = new FrameLayout(this);
        LinearLayout.LayoutParams emptyParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1);
        page.addView(empty, emptyParams);

        LinearLayout emptyContent = new LinearLayout(this);
        emptyContent.setOrientation(LinearLayout.VERTICAL);
        emptyContent.setGravity(Gravity.CENTER);
        TextView note = text("♪", 54, ACCENT, Typeface.NORMAL);
        note.setGravity(Gravity.CENTER);
        emptyContent.addView(note, matchWrap());

        TextView title = text("아직 음악이 없습니다", 19, PRIMARY, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(18), 0, dp(8));
        emptyContent.addView(title, matchWrap());

        TextView hint = text("음악 라이브러리를 연결하면 여기에 표시됩니다.", 13, SECONDARY, Typeface.NORMAL);
        hint.setGravity(Gravity.CENTER);
        emptyContent.addView(hint, matchWrap());

        FrameLayout.LayoutParams centered = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.CENTER);
        empty.addView(emptyContent, centered);
        return page;
    }

    private View createNowPlayingPage() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView label = text("NOW PLAYING", 11, SECONDARY, Typeface.BOLD);
        label.setLetterSpacing(0.16f);
        label.setPadding(0, dp(20), 0, dp(18));
        page.addView(label, matchWrap());

        FrameLayout artwork = new FrameLayout(this);
        GradientDrawable artBackground = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(34, 75, 88), Color.rgb(20, 35, 48), Color.rgb(30, 32, 43)});
        artBackground.setCornerRadius(dp(8));
        artwork.setBackground(artBackground);
        TextView symbol = text("♪", 76, Color.rgb(205, 232, 235), Typeface.NORMAL);
        symbol.setGravity(Gravity.CENTER);
        artwork.addView(symbol, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        LinearLayout.LayoutParams artParams = new LinearLayout.LayoutParams(
                dp(240), dp(240));
        artParams.topMargin = dp(8);
        page.addView(artwork, artParams);

        TextView track = text("재생 중인 음악 없음", 20, PRIMARY, Typeface.BOLD);
        track.setGravity(Gravity.CENTER);
        track.setPadding(0, dp(26), 0, dp(6));
        page.addView(track, matchWrap());

        TextView artist = text("라이브러리에서 음악을 선택하세요", 14, SECONDARY, Typeface.NORMAL);
        artist.setGravity(Gravity.CENTER);
        page.addView(artist, matchWrap());

        View spacer = new View(this);
        page.addView(spacer, new LinearLayout.LayoutParams(1, 0, 1));

        LinearLayout progress = new LinearLayout(this);
        progress.setOrientation(LinearLayout.VERTICAL);
        View trackLine = new View(this);
        trackLine.setBackgroundColor(Color.rgb(65, 71, 80));
        progress.addView(trackLine, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(3)));
        LinearLayout.LayoutParams progressParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        progressParams.bottomMargin = dp(20);
        page.addView(progress, progressParams);

        LinearLayout controls = new LinearLayout(this);
        controls.setGravity(Gravity.CENTER);
        TextView previous = control("Ⅱ◀", 22, SECONDARY);
        TextView play = control("▶", 27, PRIMARY);
        TextView next = control("▶Ⅱ", 22, SECONDARY);
        controls.addView(previous, new LinearLayout.LayoutParams(dp(64), dp(64)));
        controls.addView(play, new LinearLayout.LayoutParams(dp(76), dp(76)));
        controls.addView(next, new LinearLayout.LayoutParams(dp(64), dp(64)));
        page.addView(controls);

        TextView footer = text("재생 기능은 음악 엔진 추가 후 활성화됩니다.", 11, SECONDARY, Typeface.NORMAL);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(12), 0, dp(10));
        page.addView(footer, matchWrap());
        return page;
    }

    private TextView tab(String value) {
        TextView view = text(value, 14, SECONDARY, Typeface.BOLD);
        view.setGravity(Gravity.CENTER);
        view.setBackground(tabBackground(false));
        return view;
    }

    private GradientDrawable tabBackground(boolean selected) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(selected ? Color.rgb(39, 44, 52) : Color.TRANSPARENT);
        drawable.setCornerRadius(dp(5));
        if (selected) drawable.setStroke(dp(1), Color.rgb(65, 74, 84));
        return drawable;
    }

    private TextView control(String value, int size, int color) {
        TextView view = text(value, size, color, Typeface.NORMAL);
        view.setGravity(Gravity.CENTER);
        return view;
    }

    private TextView text(String value, int size, int color, int style) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setTypeface(Typeface.DEFAULT, style);
        view.setIncludeFontPadding(true);
        return view;
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private int dp(float value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
