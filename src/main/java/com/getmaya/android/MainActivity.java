package com.getmaya.android;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.Window;
import com.getmaya.android.core.MayaForegroundService;
import defpackage.AN;
import defpackage.AbstractActivityC9503zN;
import defpackage.AbstractC0546Fg;
import defpackage.AbstractC0731Ha0;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC4986iW;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5651l00;
import defpackage.AbstractC5868ln2;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC6820pM;
import defpackage.AbstractC8011tn2;
import defpackage.AbstractC8790wh3;
import defpackage.BF0;
import defpackage.BG2;
import defpackage.Bg3;
import defpackage.C0835Ia0;
import defpackage.C0939Ja0;
import defpackage.C1281Mi;
import defpackage.C1381Nh;
import defpackage.C1385Ni;
import defpackage.C1563Pa1;
import defpackage.C1577Pe;
import defpackage.C2020Tk2;
import defpackage.C2276Vw2;
import defpackage.C2544Yl2;
import defpackage.C4103fC0;
import defpackage.C4432gR1;
import defpackage.C5730lH1;
import defpackage.C6317nU0;
import defpackage.C6585oU0;
import defpackage.C6853pU0;
import defpackage.C7121qU0;
import defpackage.C7191qj1;
import defpackage.C7324rE0;
import defpackage.C7388rU0;
import defpackage.C7394rV2;
import defpackage.C7656sU0;
import defpackage.C7662sV2;
import defpackage.C7924tU0;
import defpackage.C8460vU0;
import defpackage.C8682wI2;
import defpackage.C8728wU0;
import defpackage.C9478zG2;
import defpackage.Cg3;
import defpackage.EnumC0523Fa0;
import defpackage.EnumC0627Ga0;
import defpackage.EnumC5004ia1;
import defpackage.EnumC8942xG2;
import defpackage.GD0;
import defpackage.I2;
import defpackage.J41;
import defpackage.JN;
import defpackage.N2;
import defpackage.NR1;
import defpackage.NU1;
import defpackage.O2;
import defpackage.OU1;
import defpackage.Q50;
import defpackage.S72;
import defpackage.U63;
import defpackage.WM0;
import defpackage.XM0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/MainActivity;", "LzN;", "<init>", "()V", "rE0", "app_release"}, k = 1, mv = {1, 9, 0})
public final class MainActivity extends AbstractActivityC9503zN {
    public static final C7324rE0 n0 = new C7324rE0();
    public static volatile boolean o0;
    public static final C2544Yl2 p0;
    public static final C2544Yl2 q0;
    public static volatile String r0;
    public WM0 i0;
    public EnumC8942xG2 j0 = EnumC8942xG2.HINGLISH;
    public final N2 k0 = k(new O2(this, 17), new I2(5));
    public boolean l0;
    public boolean m0;

    static {
        C2544Yl2 c2544Yl2A = U63.a(null);
        p0 = c2544Yl2A;
        q0 = c2544Yl2A;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Object nu1;
        Object obj = BG2.a;
        EnumC8942xG2 enumC8942xG2C = BG2.c(context);
        this.j0 = enumC8942xG2C;
        try {
            Locale localeForLanguageTag = Locale.forLanguageTag(enumC8942xG2C.O);
            Configuration configuration = new Configuration();
            configuration.setLocale(localeForLanguageTag);
            configuration.setLayoutDirection(localeForLanguageTag);
            nu1 = context.createConfigurationContext(configuration);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = context;
        if (OU1.a(nu1) == null) {
            obj2 = nu1;
        }
        super.attachBaseContext((Context) obj2);
    }

    public final void l(Intent intent) {
        String stringExtra;
        if (intent != null && intent.getBooleanExtra("resume_cut", false)) {
            intent.removeExtra("resume_cut");
            this.l0 = true;
            AbstractC3806e6.c("KILL notification tapped");
        }
        if (intent == null || (stringExtra = intent.getStringExtra("kill_guide")) == null) {
            return;
        }
        intent.removeExtra("kill_guide");
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("KILL guide tapped rom=".concat(stringExtra));
    }

    public final void m(Intent intent) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("play_accept_invite")) == null) {
            return;
        }
        intent.removeExtra("play_accept_invite");
        if (AbstractC8011tn2.o(stringExtra)) {
            return;
        }
        C1381Nh.O.h("play_accept", new BF0(1, getApplicationContext(), stringExtra));
    }

    public final void n(Intent intent) {
        List listG;
        Object nu1;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (AbstractC2894ag3.b(action, "android.intent.action.SEND") || AbstractC2894ag3.b(action, "android.intent.action.SEND_MULTIPLE")) {
            if (AbstractC2894ag3.b(action, "android.intent.action.SEND")) {
                listG = AbstractC6820pM.j(intent.getParcelableExtra("android.intent.extra.STREAM"));
            } else {
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
                listG = parcelableArrayListExtra != null ? AbstractC6552oM.G(parcelableArrayListExtra) : null;
                if (listG == null) {
                    listG = Q50.O;
                }
            }
            List list = listG;
            String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
            String string = stringExtra != null ? AbstractC5868ln2.s0(stringExtra).toString() : null;
            if (string == null) {
                string = "";
            }
            String str = string;
            intent.setAction("android.intent.action.MAIN");
            intent.removeExtra("android.intent.extra.STREAM");
            if (list.isEmpty()) {
                return;
            }
            try {
                Uri referrer = getReferrer();
                nu1 = referrer != null ? referrer.getHost() : null;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            String str2 = (String) nu1;
            C2544Yl2 c2544Yl2 = p0;
            c2544Yl2.getClass();
            c2544Yl2.j(null, "chat");
            AbstractC5030if3.f(AbstractC8790wh3.a(this), null, 0, new C6317nU0(this, list, str, str2, null), 3);
        }
    }

    public final void o() {
        if (AbstractC4986iW.d(this, "android.permission.RECORD_AUDIO") == 0) {
            boolean z = this.m0;
            this.m0 = false;
            AbstractC5030if3.f(AbstractC8790wh3.a(this), null, 0, new C8460vU0(this, z, null), 3);
        } else {
            ArrayList arrayListK = AbstractC6820pM.k("android.permission.RECORD_AUDIO");
            if (Build.VERSION.SDK_INT >= 33) {
                arrayListK.add("android.permission.POST_NOTIFICATIONS");
            }
            this.k0.f(arrayListK.toArray(new String[0]));
        }
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        byte[] bArr;
        int i = 1;
        super.onCreate(bundle);
        Bg3.g(getWindow(), false);
        Window window = getWindow();
        C1563Pa1 c1563Pa1 = new C1563Pa1(getWindow().getDecorView());
        Cg3 c7662sV2 = Build.VERSION.SDK_INT >= 30 ? new C7662sV2(window, c1563Pa1) : new C7394rV2(window, c1563Pa1);
        c7662sV2.c();
        c7662sV2.i();
        S72 s72D = S72.g.d(getApplicationContext());
        this.i0 = WM0.w.v(getApplicationContext());
        int[] iArr = C4103fC0.a;
        List listE = C4103fC0.e(this);
        if (!listE.isEmpty()) {
            String str = (String) C4103fC0.b.getValue();
            int length = str.length() / 2;
            byte[] bArr2 = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 * 2;
                bArr2[i2] = (byte) (Character.digit(str.charAt(i3 + 1), 16) + (Character.digit(str.charAt(i3), 16) << 4));
            }
            String strF = C4103fC0.f(C4103fC0.c(bArr2));
            if (listE.isEmpty()) {
                C4103fC0.c = true;
                break;
            }
            Iterator it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    C4103fC0.c = true;
                    break;
                } else {
                    bArr = (byte[]) it.next();
                    int[] iArr2 = C4103fC0.a;
                }
            } while (!C4103fC0.f(C4103fC0.c(C4103fC0.c(bArr))).equalsIgnoreCase(strF));
        }
        AbstractC5030if3.f(AbstractC8790wh3.a(this), AbstractC5651l00.b, 0, new C6585oU0(this, null), 2);
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("open_route")) != null) {
            C2544Yl2 c2544Yl2 = p0;
            c2544Yl2.getClass();
            c2544Yl2.j(null, stringExtra);
            intent.removeExtra("open_route");
        }
        n(getIntent());
        Intent intent2 = getIntent();
        if (intent2 != null && intent2.getBooleanExtra("open_assistant_picker", false)) {
            intent2.removeExtra("open_assistant_picker");
            C1281Mi.a.d(this, "notification");
        }
        m(getIntent());
        l(getIntent());
        AbstractC5030if3.f(AbstractC8790wh3.a(this), null, 0, new C6853pU0(this, null), 3);
        Object obj = BG2.a;
        AbstractC5030if3.f(AbstractC8790wh3.a(this), null, 0, new C9478zG2(this, null, this.j0), 3);
        AN.a(this, new JN(new C7388rU0(s72D, this, i), true, -124920430));
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        String stringExtra = intent.getStringExtra("open_route");
        if (stringExtra != null) {
            C2544Yl2 c2544Yl2 = p0;
            c2544Yl2.getClass();
            c2544Yl2.j(null, stringExtra);
            intent.removeExtra("open_route");
        }
        n(intent);
        if (intent.getBooleanExtra("open_assistant_picker", false)) {
            intent.removeExtra("open_assistant_picker");
            C1281Mi.a.d(this, "notification");
        }
        m(intent);
        l(intent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        o0 = false;
        C2276Vw2 c2276Vw2 = C2276Vw2.a;
        C2276Vw2.n(getApplicationContext());
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0153  */
    @Override // android.app.Activity
    public final void onResume() {
        boolean z;
        boolean z2;
        C2020Tk2 c2020Tk2;
        C2020Tk2 c2020Tk3;
        super.onResume();
        int i = 1;
        o0 = true;
        C2276Vw2 c2276Vw2 = C2276Vw2.a;
        C2276Vw2.n(getApplicationContext());
        C1577Pe c1577Pe = C7191qj1.c0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1577Pe != null && c1577Pe.c == null && jCurrentTimeMillis - c1577Pe.b >= 1500) {
            c1577Pe = new C1577Pe(c1577Pe.a, c1577Pe.b, Long.valueOf(jCurrentTimeMillis), c1577Pe.d);
        }
        C7191qj1.c0 = c1577Pe;
        C8682wI2.m.k(getApplicationContext()).i();
        try {
            NR1 nr1J = NR1.e0.j(getApplicationContext());
            AbstractC5030if3.f(nr1J.e, null, 0, new C4432gR1(nr1J, null), 3);
        } catch (Throwable unused) {
        }
        GD0 gd0 = MayaForegroundService.T5;
        MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
        if (mayaForegroundService != null) {
            C0835Ia0 c0835Ia0M = C0835Ia0.b.m(mayaForegroundService.getApplicationContext());
            boolean z3 = c0835Ia0M.a.getBoolean("open_greet_on", false);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            long j = c0835Ia0M.a.getLong("open_greet_at", 0L);
            if (z3 && ((j <= 0 || jCurrentTimeMillis2 < j || jCurrentTimeMillis2 - j >= 14400000) && !mayaForegroundService.n2() && (((c2020Tk2 = mayaForegroundService.a5) == null || !c2020Tk2.c()) && ((c2020Tk3 = mayaForegroundService.d5) == null || !c2020Tk3.c())))) {
                String str = AbstractC0546Fg.a;
                if (AbstractC0546Fg.d == null) {
                    mayaForegroundService.d5 = AbstractC5030if3.f(mayaForegroundService.O, null, 0, new J41(mayaForegroundService, c0835Ia0M, null), 3);
                }
            }
        }
        C5730lH1.Y.k(getApplicationContext()).t("app open");
        if (this.i0 != null) {
            AbstractC5030if3.f(AbstractC8790wh3.a(this), null, 0, new C7656sU0(this, null), 3);
        }
        C1281Mi c1281Mi = C1281Mi.a;
        Context applicationContext = getApplicationContext();
        synchronized (c1281Mi) {
            int i2 = Build.VERSION.SDK_INT;
            C1385Ni c1385NiE = C1281Mi.e(applicationContext);
            if (i2 < 34 || c1385NiE.a == 0) {
                C2544Yl2 c2544Yl2 = C1281Mi.d;
                Boolean bool = Boolean.FALSE;
                c2544Yl2.getClass();
                c2544Yl2.j(null, bool);
            } else {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                boolean zB = C1281Mi.b(applicationContext);
                C1385Ni c1385NiA = (!zB || c1385NiE.a <= 0) ? null : C1385Ni.a(c1385NiE, 0, 0L, 0L, 0, 0, 0L, 0L, jCurrentTimeMillis3, 0L, 380);
                if (c1385NiA == null) {
                    C2544Yl2 c2544Yl3 = C1281Mi.d;
                    if (i2 < 34 || zB || c1385NiE.a <= 0) {
                        z2 = false;
                    } else {
                        long j2 = c1385NiE.b;
                        if (j2 <= 0 || jCurrentTimeMillis3 - j2 >= 604800000 || c1385NiE.i != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    }
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, boolValueOf);
                } else {
                    C1281Mi.f(applicationContext, c1385NiA);
                    C2544Yl2 c2544Yl4 = C1281Mi.d;
                    Boolean bool2 = Boolean.FALSE;
                    c2544Yl4.getClass();
                    c2544Yl4.j(null, bool2);
                    try {
                        NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService(NotificationManager.class);
                        if (notificationManager != null) {
                            notificationManager.cancel(28);
                        }
                    } catch (Throwable unused2) {
                    }
                    long j3 = c1385NiE.f;
                    boolean z4 = j3 > 0 && j3 > c1385NiE.h;
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("ASSISTANT default=true after nudge blocked=" + c1385NiE.a + " notices=" + c1385NiE.d + " tapped=" + (z4 ? "yes" : "no"));
                    z = true;
                }
            }
            z = false;
        }
        if (AbstractC4986iW.d(this, "android.permission.RECORD_AUDIO") == 0) {
            if (z) {
                GD0 gd1 = MayaForegroundService.T5;
                GD0.v(4, this, null, true);
            } else {
                GD0 gd2 = MayaForegroundService.T5;
                GD0.l(this, true);
            }
        }
        if (this.l0) {
            this.l0 = false;
            C1381Nh.O.h("cut_resume", new C7121qU0(this, i));
        }
        AbstractC5030if3.f(AbstractC8790wh3.a(this), AbstractC5651l00.b, 0, new C7924tU0(getApplicationContext(), null), 2);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        C2544Yl2 c2544Yl2 = C0939Ja0.c;
        c2544Yl2.j(null, Integer.valueOf(((Number) c2544Yl2.getValue()).intValue() + 1));
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
        if (powerManager != null && !powerManager.isInteractive()) {
            C0939Ja0.a.d();
            return;
        }
        C0939Ja0 c0939Ja0 = C0939Ja0.a;
        EnumC0627Ga0 enumC0627Ga0B = C0835Ia0.b.m(this).b();
        synchronized (c0939Ja0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            for (EnumC0523Fa0 enumC0523Fa0 : AbstractC6820pM.i(EnumC0523Fa0.SETTINGS, EnumC0523Fa0.CHATS, EnumC0523Fa0.MEMORIES)) {
                Long l = (Long) C0939Ja0.b.get(enumC0523Fa0.O);
                if (l != null) {
                    long jLongValue = l.longValue();
                    C0939Ja0.e(AbstractC0731Ha0.b(jLongValue, jElapsedRealtime, enumC0627Ga0B), enumC0523Fa0.O);
                }
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            Window window = getWindow();
            C1563Pa1 c1563Pa1 = new C1563Pa1(getWindow().getDecorView());
            Cg3 c7662sV2 = Build.VERSION.SDK_INT >= 30 ? new C7662sV2(window, c1563Pa1) : new C7394rV2(window, c1563Pa1);
            c7662sV2.c();
            c7662sV2.i();
        }
    }

    public final void p() {
        EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) MayaForegroundService.k6.O.getValue();
        if (enumC5004ia1 != EnumC5004ia1.O && enumC5004ia1 != EnumC5004ia1.S) {
            startService(new Intent(this, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.USER_STOP"));
            return;
        }
        WM0 wm0 = this.i0;
        if (wm0 == null) {
            wm0 = null;
        }
        if (wm0.g.getValue() == XM0.Q) {
            o();
        } else {
            AbstractC5030if3.f(AbstractC8790wh3.a(this), null, 0, new C8728wU0(this, null), 3);
        }
    }
}
