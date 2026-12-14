package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public abstract class BX0 {
    public static final AX0 a = new AX0(60, (int) 30.0d, (int) 25.0d);

    public static C7336rH0 a(Context context) {
        AX0 ax0D = d(context);
        return new C7336rH0(ax0D.c, 1.0d, ax0D.b);
    }

    public static LK0 b(Context context) {
        AX0 ax0D = d(context);
        int iMin = Math.min(35, ax0D.a - 1);
        return new LK0(ax0D.a, iMin < 1 ? 1 : iMin, 30, 15, 15, 10, 15, 15, 10, 5, 10, 10, 15);
    }

    public static AX0 c(Context context, AX0 ax0) {
        int i = AbstractC9316yf3.i(ax0.a, 20, 120);
        int i2 = AbstractC9316yf3.i(ax0.b, 5, 100);
        int i3 = AbstractC9316yf3.i(ax0.c, 5, 100);
        AX0 ax1 = new AX0(i, i2, i3);
        context.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putInt("tuning_hot_lead_score", i).putInt("tuning_leads_drop_pct", i2).putInt("tuning_cpl_rise_pct", i3).apply();
        return ax1;
    }

    public static AX0 d(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_marketing", 0);
        AX0 ax0 = a;
        return new AX0(AbstractC9316yf3.i(sharedPreferences.getInt("tuning_hot_lead_score", ax0.a), 20, 120), AbstractC9316yf3.i(sharedPreferences.getInt("tuning_leads_drop_pct", ax0.b), 5, 100), AbstractC9316yf3.i(sharedPreferences.getInt("tuning_cpl_rise_pct", ax0.c), 5, 100));
    }
}
