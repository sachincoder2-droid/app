package com.getmaya.android.ui.facelock;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import defpackage.A03;
import defpackage.AB1;
import defpackage.AN;
import defpackage.AbstractActivityC9503zN;
import defpackage.AbstractC0186Bu;
import defpackage.AbstractC1258Mc0;
import defpackage.AbstractC1329Mu;
import defpackage.AbstractC1743Qt1;
import defpackage.AbstractC1837Rr;
import defpackage.AbstractC2850aX1;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2904ai3;
import defpackage.AbstractC3172bi3;
import defpackage.AbstractC3806e6;
import defpackage.AbstractC4857i13;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC5416k63;
import defpackage.AbstractC5651l00;
import defpackage.AbstractC5952m63;
import defpackage.AbstractC6079mb1;
import defpackage.AbstractC6494o8;
import defpackage.AbstractC6552oM;
import defpackage.AbstractC7183qh3;
import defpackage.AbstractC8011tn2;
import defpackage.AbstractC8255ui;
import defpackage.AbstractC8746wY2;
import defpackage.AbstractC8765wc3;
import defpackage.AbstractC9355yo2;
import defpackage.BG2;
import defpackage.BO1;
import defpackage.BR2;
import defpackage.C0835Ia0;
import defpackage.C0892Io1;
import defpackage.C1703Qj1;
import defpackage.C1794Rg0;
import defpackage.C2045Tr;
import defpackage.C2175Ux1;
import defpackage.C2527Yh1;
import defpackage.C2544Yl2;
import defpackage.C3118bX1;
import defpackage.C3264c42;
import defpackage.C3639dU;
import defpackage.C4506gi;
import defpackage.C4643hD0;
import defpackage.C4962iQ;
import defpackage.C5368jw2;
import defpackage.C6300nQ;
import defpackage.C6536oI;
import defpackage.C7639sQ;
import defpackage.C7748sp;
import defpackage.C8124uD0;
import defpackage.C8289uq0;
import defpackage.C8375v90;
import defpackage.C8427vM;
import defpackage.C9131xz2;
import defpackage.C9522zR2;
import defpackage.CR2;
import defpackage.DA2;
import defpackage.E51;
import defpackage.ER2;
import defpackage.F51;
import defpackage.F63;
import defpackage.FR2;
import defpackage.GD0;
import defpackage.GR2;
import defpackage.Gg3;
import defpackage.H53;
import defpackage.HR2;
import defpackage.IH;
import defpackage.IR2;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC2611Zc1;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC4174fU;
import defpackage.InterfaceC5041ii;
import defpackage.InterfaceC5228jQ;
import defpackage.InterfaceC6289nN0;
import defpackage.JN;
import defpackage.K4;
import defpackage.KM;
import defpackage.MM;
import defpackage.MP;
import defpackage.NU1;
import defpackage.PP;
import defpackage.PU1;
import defpackage.Q50;
import defpackage.Qh3;
import defpackage.RW1;
import defpackage.U63;
import defpackage.UG2;
import defpackage.UK1;
import defpackage.Ve3;
import defpackage.WK1;
import defpackage.XU;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/getmaya/android/ui/facelock/WatchmanActivity;", "LzN;", "<init>", "()V", "Zf3", "zR2", "s", "app_release"}, k = 1, mv = {1, 9, 0})
public final class WatchmanActivity extends AbstractActivityC9503zN {
    public static volatile WatchmanActivity q0;
    public final C2544Yl2 i0 = U63.a(new C9522zR2(R.string.settings_safety_watchman_starting, 0, "", 0, null));
    public final C3639dU j0 = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public final C3264c42 k0 = new C3264c42();
    public volatile List l0 = Q50.O;
    public volatile long m0;
    public volatile long n0;
    public volatile boolean o0;
    public volatile boolean p0;

    public static final void m(WatchmanActivity watchmanActivity, int i, int i2, String str, int i3, Integer num, String str2, boolean z, FR2 fr2, FR2 fr3, C7639sQ c7639sQ, int i4) {
        MP mp;
        MP mp2;
        float f;
        String strC;
        String strH;
        int i5;
        watchmanActivity.getClass();
        c7639sQ.d0(235029219);
        InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        A03.e(c7639sQ, new CR2(watchmanActivity, null), UG2.a);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        FillElement fillElement = d.c;
        long j = C8427vM.b;
        GD0 gd0 = AbstractC5416k63.a;
        InterfaceC3170bi1 interfaceC3170bi1B = a.b(fillElement, j, gd0);
        c7639sQ.b0(-149189282);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC1329Mu.a(c7639sQ);
        }
        C1703Qj1 c1703Qj1 = (C1703Qj1) objQ;
        c7639sQ.r(false);
        c7639sQ.b0(-149187390);
        boolean z2 = (((i4 & 234881024) ^ 100663296) > 67108864 && c7639sQ.g(fr3)) || (i4 & 100663296) == 67108864;
        Object objQ2 = c7639sQ.Q();
        if (z2 || objQ2 == c6536oI) {
            objQ2 = new K4(24, fr3);
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(a.d(interfaceC3170bi1B, c1703Qj1, null, false, null, null, (InterfaceC0035Ai0) objQ2, 28), 18);
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
        int i6 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z3) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp3 = C4962iQ.f;
        Ve3.g(c7639sQ, mp3, mmA);
        MP mp4 = C4962iQ.e;
        Ve3.g(c7639sQ, mp4, ab1N);
        MP mp5 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
            AbstractC6494o8.n(i6, c7639sQ, i6, mp5);
        }
        MP mp6 = C4962iQ.d;
        Ve3.g(c7639sQ, mp6, interfaceC3170bi1C);
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
        int i7 = c7639sQ.P;
        AB1 ab1N2 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
        if (!z3) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp3, c3118bX1B);
        Ve3.g(c7639sQ, mp4, ab1N2);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
            AbstractC6494o8.n(i7, c7639sQ, i7, mp5);
        }
        Ve3.g(c7639sQ, mp6, interfaceC3170bi1C2);
        AbstractC1837Rr.a(a.b(AbstractC7183qh3.a(d.l(c2527Yh1, 10), RW1.a), num == null ? Qh3.d(4293870660L) : C8427vM.c, gd0), c7639sQ, 0);
        float f2 = 8;
        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
        String strJ = AbstractC5952m63.j(R.string.settings_safety_watchman_header, new Object[]{AbstractC5952m63.i(i, c7639sQ)}, c7639sQ);
        long j2 = C8427vM.d;
        DA2.b(strJ, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.P(), c7639sQ, 384, 0, 65530);
        c7639sQ.r(true);
        float f3 = 12;
        float f4 = 24;
        InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh1, f3, c7639sQ, c2527Yh1, 1.0f), 0.75f), RW1.b(f4)), Qh3.d(4279046945L), gd0);
        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
        int i8 = c7639sQ.P;
        AB1 ab1N3 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
        if (!z3) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp3, interfaceC2611Zc1E);
        Ve3.g(c7639sQ, mp4, ab1N3);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
            mp = mp5;
            AbstractC6494o8.n(i8, c7639sQ, i8, mp);
        } else {
            mp = mp5;
        }
        Ve3.g(c7639sQ, mp6, interfaceC3170bi1C3);
        if (num == null) {
            c7639sQ.b0(978907428);
            watchmanActivity.l(str2, interfaceC6289nN0, c7639sQ, ((i4 >> 15) & 14) | 576);
            c7639sQ.r(false);
            mp2 = mp;
            f = f3;
        } else {
            c7639sQ.b0(978989640);
            String strI = AbstractC5952m63.i(num.intValue(), c7639sQ);
            C4506gi.a.a();
            mp2 = mp;
            f = f3;
            DA2.b(strI, androidx.compose.foundation.layout.a.m(c2527Yh1, f4), C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 48, 0, 65016);
            c7639sQ.r(false);
        }
        c7639sQ.r(true);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
        if (i3 > 0) {
            c7639sQ.b0(14483853);
            strC = AbstractC5952m63.h(R.plurals.settings_safety_watchman_faces, i3, new Object[]{String.valueOf(i3)}, c7639sQ);
            c7639sQ.r(false);
        } else {
            strC = PU1.c(c7639sQ, 14487310, R.string.settings_safety_watchman_nobody, c7639sQ, false);
        }
        DA2.b(strC, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 384, 0, 65530);
        if (!AbstractC8011tn2.o(str)) {
            c7639sQ.b0(14493371);
            strH = AbstractC5952m63.h(R.plurals.settings_safety_watchman_alerts_last, i2, new Object[]{String.valueOf(i2), str}, c7639sQ);
            c7639sQ.r(false);
        } else {
            c7639sQ.b0(14497296);
            strH = AbstractC5952m63.h(R.plurals.settings_safety_watchman_alerts, i2, new Object[]{String.valueOf(i2)}, c7639sQ);
            c7639sQ.r(false);
        }
        String str3 = strH;
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        DA2.b(str3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
        c7639sQ.b0(14503621);
        if (z) {
            i5 = 6;
        } else {
            String strD = PU1.d(c2527Yh1, 6, c7639sQ, R.string.settings_safety_watchman_plug_in, c7639sQ);
            c4506gi.a();
            i5 = 6;
            DA2.b(strD, null, C4506gi.c().m, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
        }
        c7639sQ.r(false);
        InterfaceC3170bi1 interfaceC3170bi1F = AbstractC9355yo2.f(c2527Yh1, 16, c7639sQ, c2527Yh1, 1.0f);
        MM mmA2 = KM.a(AbstractC8255ui.g(f2), C8289uq0.a0, c7639sQ, i5);
        int i9 = c7639sQ.P;
        AB1 ab1N4 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1F);
        if (!z3) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp3, mmA2);
        Ve3.g(c7639sQ, mp4, ab1N4);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
            AbstractC6494o8.n(i9, c7639sQ, i9, mp2);
        }
        Ve3.g(c7639sQ, mp6, interfaceC3170bi1C4);
        C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
        c4506gi.a();
        IH.c(fr2, d.d(c2527Yh1, 1.0f), false, RW1.b(14), AbstractC0186Bu.a(C4506gi.c().o, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, PP.a, c7639sQ, (14 & (i4 >> 21)) | 805306416, 484);
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ, true, true);
        if (bo1G != null) {
            bo1G.d = new C7748sp(watchmanActivity, i, i2, str, i3, num, str2, z, fr2, fr3, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x026e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:96:0x025e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0265  */
    public static final Object n(WatchmanActivity watchmanActivity, IR2 ir2, byte[] bArr, InterfaceC4174fU interfaceC4174fU) {
        HR2 hr2;
        Object nu1;
        String strQ;
        String strH;
        Object value;
        C9522zR2 c9522zR2;
        Object next;
        watchmanActivity.getClass();
        if (interfaceC4174fU instanceof HR2) {
            hr2 = (HR2) interfaceC4174fU;
            int i = hr2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                hr2.T = i - Integer.MIN_VALUE;
            } else {
                hr2 = new HR2(watchmanActivity, interfaceC4174fU);
            }
        } else {
            hr2 = new HR2(watchmanActivity, interfaceC4174fU);
        }
        Object objB = hr2.R;
        XU xu = XU.O;
        int i2 = hr2.T;
        try {
            if (i2 == 0) {
                Gg3.i(objB);
                boolean z = ir2.a;
                List list = ir2.b;
                if (z && (!list.isEmpty())) {
                    strQ = "Unknown face + ".concat(AbstractC6552oM.Q(list, null, null, null, null, 63));
                } else {
                    strQ = z ? "" : AbstractC6552oM.Q(list, null, null, null, null, 63);
                }
                String str = AbstractC8011tn2.o(strQ) ? "Unknown face" : strQ;
                if (ir2.a && (!ir2.b.isEmpty())) {
                    strH = AbstractC8765wc3.h(watchmanActivity, R.string.settings_safety_watchman_unknown_plus, AbstractC6552oM.Q(ir2.b, null, null, null, null, 63));
                } else {
                    strH = ir2.a ? AbstractC8765wc3.h(watchmanActivity, R.string.settings_safety_attempts_unknown_face, new Object[0]) : strQ;
                }
                long jB = AbstractC4857i13.b(watchmanActivity.getApplicationContext(), "watchman", strQ, "watchman", bArr);
                C2544Yl2 c2544Yl2 = watchmanActivity.i0;
                do {
                    value = c2544Yl2.getValue();
                    c9522zR2 = (C9522zR2) value;
                } while (!c2544Yl2.h(value, C9522zR2.a(c9522zR2, 0, c9522zR2.b + 1, strH, 0, null, 25)));
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("WATCHMAN alert stranger=" + ir2.a + " known=" + ir2.b.size());
                try {
                    NotificationManager notificationManager = (NotificationManager) watchmanActivity.getSystemService(NotificationManager.class);
                    if (notificationManager != null) {
                        notificationManager.createNotificationChannel(new NotificationChannel("maya_watchman", AbstractC8765wc3.h(watchmanActivity, R.string.settings_safety_watchman_channel, new Object[0]), 4));
                        C0892Io1 c0892Io1 = new C0892Io1(watchmanActivity, "maya_watchman");
                        c0892Io1.B.icon = android.R.drawable.ic_menu_camera;
                        c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(watchmanActivity, R.string.settings_safety_watchman_notif_title, strH));
                        c0892Io1.f = C0892Io1.c(AbstractC8765wc3.h(watchmanActivity, R.string.settings_safety_watchman_notif_text, new Object[0]));
                        c0892Io1.d(16, true);
                        notificationManager.notify(7343, c0892Io1.b());
                    }
                } catch (Throwable unused) {
                }
                boolean z2 = ir2.a;
                H53 h53 = C0835Ia0.b;
                if (z2 && h53.m(watchmanActivity.getApplicationContext()).a.getBoolean("watch_say_stranger", true)) {
                    GD0 gd0 = MayaForegroundService.T5;
                    List list2 = ir2.b;
                    MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
                    if (mayaForegroundService != null) {
                        AbstractC5030if3.f(mayaForegroundService.O, null, 0, new F51(mayaForegroundService, list2, null), 3);
                    }
                } else if (!ir2.b.isEmpty()) {
                    GD0 gd1 = MayaForegroundService.T5;
                    List list3 = ir2.b;
                    MayaForegroundService mayaForegroundService2 = MayaForegroundService.z6;
                    if (mayaForegroundService2 != null && !list3.isEmpty()) {
                        AbstractC5030if3.f(mayaForegroundService2.O, null, 0, new E51(mayaForegroundService2, list3, null), 3);
                    }
                }
                if (h53.m(watchmanActivity.getApplicationContext()).a.getBoolean("watch_telegram", true)) {
                    Iterator it = AbstractC4857i13.d(watchmanActivity.getApplicationContext()).iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((C8124uD0) next).a != jB);
                    C8124uD0 c8124uD0 = (C8124uD0) next;
                    String str2 = c8124uD0 != null ? c8124uD0.f : null;
                    String str3 = str2 != null ? str2 : "";
                    String strJ = AbstractC1258Mc0.j("Maya watchman: ", str, " seen at ", new SimpleDateFormat("h:mm a", Locale.US).format(new Date()));
                    C5368jw2 c5368jw2 = new C5368jw2(watchmanActivity.getApplicationContext());
                    if (!AbstractC8011tn2.o(str3)) {
                        JSONObject jSONObjectPut = new JSONObject().put("path", str3).put("caption", strJ);
                        hr2.T = 1;
                        objB = c5368jw2.b("telegram_send_file", jSONObjectPut, hr2);
                        if (objB == xu) {
                            return xu;
                        }
                        nu1 = (JSONObject) objB;
                        JSONObject jSONObject = (JSONObject) (nu1 instanceof NU1 ? null : nu1);
                        File file2 = AbstractC3806e6.a;
                        AbstractC6079mb1.k("WATCHMAN telegram ok=", jSONObject == null && jSONObject.optBoolean("success"));
                    } else {
                        JSONObject jSONObjectPut2 = new JSONObject().put("text", strJ);
                        hr2.T = 2;
                        objB = c5368jw2.b("telegram_send_message", jSONObjectPut2, hr2);
                        if (objB == xu) {
                            return xu;
                        }
                        nu1 = (JSONObject) objB;
                        JSONObject jSONObject2 = (JSONObject) (nu1 instanceof NU1 ? null : nu1);
                        File file3 = AbstractC3806e6.a;
                        AbstractC6079mb1.k("WATCHMAN telegram ok=", jSONObject2 == null && jSONObject2.optBoolean("success"));
                    }
                }
            } else if (i2 == 1) {
                Gg3.i(objB);
                nu1 = (JSONObject) objB;
                JSONObject jSONObject3 = (JSONObject) (nu1 instanceof NU1 ? null : nu1);
                File file4 = AbstractC3806e6.a;
                AbstractC6079mb1.k("WATCHMAN telegram ok=", jSONObject3 == null && jSONObject3.optBoolean("success"));
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objB);
                nu1 = (JSONObject) objB;
                JSONObject jSONObject4 = (JSONObject) (nu1 instanceof NU1 ? null : nu1);
                File file5 = AbstractC3806e6.a;
                AbstractC6079mb1.k("WATCHMAN telegram ok=", jSONObject4 == null && jSONObject4.optBoolean("success"));
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return UG2.a;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(BG2.i(context));
    }

    public final void l(String str, InterfaceC6289nN0 interfaceC6289nN0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1439956514);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(1587253453);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        Object obj2 = objQ;
        if (objQ == obj) {
            WK1 wk1 = new WK1(context);
            wk1.setScaleType(UK1.FILL_CENTER);
            c7639sQ.l0(wk1);
            obj2 = wk1;
        }
        WK1 wk2 = (WK1) obj2;
        Object objI = AbstractC9355yo2.i(1587257028, c7639sQ, false);
        if (objI == obj) {
            objI = Executors.newSingleThreadExecutor();
            c7639sQ.l0(objI);
        }
        c7639sQ.r(false);
        A03.a(UG2.a, new C2045Tr(context, wk2, (ExecutorService) objI, str, interfaceC6289nN0, this, 9), c7639sQ);
        androidx.compose.ui.viewinterop.a.a(new C8375v90(wk2, 4), d.c, null, c7639sQ, 48);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR2(i, 0, str, this, interfaceC6289nN0);
        }
    }

    @Override // defpackage.AbstractActivityC9503zN, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i = 1;
        super.onCreate(bundle);
        q0 = this;
        getWindow().addFlags(128);
        C0835Ia0 c0835Ia0M = C0835Ia0.b.m(this);
        String string = c0835Ia0M.a.getString("watch_lens", "back");
        String str = string != null ? string : "back";
        Intent intent = getIntent();
        this.p0 = intent != null && intent.getBooleanExtra("names", false);
        c0835Ia0M.a.edit().putLong("watch_started_at", System.currentTimeMillis()).apply();
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("WATCHMAN start lens=" + str + " names=" + this.p0);
        AbstractC5030if3.f(this.j0, null, 0, new ER2(this, null), 3);
        AN.a(this, new JN(new GR2(this, str, i), true, 1187777146));
        Window window = getWindow();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.screenBrightness = -1.0f;
        window.setAttributes(attributes);
        this.n0 = SystemClock.elapsedRealtime() + 8000;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.o0 = false;
        if (q0 == this) {
            q0 = null;
        }
        AbstractC8746wY2.f(this.j0, null);
        AbstractC3806e6.c("WATCHMAN stop");
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        this.o0 = false;
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.o0 = true;
    }
}
