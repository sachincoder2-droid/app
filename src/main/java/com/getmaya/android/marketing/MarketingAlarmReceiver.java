package com.getmaya.android.marketing;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.AbstractC0094Ax;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC7404rY0;
import defpackage.C2903ai2;
import defpackage.C4987iW0;
import defpackage.C5253jW0;
import defpackage.C5789lW0;
import defpackage.C6057mW0;
import defpackage.MW0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/marketing/MarketingAlarmReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "zU0", "app_release"}, k = 1, mv = {1, 9, 0})
public final class MarketingAlarmReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int iA;
        Context applicationContext = context.getApplicationContext();
        if (AbstractC2894ag3.b(intent.getAction(), "com.getmaya.android.marketing.DAILY_TRENDS")) {
            MW0.a(applicationContext);
            if (applicationContext.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("trends_daily", false) && applicationContext.getApplicationContext().getSharedPreferences("maya_marketing", 0).getInt("trends_last_day", -1) != (iA = C2903ai2.a())) {
                AbstractC5030if3.f(MW0.a, null, 0, new C5789lW0(applicationContext, iA, null), 3);
                return;
            }
            return;
        }
        if (AbstractC2894ag3.b(intent.getAction(), "com.getmaya.android.marketing.FOLLOWUPS_DUE")) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            AbstractC0094Ax.d(0, applicationContext, "maya_marketing").putLong("followups_announced_at", jCurrentTimeMillis).apply();
            MW0.a(applicationContext);
            AbstractC5030if3.f(MW0.a, null, 0, new C4987iW0(applicationContext, jCurrentTimeMillis, null), 3);
            return;
        }
        if (AbstractC2894ag3.b(intent.getAction(), "com.getmaya.android.marketing.WEEKLY_NUMBERS")) {
            MW0.a(applicationContext);
            if (applicationContext.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("weekly_summary", false)) {
                AbstractC5030if3.f(MW0.a, null, 0, new C6057mW0(applicationContext, null), 3);
                return;
            }
            return;
        }
        if (AbstractC2894ag3.b(intent.getAction(), "com.getmaya.android.marketing.CALENDAR_DUE")) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            List listO = AbstractC7404rY0.o(applicationContext);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listO) {
                if (((Number) obj).longValue() > jCurrentTimeMillis2) {
                    arrayList.add(obj);
                }
            }
            AbstractC0094Ax.d(0, applicationContext, "maya_marketing").putString("calendar_upcoming", AbstractC6552oM.Q(AbstractC6552oM.l0(AbstractC6552oM.j0(arrayList), 40), ",", null, null, null, 62)).apply();
            MW0.a(applicationContext);
            AbstractC5030if3.f(MW0.a, null, 0, new C5253jW0(applicationContext, null), 3);
        }
    }
}
