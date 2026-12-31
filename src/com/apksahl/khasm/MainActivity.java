package com.apksahl.khasm;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.apksahl.uikit.Ui;

/** حاسبة الخصم — APKSahl. تحسب السعر بعد الخصم ومقدار التوفير من السعر الأصلي ونسبة الخصم. */
public class MainActivity extends Activity {
    private Ui u;
    private EditText price, discount;
    private LinearLayout out, res;
    private TextView big, sub, hint;
    private final TextView[] vals = new TextView[4];
    private final String[] keys = {"السعر قبل الخصم", "قيمة الخصم", "السعر بعد الخصم", "نسبة الخصم المطبّقة"};

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        u = new Ui(this);
        int c1 = 0xFF9C3D2E, c2 = 0xFFE07A5F;
        u.statusBar(c1);
        LinearLayout root = u.col();
        root.setBackgroundColor(u.bg);
        root.addView(u.hero("أدوات APK سهل", "حاسبة الخصم", "أدخل السعر الأصلي ونسبة الخصم، واحصل على السعر النهائي ومقدار ما وفّرته في أقل من ثانية.", c1, c2));

        LinearLayout body = u.body();
        LinearLayout card = u.card();
        card.addView(u.tv("بيانات الخصم", 16, u.ink, true));
        card.addView(u.tv("السعر الأصلي (قبل الخصم)", 13.5f, u.muted, false), u.match(12));
        price = u.input("مثال: 250", true);
        card.addView(price, u.match(4));
        card.addView(u.tv("نسبة الخصم (%)", 13.5f, u.muted, false), u.match(10));
        discount = u.input("مثال: 30", true);
        card.addView(discount, u.match(4));
        hint = u.tv("مثال: سعر 250 وخصم 30% ← السعر النهائي 175 والتوفير 75.", 12.5f, u.muted, false);
        card.addView(hint, u.match(8));
        TextView btn = u.button("احسب السعر بعد الخصم", c1, c2);
        card.addView(btn);
        body.addView(card);

        out = u.col();
        out.setBackground(u.rd(0xFF2B1511, 22));
        out.setPadding(u.dp(18), u.dp(18), u.dp(18), u.dp(18));
        out.setLayoutParams(u.match(14));
        out.setVisibility(View.GONE);
        out.addView(u.tv("السعر النهائي بعد الخصم", 13, 0xFFF2B8A6, true));
        big = u.tv("", 30, 0xFFFFFFFF, true);
        out.addView(big, u.match(4));
        sub = u.tv("", 13.5f, 0xFFF6C89F, true);
        out.addView(sub, u.match(6));
        body.addView(out);

        res = u.card();
        res.addView(u.tv("تفاصيل الحساب", 16, u.ink, true));
        res.addView(u.divider());
        for (int i = 0; i < keys.length; i++) {
            LinearLayout r = u.row();
            r.setPadding(0, u.dp(6), 0, u.dp(6));
            r.addView(u.tv(keys[i], 13.5f, u.muted, false), u.weight(1f));
            vals[i] = u.tv("—", 14, u.ink, true);
            vals[i].setGravity(Gravity.END);
            r.addView(vals[i]);
            res.addView(r);
        }
        res.setVisibility(View.GONE);
        body.addView(res);

        btn.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { calc(); } });
        root.addView(body);
        setContentView(u.scroll(root));
    }

    private void fail(String msg) {
        hint.setText(msg);
        hint.setTextColor(u.bad);
        out.setVisibility(View.GONE);
        res.setVisibility(View.GONE);
    }

    private void calc() {
        double p = Ui.parse(price.getText().toString());
        double d = Ui.parse(discount.getText().toString());
        if (Double.isNaN(p) || p <= 0 || p > 1e12) { fail("أدخل السعر الأصلي بالأرقام (أكبر من صفر)."); return; }
        if (Double.isNaN(d) || d < 0 || d > 100) { fail("أدخل نسبة الخصم بين 0 و100 (مثال: 30)."); return; }
        hint.setText("مثال: سعر 250 وخصم 30% ← السعر النهائي 175 والتوفير 75.");
        hint.setTextColor(u.muted);
        double saved = p * d / 100.0;
        double finalPrice = p - saved;
        big.setText(Ui.num(finalPrice, 2));
        sub.setText("وفّرت " + Ui.num(saved, 2) + " — أي بنسبة " + Ui.num(d, 2) + "% من السعر الأصلي");
        vals[0].setText(Ui.num(p, 2));
        vals[1].setText(Ui.num(saved, 2));
        vals[2].setText(Ui.num(finalPrice, 2));
        vals[3].setText(Ui.num(d, 2) + "%");
        out.setVisibility(View.VISIBLE);
        res.setVisibility(View.VISIBLE);
    }
}
