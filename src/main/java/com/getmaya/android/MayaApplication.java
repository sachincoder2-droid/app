package com.getmaya.android;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import defpackage.AG2;
import defpackage.AbstractC1743Qt1;
import defpackage.AbstractC2873ac2;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC3434ch3;
import defpackage.AbstractC3436ci0;
import defpackage.AbstractC3538d53;
import defpackage.AbstractC3692df3;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC4207fb3;
import defpackage.AbstractC4691hP0;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5651l00;
import defpackage.AbstractC5868ln2;
import defpackage.AbstractC6190n03;
import defpackage.AbstractC8319ux2;
import defpackage.AbstractC8746wY2;
import defpackage.BG2;
import defpackage.C1381Nh;
import defpackage.C1702Qj0;
import defpackage.C1903Sh1;
import defpackage.C2007Th1;
import defpackage.C2111Uh1;
import defpackage.C2215Vh1;
import defpackage.C2817aP0;
import defpackage.C2823aQ2;
import defpackage.C4103fC0;
import defpackage.C4423gP0;
import defpackage.C5248jV;
import defpackage.C5911ly1;
import defpackage.C6052mV;
import defpackage.C6390nk0;
import defpackage.C7345rJ1;
import defpackage.C8599w01;
import defpackage.C8806wl1;
import defpackage.C8867x01;
import defpackage.C9135y01;
import defpackage.EF2;
import defpackage.ExecutorC8203uX;
import defpackage.F63;
import defpackage.I91;
import defpackage.Ke3;
import defpackage.NU1;
import defpackage.OO0;
import defpackage.QA0;
import defpackage.S72;
import defpackage.W83;
import defpackage.XO0;
import java.io.File;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/MayaApplication;", "Landroid/app/Application;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class MayaApplication extends Application {
    public static volatile Context O;

    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    @Override // android.app.Application
    public final void onCreate() {
        Object nu1;
        Object nu2;
        String strD;
        String strD2;
        long j;
        String strA;
        String str;
        String str2;
        super.onCreate();
        O = getApplicationContext();
        if (!W83.a) {
            W83.a = true;
            final Context applicationContext = getApplicationContext();
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: av1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    try {
                        W83.n(applicationContext, thread.getName(), th);
                    } catch (Throwable unused) {
                    }
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            });
        }
        try {
            AbstractC3806e6.b(this);
        } catch (Throwable unused) {
        }
        Object obj = BG2.a;
        if (!BG2.b) {
            synchronized (BG2.a) {
                BG2.d(this);
            }
        }
        AbstractC5030if3.f(AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b)), null, 0, new AG2(this, null), 3);
        try {
            Context applicationContext2 = getApplicationContext();
            SharedPreferences sharedPreferences = applicationContext2.getSharedPreferences("maya_wake_comeback", 0);
            if (!sharedPreferences.getBoolean("done_5_2_35", false)) {
                boolean z = Ke3.b(applicationContext2).b;
                if (!z) {
                    Ke3.d(applicationContext2, "keep_wake_word", true);
                }
                AbstractC5030if3.f(AbstractC8746wY2.d(AbstractC5651l00.b), null, 0, new C2823aQ2(applicationContext2, sharedPreferences, z, null), 3);
            }
        } catch (Exception unused2) {
        }
        try {
            C1381Nh.O.b(this);
        } catch (Throwable unused3) {
        }
        C2215Vh1 c2215Vh1 = C2215Vh1.a;
        try {
            C2215Vh1.h = getApplicationContext();
            SharedPreferences sharedPreferences2 = getApplicationContext().getSharedPreferences("maya_model_runtime", 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2007Th1 c2007Th1 = !sharedPreferences2.contains("stage") ? null : new C2007Th1(sharedPreferences2.getLong("handled", 0L), sharedPreferences2.getInt("stage", 0), sharedPreferences2.getInt("generation", 0));
            if (c2007Th1 == null) {
                j = 0;
            } else if (c2007Th1.c == 2) {
                j = c2007Th1.b;
            } else if (c2007Th1.a > 0) {
                j = jCurrentTimeMillis;
            } else {
                j = 0;
            }
            C2111Uh1 c2111Uh1G = AbstractC3538d53.g(c2007Th1, C2215Vh1.b(j, this), jCurrentTimeMillis);
            C2215Vh1.b = c2111Uh1G.a.a;
            if (!AbstractC2894ag3.b(c2007Th1, c2111Uh1G.a)) {
                sharedPreferences2.edit().putInt("stage", c2111Uh1G.a.a).putLong("handled", c2111Uh1G.a.b).putInt("generation", c2111Uh1G.a.c).apply();
            }
            C1903Sh1 c1903Sh1 = c2111Uh1G.b;
            C5248jV c5248jVA = (c1903Sh1 != null || C2215Vh1.b > 0) ? C2215Vh1.a() : null;
            if (c5248jVA == null || (strA = c5248jVA.a()) == null) {
                strA = "not reported";
            }
            String str3 = "?";
            if (c1903Sh1 != null && C2215Vh1.b >= 2) {
                C2215Vh1.c = true;
                File file = AbstractC3806e6.a;
                String str4 = c1903Sh1.c;
                if (str4.length() != 0) {
                    str3 = str4;
                }
                AbstractC3806e6.c("MODELS guard — stage 2 (off): the model runtime crashed again on the careful rung, thread " + ((Object) str3) + "; cores online " + strA + ". Wake word and every on-device model are off on this phone");
            } else if (c1903Sh1 != null) {
                File file2 = AbstractC3806e6.a;
                String str5 = c1903Sh1.c;
                if (str5.length() != 0) {
                    str3 = str5;
                }
                AbstractC3806e6.c("MODELS guard — stage 1 (careful): the last native crash was in the model runtime, thread " + ((Object) str3) + "; cores online " + strA);
            } else if (c2007Th1 != null && c2007Th1.c != 2 && C2215Vh1.b > 0) {
                File file3 = AbstractC3806e6.a;
                int i = C2215Vh1.b;
                int i2 = C2215Vh1.b;
                if (i2 != 0) {
                    str2 = i2 != 1 ? "off" : "careful";
                } else {
                    str2 = "normal";
                }
                AbstractC3806e6.c("MODELS guard — stage " + i + " (" + str2 + "): carried over from stage " + c2007Th1.a + " of the earlier ladder; cores online " + strA);
            } else if (C2215Vh1.b > 0) {
                File file4 = AbstractC3806e6.a;
                int i3 = C2215Vh1.b;
                int i4 = C2215Vh1.b;
                if (i4 != 0) {
                    str = i4 != 1 ? "off" : "careful";
                } else {
                    str = "normal";
                }
                AbstractC3806e6.c("MODELS guard — holding stage " + i3 + " (" + str + "); cores online " + strA);
            }
            C2215Vh1.g();
        } catch (Throwable unused4) {
        }
        try {
            SharedPreferences sharedPreferences3 = getApplicationContext().getSharedPreferences("maya_safe_start", 0);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j2 = sharedPreferences3.getLong("until", 0L);
            int i5 = sharedPreferences3.getInt("version", 0);
            if (j2 <= jCurrentTimeMillis2 || i5 != 262) {
                C6052mV c6052mVS = AbstractC6190n03.s(AbstractC3434ch3.c(this), jCurrentTimeMillis2, sharedPreferences3.getLong("ignore_before", 0L));
                if (c6052mVS.a) {
                    AbstractC3434ch3.a = true;
                    AbstractC3434ch3.b = true;
                    sharedPreferences3.edit().putLong("until", jCurrentTimeMillis2 + 43200000).putInt("version", 262).apply();
                    File file5 = AbstractC3806e6.a;
                    long j3 = 1000;
                    AbstractC3806e6.c("SAFE start — 3 native crashes in " + (c6052mVS.b / j3) + "s, the last " + (c6052mVS.c / j3) + "s ago: wake word, 3D character and wallpaper player off for 12h");
                }
            } else {
                AbstractC3434ch3.a = true;
                AbstractC3806e6.c("SAFE start — light mode still held (wake word, 3D character and wallpaper player off)");
            }
        } catch (Throwable unused5) {
        }
        int[] iArr = C4103fC0.a;
        String strD3 = C4103fC0.d(this);
        if (strD3 != null && !strD3.equalsIgnoreCase((String) C4103fC0.b.getValue())) {
            C4103fC0.c = true;
        }
        C4103fC0.b(this);
        try {
            I91 i91 = I91.a;
            I91.a(this);
        } catch (Throwable unused6) {
        }
        try {
            S72 s72D = S72.g.d(this);
            String str6 = "";
            if (s72D.u() && (strD2 = s72D.D("prompt_bundle_json")) != null) {
                str6 = strD2;
            }
            if (str6.length() > 0) {
                AbstractC3692df3.c(str6);
            }
        } catch (Throwable unused7) {
        }
        try {
            String str7 = AbstractC2873ac2.a;
            S72 s72D2 = S72.g.d(this);
            String str8 = "";
            if (s72D2.u() && (strD = s72D2.D("skill_bundle_json")) != null) {
                str8 = strD;
            }
            AbstractC2873ac2.a(str8);
        } catch (Throwable unused8) {
        }
        AbstractC4207fb3.q("tool-bundle", new QA0(this, 11));
        Set set = AbstractC3436ci0.a;
        try {
            nu2 = getApplicationContext().getSharedPreferences("maya_free_tools", 0).getString("names", null);
        } catch (Throwable th) {
            nu2 = new NU1(th);
        }
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        String str9 = (String) nu2;
        if (str9 != null) {
            AbstractC3436ci0.c = AbstractC3436ci0.b(AbstractC5868ln2.d0(str9, new char[]{','}, 0, 6));
        }
        C4423gP0 c4423gP0 = AbstractC4691hP0.a;
        try {
            nu1 = getApplicationContext().getSharedPreferences("maya_live_remote", 0).getString("config", null);
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str10 = (String) nu1;
        if (str10 != null) {
            try {
                AbstractC4691hP0.a = AbstractC4691hP0.f(new JSONObject(str10));
            } catch (Throwable unused9) {
            }
        }
        C5911ly1 c5911ly1B = AbstractC4691hP0.b(this);
        long jLongValue = ((Number) c5911ly1B.O).longValue();
        long jLongValue2 = ((Number) c5911ly1B.P).longValue();
        OO0 oo0 = OO0.j;
        synchronized (oo0) {
            oo0.b = jLongValue;
            oo0.c = jLongValue2;
        }
        C5911ly1 c5911ly1C = AbstractC4691hP0.c(this);
        long jLongValue3 = ((Number) c5911ly1C.O).longValue();
        XO0 xo0 = (XO0) c5911ly1C.P;
        C2817aP0 c2817aP0 = C2817aP0.f;
        synchronized (c2817aP0) {
            if (xo0 != null) {
                if (!xo0.a()) {
                    c2817aP0.b = jLongValue3;
                    c2817aP0.c = xo0;
                }
            }
        }
        try {
            C1702Qj0 c1702Qj0 = C6390nk0.a;
            C6390nk0.d(this);
        } catch (Throwable unused10) {
        }
        try {
            EF2.c(this);
        } catch (Throwable unused11) {
        }
        try {
            AbstractC8319ux2.b(this);
        } catch (Throwable unused12) {
        }
        try {
            C8806wl1.a.c(this);
        } catch (Throwable unused13) {
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        AbstractC5030if3.f(AbstractC8746wY2.d(executorC8203uX), null, 0, new C8599w01(this, null), 3);
        AbstractC5030if3.f(AbstractC8746wY2.d(executorC8203uX), null, 0, new C8867x01(this, null), 3);
        AbstractC5030if3.f(AbstractC8746wY2.d(executorC8203uX), null, 0, new C9135y01(this, null), 3);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        try {
            C7345rJ1 c7345rJ1 = C7345rJ1.a;
            C7345rJ1.h("low-memory");
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (i == 10 || i == 15 || i >= 40) {
            try {
                C7345rJ1 c7345rJ1 = C7345rJ1.a;
                C7345rJ1.h("level=" + i);
            } catch (Throwable unused) {
            }
        }
        if (i < 15) {
            return;
        }
        try {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("MEM trim level=" + i + " — avatar GL released");
        } catch (Throwable unused2) {
        }
    }
}
