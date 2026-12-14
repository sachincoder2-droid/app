package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Ig, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0858Ig extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0858Ig(Object obj, Object obj2, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(3);
        this.P = i;
        this.Q = obj;
        this.S = obj2;
        this.R = interfaceC6123mk1;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1M = a.m(c2527Yh1, 16);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i2 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, c3118bX1B);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C6986pz0 c6986pz0B = Y83.a;
            if (c6986pz0B == null) {
                C6450nz0 c6450nz0 = new C6450nz0("Rounded.Folder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i3 = ZJ2.a;
                C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(10.59f, 4.59f);
                c0724Gy1C.c(10.21f, 4.21f, 9.7f, 4.0f, 9.17f, 4.0f);
                c0724Gy1C.e(4.0f);
                c0724Gy1C.d(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                c0724Gy1C.g(2.0f, 18.0f);
                c0724Gy1C.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                c0724Gy1C.f(16.0f);
                c0724Gy1C.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                c0724Gy1C.l(8.0f);
                c0724Gy1C.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                c0724Gy1C.f(-8.0f);
                c0724Gy1C.h(-1.41f, -1.41f);
                c0724Gy1C.b();
                C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c6986pz0B = c6450nz0.b();
                Y83.a = c6986pz0B;
            }
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0B, null, d.l(c2527Yh1, 18), C4506gi.c().q, c7639sQ, 432, 0);
            float f = 8;
            AbstractC4857i13.a(c7639sQ, d.l(c2527Yh1, f));
            String strI = AbstractC5952m63.i(R.string.toolsui_code_where_saved, c7639sQ);
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            String strI2 = AbstractC5952m63.i(R.string.toolsui_code_maya_works_in, c7639sQ);
            c4506gi.a();
            DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
            Context context = (Context) this.S;
            String str = "Android/data/" + context.getPackageName() + "/files/code/";
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
            float f2 = 10;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
            String strI3 = AbstractC5952m63.i(R.string.toolsui_code_exports_go, c7639sQ);
            c4506gi.a();
            DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
            String str2 = (String) interfaceC6123mk1.getValue();
            c4506gi.a();
            DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(f), C8289uq0.X, c7639sQ, 6);
            int i4 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, c3118bX1B2);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            IH.g(new C8518vh((BU0) this.Q, 7), null, false, null, null, null, null, null, null, AbstractC5220jO.d, c7639sQ, 805306368, 510);
            c7639sQ.b0(1451534187);
            if (Ch3.d(context) != null) {
                IH.g(new C1833Rq(3, interfaceC6123mk1, context), null, false, null, null, null, null, null, null, AbstractC5220jO.e, c7639sQ, 805306368, 510);
            }
            AbstractC9355yo2.l(c7639sQ, false, true, true);
        }
        return UG2.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:70:0x022b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    private final Object e(Object obj, Object obj2, Object obj3) {
        MP mp;
        MP mp2;
        ?? r12;
        boolean z;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z2) {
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
            Ve3.g(c7639sQ, mp3, c3118bX1B);
            MP mp4 = C4962iQ.e;
            Ve3.g(c7639sQ, mp4, ab1N);
            MP mp5 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp5);
            }
            MP mp6 = C4962iQ.d;
            Ve3.g(c7639sQ, mp6, interfaceC3170bi1C);
            float f = 56;
            float f2 = 12;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(c2527Yh1, f), RW1.b(f2));
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, C4506gi.c().i, AbstractC5416k63.a);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i2 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            if (!z2) {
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
            Ve3.g(c7639sQ, mp4, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp5);
            }
            Ve3.g(c7639sQ, mp6, interfaceC3170bi1C2);
            C6613ob c6613ob = (C6613ob) this.R;
            if (c6613ob != null) {
                c7639sQ.b0(2029032200);
                AbstractC5030if3.b(c6613ob, null, d.l(c2527Yh1, f), C6044mT.a, c7639sQ, 25016, 232);
                c7639sQ.r(false);
                mp = mp5;
                mp2 = mp6;
                r12 = 0;
            } else {
                c7639sQ.b0(2029035257);
                C6986pz0 c6986pz0H = AbstractC6726p03.H();
                c4506gi.a();
                mp = mp5;
                mp2 = mp6;
                r12 = 0;
                AbstractC3760dw0.a(c6986pz0H, null, null, C4506gi.c().q, c7639sQ, 48, 4);
                c7639sQ.r(false);
            }
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, r12);
            int i3 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp3, mmA);
            Ve3.g(c7639sQ, mp4, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C3);
            c7639sQ.b0(-526098986);
            String strI = AbstractC5952m63.i(R.string.settings_safety_attempts_unknown_face, c7639sQ);
            C8124uD0 c8124uD0 = (C8124uD0) this.Q;
            String str = c8124uD0.d;
            if (!AbstractC8011tn2.o(str)) {
                strI = str;
            }
            switch (c8124uD0.e) {
                case "guardian_lock":
                    c7639sQ.b0(891856259);
                    strI = AbstractC5952m63.j(R.string.settings_safety_attempts_guardian, new Object[]{strI}, c7639sQ);
                    c7639sQ.r(r12);
                    break;
                case "watchman":
                    c7639sQ.b0(891859587);
                    strI = AbstractC5952m63.j(R.string.settings_safety_attempts_watchman, new Object[]{strI}, c7639sQ);
                    c7639sQ.r(r12);
                    break;
                case "not_recognised":
                    c7639sQ.b0(891848745);
                    strI = AbstractC5952m63.j(R.string.settings_safety_attempts_not_recognised, new Object[]{strI}, c7639sQ);
                    c7639sQ.r(r12);
                    break;
                case "wrong_credential":
                    c7639sQ.b0(891852523);
                    strI = AbstractC5952m63.j(R.string.settings_safety_attempts_wrong_credential, new Object[]{strI}, c7639sQ);
                    c7639sQ.r(r12);
                    break;
                default:
                    c7639sQ.b0(891862087);
                    c7639sQ.r(r12);
                    break;
            }
            c7639sQ.r(r12);
            ZA2 za2L = C6536oI.L();
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L, c7639sQ, 0, 0, 65530);
            c7639sQ.b0(-903423296);
            String strX = c8124uD0.c;
            if (AbstractC2894ag3.b(strX, "settings")) {
                z = false;
                strX = PU1.c(c7639sQ, 1829101917, R.string.settings_safety_flset_area_settings, c7639sQ, false);
            } else {
                z = false;
                if (AbstractC2894ag3.b(strX, "chats")) {
                    strX = PU1.c(c7639sQ, 1829104505, R.string.settings_safety_flset_area_chat, c7639sQ, false);
                } else if (AbstractC2894ag3.b(strX, "memories")) {
                    strX = PU1.c(c7639sQ, 1829107069, R.string.settings_safety_flset_area_memories, c7639sQ, false);
                } else if (AbstractC2894ag3.b(strX, "guardian")) {
                    strX = PU1.c(c7639sQ, 1829109761, R.string.settings_safety_attempts_where_guardian, c7639sQ, false);
                } else if (AbstractC2894ag3.b(strX, "watchman")) {
                    strX = PU1.c(c7639sQ, 1829112571, R.string.settings_safety_ffeat_watch_title, c7639sQ, false);
                } else if (AbstractC8011tn2.u(strX, "app:", false)) {
                    c7639sQ.b0(1829115381);
                    c7639sQ.r(false);
                    strX = AbstractC5868ln2.X("app:", strX);
                } else {
                    c7639sQ.b0(1829116418);
                    c7639sQ.r(false);
                }
            }
            c7639sQ.r(z);
            String strG = NK.g(strX, " · ", new SimpleDateFormat("d MMM, h:mm a", Locale.US).format(new Date(c8124uD0.b)));
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strG, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            Ze3.a((InterfaceC0035Ai0) this.S, null, false, null, null, AbstractC7899tO.h, c7639sQ, 196608, 30);
            c7639sQ.r(true);
        }
        return UG2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        C0835Ia0 c0835Ia0;
        boolean z;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.settings_safety_flset_liveness, c7639sQ);
            C8322uy1 c8322uy1 = (C8322uy1) this.Q;
            int iH = c8322uy1.h();
            C0835Ia0 c0835Ia1 = (C0835Ia0) this.S;
            AbstractC2904ai3.k(strI, iH >= 0 && c0835Ia1.a.getBoolean("liveness", true), new C2602Za0(c0835Ia1, c8322uy1, (InterfaceC6123mk1) this.R), AbstractC5952m63.i(R.string.settings_safety_flset_liveness_sub, c7639sQ), null, false, "face_lock.liveness", c7639sQ, 1572864, 48);
            AbstractC2904ai3.f(null, c7639sQ, 0);
            String strI2 = AbstractC5952m63.i(R.string.settings_safety_flset_ask_again, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 6;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            c8322uy1.h();
            EnumC0627Ga0 enumC0627Ga0B = c0835Ia1.b();
            MM mmA = KM.a(AbstractC8255ui.g(8), C8289uq0.a0, c7639sQ, 6);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC2904ai3.e(AbstractC5952m63.i(R.string.settings_safety_flset_relock_every, c7639sQ), AbstractC5952m63.i(R.string.settings_safety_flset_relock_every_sub, c7639sQ), enumC0627Ga0B == EnumC0627Ga0.R, new X90(c0835Ia1, c8322uy1, 8), null, false, null, null, false, null, "face_lock.relock", c7639sQ, 0, 6, 1008);
            AbstractC2904ai3.e(AbstractC5952m63.i(R.string.settings_safety_flset_relock_1min, c7639sQ), AbstractC5952m63.i(R.string.settings_safety_flset_relock_1min_sub, c7639sQ), enumC0627Ga0B == EnumC0627Ga0.S, new X90(c0835Ia1, c8322uy1, 9), null, false, null, null, false, null, "face_lock.relock", c7639sQ, 0, 6, 1008);
            AbstractC2904ai3.e(AbstractC5952m63.i(R.string.settings_safety_flset_relock_5min, c7639sQ), AbstractC5952m63.i(R.string.settings_safety_flset_relock_5min_sub, c7639sQ), enumC0627Ga0B == EnumC0627Ga0.T, new X90(c0835Ia1, c8322uy1, 10), null, false, null, null, false, null, "face_lock.relock", c7639sQ, 0, 6, 1008);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            String strI3 = AbstractC5952m63.i(R.string.settings_safety_flset_screen_off_note, c7639sQ);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
            AbstractC2904ai3.f(null, c7639sQ, 0);
            String strI4 = AbstractC5952m63.i(R.string.settings_safety_flset_intruder_photos, c7639sQ);
            if (c8322uy1.h() >= 0) {
                c0835Ia0 = c0835Ia1;
                z = true;
                if (!c0835Ia0.a.getBoolean("intruder_photos", true)) {
                }
                AbstractC2904ai3.k(strI4, z, new C2861aa0(c0835Ia0, c8322uy1, 7), AbstractC5952m63.i(R.string.settings_safety_flset_intruder_photos_sub, c7639sQ), null, false, "face_lock.intruder_photos", c7639sQ, 1572864, 48);
            } else {
                c0835Ia0 = c0835Ia1;
            }
            z = false;
            AbstractC2904ai3.k(strI4, z, new C2861aa0(c0835Ia0, c8322uy1, 7), AbstractC5952m63.i(R.string.settings_safety_flset_intruder_photos_sub, c7639sQ), null, false, "face_lock.intruder_photos", c7639sQ, 1572864, 48);
        }
        return UG2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        String upperCase;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C7184qi c7184qiG = AbstractC8255ui.g(10);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(c7184qiG, c1309Mp, c7639sQ, 54);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            ED0 ed0 = (ED0) this.R;
            String str = ed0.d.b;
            boolean zO = AbstractC8011tn2.o(str);
            XI1 xi1 = ed0.d;
            if (zO) {
                str = xi1.a;
            }
            String str2 = str;
            int iCharCount = 0;
            while (true) {
                if (iCharCount >= str2.length()) {
                    upperCase = "?";
                    break;
                }
                int iCodePointAt = str2.codePointAt(iCharCount);
                if (Character.isLetterOrDigit(iCodePointAt)) {
                    upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String str3 = xi1.a;
            List list = C0247Cj0.H;
            int size = list.size();
            AbstractC6349nb3.a(upperCase, ((C8427vM) list.get(size <= 0 ? 0 : Math.floorMod(str3.hashCode(), size))).a, C0247Cj0.h, EnumC2550Yn0.S, null, null, c7639sQ, 3072, 48);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i2 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            DA2.b(str2, null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0143Bj0.N, c7639sQ, 0, 1575984, 55290);
            HD0 hd0 = ed0.f;
            DA2.b(AbstractC6622oc3.k(hd0, true, ed0.j, c7639sQ), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, AbstractC0143Bj0.M, c7639sQ, 0, 1575936, 57338);
            c7639sQ.r(true);
            if (hd0.P) {
                c7639sQ.b0(-1379662574);
                float f = 12;
                float f2 = 8;
                Bb3.f(AbstractC5952m63.i(R.string.toolsui_play_close, c7639sQ), (InterfaceC0035Ai0) this.Q, AbstractC4532go0.m, null, false, false, new C2175Ux1(f, f2, f, f2), c7639sQ, 1573248, 56);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-1379859703);
                float f3 = 12;
                float f4 = 8;
                Bb3.f(AbstractC5952m63.i(R.string.toolsui_play_cancel_invite, c7639sQ), (InterfaceC0035Ai0) this.S, AbstractC4532go0.m, null, false, false, new C2175Ux1(f3, f4, f3, f4), c7639sQ, 1573248, 56);
                c7639sQ.r(false);
            }
            c7639sQ.r(true);
        }
        return UG2.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            C6986pz0 c6986pz0H0 = AbstractC6726p03.h0();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0H0, null, d.l(c2527Yh1, 16), C4506gi.c().q, c7639sQ, 432, 0);
            float f = AbstractC7156qc1.b;
            String strF = NK.f(c2527Yh1, f, c7639sQ, R.string.toolsui_market_price_alerts, c7639sQ);
            ZA2 za2N = C6536oI.N();
            c4506gi.a();
            C1309Mp c1309Mp2 = c1309Mp;
            DA2.b(strF, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            String strI = AbstractC5952m63.i(R.string.toolsui_market_alerts_note, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            C2527Yh1 c2527Yh2 = c2527Yh1;
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            C7639sQ c7639sQ2 = c7639sQ;
            c7639sQ2.b0(-175823982);
            for (ZK1 zk1 : (List) this.S) {
                C2527Yh1 c2527Yh3 = c2527Yh2;
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh3, AbstractC7156qc1.b));
                C1309Mp c1309Mp3 = c1309Mp2;
                C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp3, c7639sQ2, 48);
                int i2 = c7639sQ2.P;
                AB1 ab1N2 = c7639sQ2.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh3);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
                if (!z) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ2.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD1);
                } else {
                    c7639sQ2.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B2);
                Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                MP mp2 = C4962iQ.g;
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ2, i2, mp2);
                }
                Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                String strP = AbstractC9264yU0.p(zk1, c7639sQ2);
                ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                C4506gi.a.a();
                long j = C4506gi.c().p;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                C7639sQ c7639sQ3 = c7639sQ2;
                DA2.b(strP, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ3, 0, 0, 65528);
                c7639sQ3.b0(1480289948);
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.Q;
                boolean zG = c7639sQ3.g(interfaceC0139Bi0) | c7639sQ3.g(zk1);
                Object objQ = c7639sQ3.Q();
                if (zG || objQ == C6300nQ.a) {
                    objQ = new C1458Oa0(22, (C1562Pa0) interfaceC0139Bi0, zk1);
                    c7639sQ3.l0(objQ);
                }
                c7639sQ3.r(false);
                Ze3.a((InterfaceC0035Ai0) objQ, d.l(c2527Yh3, 28), false, null, null, MO.c, c7639sQ3, 196656, 28);
                c7639sQ3.r(true);
                c7639sQ2 = c7639sQ3;
                c2527Yh2 = c2527Yh3;
                c1309Mp2 = c1309Mp3;
            }
            C7639sQ c7639sQ4 = c7639sQ2;
            C2527Yh1 c2527Yh4 = c2527Yh2;
            c7639sQ4.r(false);
            List list = (List) this.R;
            if (true ^ list.isEmpty()) {
                String strH = AbstractC7896tN0.h(c2527Yh4, AbstractC7156qc1.c, c7639sQ4, R.string.toolsui_market_already_fired, c7639sQ4);
                ZA2 za2P = C6536oI.P();
                C4506gi.a.a();
                C7639sQ c7639sQ5 = c7639sQ4;
                DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ5, 0, 0, 65530);
                Iterator it = AbstractC6552oM.l0(list, 5).iterator();
                while (it.hasNext()) {
                    C7639sQ c7639sQ6 = c7639sQ5;
                    String strP2 = AbstractC9264yU0.p((ZK1) it.next(), c7639sQ6);
                    ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strP2, a.q(c2527Yh4, 0.0f, 2, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ6, 48, 0, 65528);
                    c7639sQ5 = c7639sQ6;
                }
            }
        }
        return UG2.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.toolsui_mkt_active_business, c7639sQ);
            ZA2 za2P = C6536oI.P();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.a));
            C5625ku c5625ku = (C5625ku) this.S;
            String str = c5625ku.b;
            ZA2 za2N = C6536oI.N();
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
            float f = AbstractC7156qc1.b;
            AbstractC5257jX0.l(AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.toolsui_mkt_p_type, c7639sQ), c5625ku.c, c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_location, c7639sQ), c5625ku.d, c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_audience, c7639sQ), c5625ku.e, c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_services, c7639sQ), AbstractC6552oM.Q(c5625ku.f, ", ", null, null, null, 62), c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_usps, c7639sQ), AbstractC6552oM.Q(c5625ku.g, ", ", null, null, null, 62), c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_tone, c7639sQ), c5625ku.h, c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_offers, c7639sQ), AbstractC6552oM.Q(c5625ku.i, ", ", null, null, null, 62), c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_pillars, c7639sQ), AbstractC6552oM.Q(c5625ku.c(), ", ", null, null, null, 62), c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_platforms, c7639sQ), AbstractC6552oM.Q(c5625ku.d(), ", ", null, null, null, 62), c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_language, c7639sQ), c5625ku.b(), c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_handle, c7639sQ), c5625ku.k, c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_phone, c7639sQ), c5625ku.o, c7639sQ, 0);
            AbstractC5257jX0.l(AbstractC5952m63.i(R.string.toolsui_mkt_p_website, c7639sQ), c5625ku.p, c7639sQ, 0);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f), C8289uq0.X, c7639sQ, 6);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC3248c11.a(AbstractC5952m63.i(R.string.toolsui_common_edit, c7639sQ), new PW0(c5625ku, (InterfaceC6123mk1) this.R, 0), null, null, false, 0L, c7639sQ, 0, 60);
            String strI2 = AbstractC5952m63.i(R.string.toolsui_mkt_new_business, c7639sQ);
            c7639sQ.b0(-1315468948);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = new YS0((InterfaceC6123mk1) this.Q, 10);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC3248c11.c(strI2, (InterfaceC0035Ai0) objQ, null, null, false, 0L, c7639sQ, 48, 60);
            c7639sQ.r(true);
        }
        return UG2.a;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.toolsui_mkt_seo_title, c7639sQ);
            ZA2 za2N = C6536oI.N();
            C4506gi.a.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC7156qc1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
            String str = (String) interfaceC6123mk1.getValue();
            C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            c7639sQ.b0(-1052900810);
            boolean zG = c7639sQ.g(interfaceC6123mk1);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C4187fX0(interfaceC6123mk1, 1);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            IH.i(str, (InterfaceC0139Bi0) objQ, interfaceC3170bi1D, false, false, null, OO.o, null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ, 1573248, 12582912, 0, 1966008);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            InterfaceC3170bi1 interfaceC3170bi1B = AbstractC9058xh3.b(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1));
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f), C8289uq0.X, c7639sQ, 6);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            String strI2 = AbstractC5952m63.i(R.string.toolsui_mkt_audit_btn, c7639sQ);
            boolean z = !AbstractC8011tn2.o((String) interfaceC6123mk1.getValue());
            Context context = (Context) this.S;
            AbstractC3248c11.a(strI2, new C1833Rq(9, interfaceC6123mk1, context), null, null, z, 0L, c7639sQ, 0, 44);
            AbstractC3248c11.c(AbstractC5952m63.i(R.string.toolsui_mkt_keyword_btn, c7639sQ), new C1458Oa0(26, (C5625ku) this.Q, context), null, null, false, 0L, c7639sQ, 0, 60);
            c7639sQ.r(true);
        }
        return UG2.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        NM nm = (NM) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(nm) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(-162626682);
            InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.S;
            if (((List) interfaceC2232Vl2.getValue()).isEmpty()) {
                A03.d(AbstractC5952m63.i(R.string.shell_notices_empty, c7639sQ), null, null, c7639sQ, 0);
                c7639sQ.r(false);
            } else {
                c7639sQ.r(false);
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                int i = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                    AbstractC6494o8.n(i, c7639sQ, i, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                String strH = AbstractC5952m63.h(R.plurals.shell_notices_count, ((List) interfaceC2232Vl2.getValue()).size(), new Object[]{String.valueOf(((List) interfaceC2232Vl2.getValue()).size())}, c7639sQ);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
                AbstractC6905pf3.c(new QA0((C9354yo1) this.R, 21), null, false, null, null, null, null, null, null, ZO.a, c7639sQ, 805306368, 510);
                c7639sQ.r(true);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.b));
                c7639sQ.b0(-162600764);
                for (C8282uo1 c8282uo1 : (List) interfaceC2232Vl2.getValue()) {
                    AbstractC9172y73.b(c8282uo1, new C5806la1(nm, (Context) this.Q, c8282uo1), c7639sQ, 0);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
                }
                c7639sQ.r(false);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.e));
            }
        }
        return UG2.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        String strD;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i2 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C6801pH0 c6801pH0 = (C6801pH0) this.S;
            String strI = AbstractC5952m63.i(AbstractC7482rp1.e(c6801pH0.c), c7639sQ);
            boolean z2 = c6801pH0.c.Q;
            double d = c6801pH0.d;
            if (z2) {
                strD = C8140uH0.d(Double.valueOf(d));
            } else {
                Double dValueOf = Double.valueOf(d);
                strD = (!AbstractC2894ag3.a(dValueOf, Math.floor(d)) || d >= 1.0E12d) ? String.format(Locale.ENGLISH, "%,.1f", Arrays.copyOf(new Object[]{dValueOf}, 1)) : String.format(Locale.ENGLISH, "%,d", Arrays.copyOf(new Object[]{Long.valueOf((long) d)}, 1));
            }
            String strG = NK.g(strI, ": ", strD);
            ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strG, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            List list = C6533oH0.a;
            String strJ = AbstractC5952m63.j(R.string.toolsui_num_entry_meta, new Object[]{c6801pH0.e, C6533oH0.a(c6801pH0.f, c6801pH0.g), c6801pH0.h}, c7639sQ);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            AbstractC6905pf3.c(new TW0((C3639dU) ((WU) this.R), (EH0) this.Q, c6801pH0, 11), null, false, null, null, null, null, null, null, AbstractC3084bP.b, c7639sQ, 805306368, 510);
            c7639sQ.r(true);
        }
        return UG2.a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        NM nm = (NM) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(nm) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC8373v83.a(AbstractC5952m63.i(R.string.settings_core_oss_title, c7639sQ), (InterfaceC0035Ai0) this.S, c7639sQ, 0);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC7156qc1.c;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            String str = ((C5359ju1) this.R).a;
            ZA2 za2S = C6536oI.S();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2S, c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            EP0 ep0 = (EP0) ((InterfaceC2232Vl2) this.Q).getValue();
            if (AbstractC2894ag3.b(ep0, CP0.a)) {
                c7639sQ.b0(985437706);
                String strI = AbstractC5952m63.i(R.string.settings_core_oss_loading, c7639sQ);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi.a();
                DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                c7639sQ.r(false);
            } else if (AbstractC2894ag3.b(ep0, BP0.a)) {
                c7639sQ.b0(985583747);
                String strI2 = AbstractC5952m63.i(R.string.settings_core_oss_failed, c7639sQ);
                ZA2 za2B1 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                c4506gi.a();
                DA2.b(strI2, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
                c7639sQ.r(false);
            } else if (ep0 instanceof DP0) {
                c7639sQ.b0(-1076576355);
                Zg3.a(nm.a(d.d(c2527Yh1, 1.0f), true), null, null, false, null, null, null, false, new C8006tm1((DP0) ep0, 3), c7639sQ, 0, 254);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(986120574);
                c7639sQ.r(false);
            }
        }
        return UG2.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        C0858Ig c0858Ig = this;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C5895lu1 c5895lu1 = (C5895lu1) c0858Ig.S;
            String str = c5895lu1.a;
            ZA2 za2N = C6536oI.N();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            C5895lu1 c5895lu2 = c5895lu1;
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            long j = C4506gi.c().p;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C2527Yh1 c2527Yh2 = c2527Yh1;
            DA2.b(c5895lu2.b, a.q(c2527Yh1, 0.0f, AbstractC7156qc1.a, 0.0f, 0.0f, 13), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 48, 0, 65528);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(c5895lu2.c, a.q(c2527Yh2, 0.0f, AbstractC7156qc1.b, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 48, 0, 65528);
            C7639sQ c7639sQ2 = c7639sQ;
            c7639sQ2.b0(-1890680488);
            for (String str2 : c5895lu2.d) {
                ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                C7639sQ c7639sQ3 = c7639sQ2;
                DA2.b(str2, a.q(c2527Yh2, 0.0f, AbstractC7156qc1.a, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ3, 48, 0, 65528);
                c7639sQ2 = c7639sQ3;
            }
            C7639sQ c7639sQ4 = c7639sQ2;
            boolean z = false;
            C7639sQ c7639sQ5 = c7639sQ4;
            c7639sQ5.r(false);
            c7639sQ5.b0(-1890672607);
            for (C5627ku1 c5627ku1 : c5895lu2.e) {
                C2527Yh1 c2527Yh3 = c2527Yh2;
                InterfaceC3170bi1 interfaceC3170bi1E = androidx.compose.foundation.a.e(a.q(d.d(c2527Yh3, 1.0f), 0.0f, AbstractC7156qc1.b, 0.0f, 0.0f, 13), false, null, null, new C5806la1(11, (Context) c0858Ig.R, c5627ku1), 7);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ5, 48);
                int i = c7639sQ5.P;
                AB1 ab1N = c7639sQ5.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ5, interfaceC3170bi1E);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                boolean z2 = c7639sQ5.a instanceof InterfaceC5041ii;
                if (!z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ5.f0();
                if (c7639sQ5.O) {
                    c7639sQ5.m(c4643hD0);
                } else {
                    c7639sQ5.o0();
                }
                MP mp = C4962iQ.f;
                Ve3.g(c7639sQ5, mp, c3118bX1B);
                MP mp2 = C4962iQ.e;
                Ve3.g(c7639sQ5, mp2, ab1N);
                MP mp3 = C4962iQ.g;
                if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i))) {
                    AbstractC6494o8.n(i, c7639sQ5, i, mp3);
                }
                MP mp4 = C4962iQ.d;
                Ve3.g(c7639sQ5, mp4, interfaceC3170bi1C);
                C5895lu1 c5895lu3 = c5895lu2;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ5, 0);
                int i2 = c7639sQ5.P;
                AB1 ab1N2 = c7639sQ5.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ5, layoutWeightElement);
                if (!z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ5.f0();
                if (c7639sQ5.O) {
                    c7639sQ5.m(c4643hD0);
                } else {
                    c7639sQ5.o0();
                }
                Ve3.g(c7639sQ5, mp, mmA);
                Ve3.g(c7639sQ5, mp2, ab1N2);
                if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ5, i2, mp3);
                }
                Ve3.g(c7639sQ5, mp4, interfaceC3170bi1C2);
                String str3 = c5627ku1.a;
                ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi c4506gi2 = C4506gi.a;
                c4506gi2.a();
                C7639sQ c7639sQ6 = c7639sQ5;
                DA2.b(str3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ6, 0, 0, 65530);
                ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi2.a();
                DA2.b(c5627ku1.b, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ6, 0, 0, 65530);
                c7639sQ6.r(true);
                C6986pz0 c6986pz0A0 = AbstractC6726p03.a0();
                String strI = AbstractC5952m63.i(R.string.settings_core_open, c7639sQ6);
                c4506gi2.a();
                AbstractC3760dw0.a(c6986pz0A0, strI, d.l(c2527Yh3, 18), C4506gi.c().q, c7639sQ6, 384, 0);
                c7639sQ6.r(true);
                c7639sQ5 = c7639sQ6;
                c2527Yh2 = c2527Yh3;
                c5895lu2 = c5895lu3;
                z = false;
                c0858Ig = this;
            }
            C2527Yh1 c2527Yh4 = c2527Yh2;
            C5895lu1 c5895lu4 = c5895lu2;
            C7639sQ c7639sQ7 = c7639sQ5;
            c7639sQ7.r(z);
            if (!c5895lu4.f.isEmpty()) {
                AbstractC4857i13.a(c7639sQ7, d.f(c2527Yh4, AbstractC7156qc1.c));
                Ki3 ki3 = AbstractC8255ui.a;
                float f = AbstractC7156qc1.b;
                AbstractC3956ef0.a(null, AbstractC8255ui.g(f), AbstractC8255ui.g(f), 0, 0, null, ZF2.m(-75154153, c7639sQ7, new C4064f4(16, c5895lu4, (InterfaceC0139Bi0) this.Q)), c7639sQ7, 1573296, 57);
            }
        }
        return UG2.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            C6986pz0 c6986pz0J = AbstractC6726p03.j();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0J, null, d.l(c2527Yh1, 22), C4506gi.c().k, c7639sQ, 432, 0);
            float f = 10;
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i2 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            String strI = AbstractC5952m63.i(R.string.system_ring_fsi_title, c7639sQ);
            ZA2 za2N = C6536oI.N();
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
            String strI2 = AbstractC5952m63.i(R.string.system_ring_fsi_body, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(8), c1309Mp, c7639sQ, 54);
            int i3 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, c3118bX1B2);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            Context context = (Context) this.S;
            Context context2 = (Context) this.Q;
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
            IH.c(new TW0((Object) context, (Object) context2, (Object) interfaceC6123mk1, 20), null, false, null, null, null, null, null, null, AbstractC5492kP.a, c7639sQ, 805306368, 510);
            AbstractC6905pf3.c(new C1833Rq(17, interfaceC6123mk1, context), a.q(c2527Yh1, 4, 0.0f, 0.0f, 0.0f, 14), false, null, null, null, null, null, null, AbstractC5492kP.b, c7639sQ, 805306416, 508);
            c7639sQ.r(true);
        }
        return UG2.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        String strJ;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
            if (((Number) interfaceC6123mk1.getValue()).intValue() == 0) {
                strJ = PU1.c(c7639sQ, 987241265, R.string.settings_safety_social_scheduled_none, c7639sQ, false);
            } else {
                c7639sQ.b0(987243981);
                strJ = AbstractC5952m63.j(R.string.settings_safety_social_scheduled_waiting, new Object[]{String.valueOf(((Number) interfaceC6123mk1.getValue()).intValue())}, c7639sQ);
                c7639sQ.r(false);
            }
            C4506gi.a.a();
            DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            if (((Number) interfaceC6123mk1.getValue()).intValue() > 0) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 10));
                IH.g(new C0761Hh2((C2528Yh2) this.S, (Context) this.Q, interfaceC6123mk1, 2), d.d(c2527Yh1, 1.0f), false, null, null, null, null, null, null, AbstractC8975xP.e, c7639sQ, 805306416, 508);
            }
        }
        return UG2.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.system_tapsend_accept, c7639sQ);
            c7639sQ.b0(-1888957891);
            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.S;
            boolean zG = c7639sQ.g(interfaceC0139Bi0);
            AbstractC8575vu2 abstractC8575vu2 = (AbstractC8575vu2) this.R;
            boolean zG2 = zG | c7639sQ.g(abstractC8575vu2);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (zG2 || objQ == c6536oI) {
                objQ = new C1328Mt2((C1121Kt2) interfaceC0139Bi0, abstractC8575vu2, 0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC9647zu2.c(strI, (InterfaceC0035Ai0) objQ, c7639sQ, 0);
            String strI2 = AbstractC5952m63.i(R.string.system_tapsend_reject, c7639sQ);
            c7639sQ.b0(-1888954403);
            InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) this.Q;
            boolean zG3 = c7639sQ.g(interfaceC0139Bi1) | c7639sQ.g(abstractC8575vu2);
            Object objQ2 = c7639sQ.Q();
            if (zG3 || objQ2 == c6536oI) {
                objQ2 = new C1328Mt2((C1121Kt2) interfaceC0139Bi1, abstractC8575vu2, 1);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC9647zu2.d(strI2, (InterfaceC0035Ai0) objQ2, c7639sQ, 0);
        }
        return UG2.a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C1029Jw2 c1029Jw2 = (C1029Jw2) this.R;
            Long lValueOf = (Long) ((HashMap) this.S).get(Integer.valueOf(c1029Jw2.a));
            if (lValueOf == null) {
                lValueOf = Long.valueOf(c1029Jw2.g);
            }
            long jLongValue = lValueOf.longValue();
            AbstractC8051tx2.h(c1029Jw2.b, c1029Jw2.c, (ZA2) this.Q, c1029Jw2.l ? Integer.valueOf(c1029Jw2.a) : null, jLongValue < 1500, null, c7639sQ, 64, 32);
        }
        return UG2.a;
    }

    private final Object x(Object obj, Object obj2, Object obj3) {
        NM nm = (NM) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(nm) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
            if (((List) interfaceC6123mk1.getValue()).isEmpty()) {
                c7639sQ.b0(-1206850373);
                String strI = AbstractC5952m63.i(R.string.settings_safety_touchguard_log_empty_body, c7639sQ);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-1206594747);
                c7639sQ.b0(238172808);
                int i = 0;
                for (Object obj4 : AbstractC6552oM.l0((List) interfaceC6123mk1.getValue(), 20)) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    ED2 ed2 = (ED2) obj4;
                    c7639sQ.b0(238173797);
                    if (i > 0) {
                        AbstractC2904ai3.f(null, c7639sQ, 0);
                    }
                    c7639sQ.r(false);
                    Qb3.b(ed2, new C6742p4(nm, (Context) this.S), c7639sQ, 8);
                    i = i2;
                }
                c7639sQ.r(false);
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                AbstractC3248c11.c(PU1.d(c2527Yh1, 14, c7639sQ, R.string.settings_safety_touchguard_clear_log, c7639sQ), new C7038q92(17, (FD2) this.Q, interfaceC6123mk1), d.d(c2527Yh1, 1.0f), null, false, 0L, c7639sQ, 384, 56);
                String strD = PU1.d(c2527Yh1, 6, c7639sQ, R.string.settings_safety_touchguard_clear_note, c7639sQ);
                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi.a.a();
                DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
                c7639sQ.r(false);
            }
        }
        return UG2.a;
    }

    private final Object y(Object obj, Object obj2, Object obj3) {
        String strJ;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (((Boolean) ((InterfaceC6123mk1) this.R).getValue()).booleanValue()) {
                strJ = PU1.c(c7639sQ, 1251650525, R.string.settings_voice_common_listening, c7639sQ, false);
            } else {
                c7639sQ.b0(1251653329);
                strJ = AbstractC5952m63.j(R.string.settings_voice_enroll_record_phrase, new Object[]{String.valueOf(Bf3.b((InterfaceC6123mk1) this.Q) + 1), String.valueOf(((List) this.S).size())}, c7639sQ);
                c7639sQ.r(false);
            }
            C4506gi.a.a();
            DA2.b(strJ, null, C4506gi.c().k, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 196608, 0, 131034);
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0535  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        Integer numValueOf;
        int i = 23;
        int i2 = 4;
        int i3 = 48;
        int i4 = 6;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        C6536oI c6536oI = C6300nQ.a;
        UG2 ug2 = UG2.a;
        Object obj4 = this.Q;
        Object obj5 = this.S;
        Object obj6 = this.R;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                    int i5 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ, mp, c3118bX1B);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    C6986pz0 c6986pz0D = AbstractC3707di3.d();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    AbstractC3760dw0.a(c6986pz0D, null, d.l(c2527Yh2, 22), C4506gi.c().k, c7639sQ, 432, 0);
                    float f = 10;
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh2, f));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    int i6 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, mmA);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    String strI = AbstractC5952m63.i(R.string.settings_safety_applock_card_title, c7639sQ);
                    ZA2 za2N = C6536oI.N();
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_applock_card_body, c7639sQ);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strI2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f));
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(8), c1309Mp, c7639sQ, 54);
                    int i7 = c7639sQ.P;
                    AB1 ab1N3 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, c3118bX1B2);
                    Ve3.g(c7639sQ, mp2, ab1N3);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                    c7639sQ.b0(1418411999);
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj5;
                    boolean zG = c7639sQ.g(interfaceC0035Ai0);
                    Object objQ = c7639sQ.Q();
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj6;
                    if (zG || objQ == c6536oI) {
                        objQ = new C6216n6((C5533kZ0) interfaceC0035Ai0, interfaceC6123mk1, 1);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    IH.c((InterfaceC0035Ai0) objQ, null, false, null, null, null, null, null, null, QN.a, c7639sQ, 805306368, 510);
                    AbstractC6905pf3.c(new D1(6, (C5303jh) obj4, interfaceC6123mk1), a.q(c2527Yh2, 4, 0.0f, 0.0f, 0.0f, 14), false, null, null, null, null, null, null, QN.b, c7639sQ, 805306416, 508);
                    c7639sQ.r(true);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C8322uy1 c8322uy1 = (C8322uy1) obj5;
                    C5303jh c5303jh = (C5303jh) obj4;
                    boolean z3 = c8322uy1.h() >= 0 && c5303jh.a.getBoolean("on", false);
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_safety_applock_switch, c7639sQ2), z3, new C9322yh(c5303jh, c8322uy1, 2), AbstractC5952m63.i(R.string.settings_safety_applock_switch_sub, c7639sQ2), null, false, "app_lock.switch", c7639sQ2, 1572864, 48);
                    String str = (String) ((InterfaceC6123mk1) obj6).getValue();
                    c7639sQ2.b0(-282170769);
                    if (str != null) {
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 8));
                        AbstractC2904ai3.a(str, null, EnumC4567gx.O, c7639sQ2, 384, 2);
                    }
                    c7639sQ2.r(false);
                    float f2 = 10;
                    String strD = PU1.d(c2527Yh1, f2, c7639sQ2, R.string.settings_safety_applock_covers, c7639sQ2);
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ2, 0, 0, 65530);
                    AbstractC2904ai3.a(PU1.d(c2527Yh1, f2, c7639sQ2, R.string.settings_safety_applock_voice_not_yet, c7639sQ2), null, EnumC4567gx.P, c7639sQ2, 384, 2);
                    if (z3) {
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                        IH.g(C7792t.q0, d.d(c2527Yh1, 1.0f), false, null, null, null, null, null, null, TN.e, c7639sQ2, 805306422, 508);
                    }
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C3118bX1 c3118bX1B3 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ3, 48);
                    int i8 = c7639sQ3.P;
                    AB1 ab1N4 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ3, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    boolean z4 = c7639sQ3.a instanceof InterfaceC5041ii;
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD1);
                    } else {
                        c7639sQ3.o0();
                    }
                    MP mp5 = C4962iQ.f;
                    Ve3.g(c7639sQ3, mp5, c3118bX1B3);
                    MP mp6 = C4962iQ.e;
                    Ve3.g(c7639sQ3, mp6, ab1N4);
                    MP mp7 = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i8))) {
                        AbstractC6494o8.n(i8, c7639sQ3, i8, mp7);
                    }
                    MP mp8 = C4962iQ.d;
                    Ve3.g(c7639sQ3, mp8, interfaceC3170bi1C4);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA2 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ3, 0);
                    int i9 = c7639sQ3.P;
                    AB1 ab1N5 = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C5 = AbstractC3172bi3.c(c7639sQ3, layoutWeightElement2);
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD1);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, mp5, mmA2);
                    Ve3.g(c7639sQ3, mp6, ab1N5);
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i9))) {
                        AbstractC6494o8.n(i9, c7639sQ3, i9, mp7);
                    }
                    Ve3.g(c7639sQ3, mp8, interfaceC3170bi1C5);
                    C3747dt c3747dt = (C3747dt) obj5;
                    String str2 = (String) c3747dt.c.getValue();
                    String str3 = (String) obj6;
                    String str4 = AbstractC8011tn2.o(str2) ? str3 : str2;
                    ZA2 za2N2 = C6536oI.N();
                    C4506gi c4506gi2 = C4506gi.a;
                    c4506gi2.a();
                    DA2.b(str4, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2N2, c7639sQ3, 0, 3120, 55290);
                    ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi2.a();
                    DA2.b(str3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2B2, c7639sQ3, 0, 3120, 55290);
                    c7639sQ3.r(true);
                    AbstractC4857i13.a(c7639sQ3, d.p(c2527Yh1, AbstractC7156qc1.b));
                    AbstractC3248c11.b(0, 0L, c7639sQ3, new D1(13, (BrowserActivity) obj4, c3747dt), AbstractC6726p03.v(), null, AbstractC5952m63.i(R.string.toolsui_browser_close_tab, c7639sQ3), false);
                    c7639sQ3.r(true);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    Dg3.g(((MA) ((InterfaceC2232Vl2) obj6).getValue()).d, (String) obj5, new K((C3639dU) ((WU) obj4), 8), c7639sQ4, 0);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    C3118bX1 c3118bX1B4 = AbstractC2850aX1.b(AbstractC8255ui.g, C8289uq0.X, c7639sQ5, 6);
                    int i10 = c7639sQ5.P;
                    AB1 ab1N6 = c7639sQ5.n();
                    InterfaceC3170bi1 interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ5, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    boolean z5 = c7639sQ5.a instanceof InterfaceC5041ii;
                    if (!z5) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(c4643hD2);
                    } else {
                        c7639sQ5.o0();
                    }
                    Ve3.g(c7639sQ5, C4962iQ.f, c3118bX1B4);
                    Ve3.g(c7639sQ5, C4962iQ.e, ab1N6);
                    MP mp9 = C4962iQ.g;
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i10))) {
                        AbstractC6494o8.n(i10, c7639sQ5, i10, mp9);
                    }
                    Ve3.g(c7639sQ5, C4962iQ.d, interfaceC3170bi1C6);
                    c7639sQ5.b0(-2058117468);
                    C5954m70 c5954m70 = EnumC4245fj1.V;
                    C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
                    while (c2974b0K.hasNext()) {
                        EnumC4245fj1 enumC4245fj1 = (EnumC4245fj1) c2974b0K.next();
                        MM mmA3 = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ5, i3);
                        int i11 = c7639sQ5.P;
                        AB1 ab1N7 = c7639sQ5.n();
                        InterfaceC3170bi1 interfaceC3170bi1C7 = AbstractC3172bi3.c(c7639sQ5, c2527Yh1);
                        InterfaceC5228jQ.g.getClass();
                        C4643hD0 c4643hD3 = C4962iQ.b;
                        if (!z5) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ5.f0();
                        if (c7639sQ5.O) {
                            c7639sQ5.m(c4643hD3);
                        } else {
                            c7639sQ5.o0();
                        }
                        Ve3.g(c7639sQ5, C4962iQ.f, mmA3);
                        Ve3.g(c7639sQ5, C4962iQ.e, ab1N7);
                        MP mp10 = C4962iQ.g;
                        if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i11))) {
                            AbstractC6494o8.n(i11, c7639sQ5, i11, mp10);
                        }
                        Ve3.g(c7639sQ5, C4962iQ.d, interfaceC3170bi1C7);
                        DA2.b(String.valueOf(((int[]) obj4)[enumC4245fj1.ordinal()]), null, AbstractC5307jh3.C(enumC4245fj1), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.n, c7639sQ5, 0, 1572864, 65530);
                        DA2.b(AbstractC5307jh3.D(enumC4245fj1, c7639sQ5), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.U, c7639sQ5, 0, 1572864, 65530);
                        c7639sQ5.r(true);
                        i3 = 48;
                    }
                    c7639sQ5.r(false);
                    c7639sQ5.r(true);
                    AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_chess_avg_loss, new Object[]{String.valueOf(((C4625h9) obj5).c[((IE) obj6).b])}, c7639sQ5), null, false, false, AbstractC0143Bj0.M, null, c7639sQ5, 24576, 46);
                }
                return ug2;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                ME me = (ME) obj4;
                if (me != null) {
                    c7639sQ6.b0(-145632815);
                    Object objQ2 = c7639sQ6.Q();
                    if (objQ2 == c6536oI) {
                        objQ2 = new MB((InterfaceC6123mk1) obj6, i);
                        c7639sQ6.l0(objQ2);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ2;
                    c7639sQ6.r(false);
                    c7639sQ6.b0(-145631730);
                    InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) obj5;
                    boolean zG2 = c7639sQ6.g(me) | c7639sQ6.g(interfaceC0035Ai2);
                    Object objQ3 = c7639sQ6.Q();
                    if (zG2 || objQ3 == c6536oI) {
                        objQ3 = new D1(17, me, interfaceC0035Ai2);
                        c7639sQ6.l0(objQ3);
                    }
                    c7639sQ6.r(false);
                    AbstractC5307jh3.r(me, interfaceC0035Ai1, (InterfaceC0035Ai0) objQ3, c7639sQ6, 48);
                }
                return ug2;
            case 6:
                InterfaceC3385cX1 interfaceC3385cX1 = (InterfaceC3385cX1) obj;
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ7.g(interfaceC3385cX1) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    c7639sQ7.b0(278868771);
                    PE pe = (PE) obj5;
                    boolean z6 = pe.p.e;
                    boolean z7 = pe.l;
                    if (z6) {
                        C6986pz0 c6986pz0B = AbstractC7163qd3.c;
                        if (c6986pz0B == null) {
                            C6450nz0 c6450nz0 = new C6450nz0("AutoMirrored.Rounded.Undo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                            int i12 = ZJ2.a;
                            C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                            C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(12.5f, 8.0f);
                            c0724Gy1C.d(-2.65f, 0.0f, -5.05f, 0.99f, -6.9f, 2.6f);
                            c0724Gy1C.g(3.71f, 8.71f);
                            c0724Gy1C.c(3.08f, 8.08f, 2.0f, 8.52f, 2.0f, 9.41f);
                            c0724Gy1C.l(15.0f);
                            c0724Gy1C.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                            c0724Gy1C.f(5.59f);
                            c0724Gy1C.d(0.89f, 0.0f, 1.34f, -1.08f, 0.71f, -1.71f);
                            c0724Gy1C.h(-1.91f, -1.91f);
                            c0724Gy1C.d(1.39f, -1.16f, 3.16f, -1.88f, 5.12f, -1.88f);
                            c0724Gy1C.d(3.16f, 0.0f, 5.89f, 1.84f, 7.19f, 4.5f);
                            c0724Gy1C.d(0.27f, 0.56f, 0.91f, 0.84f, 1.5f, 0.64f);
                            c0724Gy1C.d(0.71f, -0.23f, 1.07f, -1.04f, 0.75f, -1.72f);
                            c0724Gy1C.c(20.23f, 10.42f, 16.65f, 8.0f, 12.5f, 8.0f);
                            c0724Gy1C.b();
                            C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                            c6986pz0B = c6450nz0.b();
                            AbstractC7163qd3.c = c6986pz0B;
                        }
                        C6986pz0 c6986pz0 = c6986pz0B;
                        String strI3 = AbstractC5952m63.i(R.string.toolsui_chess_undo, c7639sQ7);
                        C2921an c2921an = C2921an.j0;
                        if (z7) {
                            z = false;
                        } else {
                            List list = pe.g;
                            if ((list instanceof Collection) && list.isEmpty()) {
                                z = false;
                            } else {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z = false;
                                    } else if (((VI1) it.next()).e == pe.e) {
                                        z = true;
                                    }
                                }
                            }
                        }
                        AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0, strI3, c2921an, z, null, c7639sQ7, (iIntValue & 14) | 3072, 16);
                    }
                    c7639sQ7.r(false);
                    C6986pz0 c6986pz0A = AbstractC9058xh3.a();
                    String strI4 = AbstractC5952m63.i(R.string.toolsui_chess_hint, c7639sQ7);
                    C2921an c2921an2 = C2921an.k0;
                    boolean z8 = !z7 && (pe.k.isEmpty() ^ true);
                    int i13 = iIntValue & 14;
                    int i14 = i13 | 3072;
                    AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0A, strI4, c2921an2, z8, null, c7639sQ7, i14, 16);
                    C6986pz0 c6986pz0R = AbstractC6726p03.r();
                    String strI5 = AbstractC5952m63.i(R.string.toolsui_chess_resign, c7639sQ7);
                    c7639sQ7.b0(278885528);
                    Object objQ4 = c7639sQ7.Q();
                    if (objQ4 == c6536oI) {
                        objQ4 = new MB((InterfaceC6123mk1) obj6, 24);
                        c7639sQ7.l0(objQ4);
                    }
                    c7639sQ7.r(false);
                    AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0R, strI5, (InterfaceC0035Ai0) objQ4, !z7, AbstractC4532go0.w, c7639sQ7, i13 | 199680, 0);
                    C6986pz0 c6986pz0E = AbstractC6726p03.e();
                    String strI6 = AbstractC5952m63.i(R.string.toolsui_chess_new_game, c7639sQ7);
                    c7639sQ7.b0(278891602);
                    Object objQ5 = c7639sQ7.Q();
                    if (objQ5 == c6536oI) {
                        objQ5 = new MB((InterfaceC6123mk1) obj4, 25);
                        c7639sQ7.l0(objQ5);
                    }
                    c7639sQ7.r(false);
                    AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0E, strI6, (InterfaceC0035Ai0) objQ5, false, null, c7639sQ7, i14, 24);
                }
                return ug2;
            case 7:
                return c(obj, obj2, obj3);
            case 8:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    List list2 = (List) obj5;
                    int i15 = 0;
                    for (Object obj7 : list2) {
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        D70 d70 = (D70) obj7;
                        String strI7 = AbstractC5952m63.i(AbstractC4083f73.b(d70), c7639sQ8);
                        int iOrdinal = d70.ordinal();
                        if (iOrdinal == 3 || iOrdinal == i2) {
                            numValueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_once_per_discharge);
                        } else if (iOrdinal != 11 && iOrdinal != 12) {
                            switch (iOrdinal) {
                                case TYPE_SFIXED32_VALUE:
                                    numValueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_silent);
                                    break;
                                case 16:
                                    numValueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_silent);
                                    break;
                                case TYPE_SINT32_VALUE:
                                    numValueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_app_installed);
                                    break;
                                case TYPE_SINT64_VALUE:
                                    numValueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_app_removed);
                                    break;
                                default:
                                    numValueOf = null;
                                    break;
                            }
                        } else {
                            numValueOf = Integer.valueOf(R.string.settings_safety_triggers_sub_wifi);
                        }
                        c7639sQ8.b0(-331151201);
                        String strI8 = numValueOf == null ? null : AbstractC5952m63.i(numValueOf.intValue(), c7639sQ8);
                        c7639sQ8.r(false);
                        C3166bh2 c3166bh2 = (C3166bh2) obj6;
                        Boolean bool = (Boolean) c3166bh2.get(d70);
                        AbstractC2904ai3.k(strI7, bool != null ? bool.booleanValue() : d70.R, new A1(c3166bh2, d70, (V70) obj4, i), strI8, null, false, "", c7639sQ8, 1572864, 48);
                        c7639sQ8.b0(-331137996);
                        if (i15 != AbstractC6820pM.f(list2)) {
                            AbstractC2904ai3.f(null, c7639sQ8, 0);
                        }
                        c7639sQ8.r(false);
                        i15 = i16;
                        i2 = 4;
                    }
                }
                return ug2;
            case 9:
                return e(obj, obj2, obj3);
            case 10:
                return f(obj, obj2, obj3);
            case 11:
                C7639sQ c7639sQ9 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    JN jn = BO.a;
                    c7639sQ9.b0(-1462557899);
                    InterfaceC0035Ai0 interfaceC0035Ai3 = (InterfaceC0035Ai0) obj5;
                    boolean zG3 = c7639sQ9.g(interfaceC0035Ai3);
                    Object objQ6 = c7639sQ9.Q();
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj6;
                    if (zG3 || objQ6 == c6536oI) {
                        objQ6 = new C6216n6(interfaceC0035Ai3, interfaceC6123mk2, 5);
                        c7639sQ9.l0(objQ6);
                    }
                    c7639sQ9.r(false);
                    AbstractC0630Gb.b(jn, (InterfaceC0035Ai0) objQ6, null, null, null, false, null, null, null, c7639sQ9, 6, 508);
                    JN jn2 = BO.b;
                    c7639sQ9.b0(-1462552076);
                    InterfaceC0035Ai0 interfaceC0035Ai4 = (InterfaceC0035Ai0) obj4;
                    boolean zG4 = c7639sQ9.g(interfaceC0035Ai4);
                    Object objQ7 = c7639sQ9.Q();
                    if (zG4 || objQ7 == c6536oI) {
                        objQ7 = new C6216n6(interfaceC0035Ai4, interfaceC6123mk2, i4);
                        c7639sQ9.l0(objQ7);
                    }
                    c7639sQ9.r(false);
                    AbstractC0630Gb.b(jn2, (InterfaceC0035Ai0) objQ7, null, null, null, false, null, null, null, c7639sQ9, 6, 508);
                }
                return ug2;
            case 12:
                return h(obj, obj2, obj3);
            case TYPE_UINT32_VALUE:
                return l(obj, obj2, obj3);
            case TYPE_ENUM_VALUE:
                return m(obj, obj2, obj3);
            case TYPE_SFIXED32_VALUE:
                return n(obj, obj2, obj3);
            case 16:
                return o(obj, obj2, obj3);
            case TYPE_SINT32_VALUE:
                return p(obj, obj2, obj3);
            case TYPE_SINT64_VALUE:
                return r(obj, obj2, obj3);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return s(obj, obj2, obj3);
            case 20:
                return t(obj, obj2, obj3);
            case 21:
                C7639sQ c7639sQ10 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ10.F()) {
                    c7639sQ10.V();
                } else {
                    for (C5911ly1 c5911ly1 : (List) obj5) {
                        String str5 = (String) c5911ly1.O;
                        JN jnM = ZF2.m(-21410232, c7639sQ10, new C2237Vn((String) c5911ly1.P, 20));
                        c7639sQ10.b0(-1007549168);
                        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) obj4;
                        boolean zG5 = c7639sQ10.g(interfaceC0139Bi0) | c7639sQ10.g(str5);
                        Object objQ8 = c7639sQ10.Q();
                        if (zG5 || objQ8 == c6536oI) {
                            objQ8 = new C9020xa0(interfaceC0139Bi0, str5, (InterfaceC6123mk1) obj6, 1);
                            c7639sQ10.l0(objQ8);
                        }
                        c7639sQ10.r(false);
                        AbstractC0630Gb.b(jnM, (InterfaceC0035Ai0) objQ8, null, null, null, false, null, null, null, c7639sQ10, 6, 508);
                    }
                }
                return ug2;
            case 22:
                return u(obj, obj2, obj3);
            case 23:
                return v(obj, obj2, obj3);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ11 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ11.F()) {
                    c7639sQ11.V();
                } else {
                    QO0 qo0 = (QO0) obj5;
                    AbstractC8051tx2.h(qo0.c, qo0.d, (ZA2) obj6, null, false, Integer.valueOf(((C8322uy1) obj4).h()), c7639sQ11, 64, 24);
                }
                return ug2;
            case 25:
                return w(obj, obj2, obj3);
            case 26:
                return x(obj, obj2, obj3);
            case 27:
                return y(obj, obj2, obj3);
            default:
                C7639sQ c7639sQ12 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    for (C5911ly1 c5911ly2 : AbstractC6820pM.i(new C5911ly1("everyone", AbstractC5952m63.i(R.string.settings_voice_guardian_listen_everyone, c7639sQ12)), new C5911ly1("boss", AbstractC5952m63.i(R.string.settings_voice_guardian_listen_owner, c7639sQ12)))) {
                        String str6 = (String) c5911ly2.O;
                        String str7 = (String) c5911ly2.P;
                        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj6;
                        boolean zB = AbstractC2894ag3.b((String) interfaceC6123mk3.getValue(), str6);
                        C1591Ph1 c1591Ph1 = new C1591Ph1(str6, (CG2) obj5, interfaceC6123mk3, (InterfaceC6123mk1) obj4, 21);
                        JN jnM2 = ZF2.m(524050274, c7639sQ12, new C2237Vn(str7, 29));
                        float f3 = AbstractC8231ud0.a;
                        C4506gi.a.a();
                        IH.d(zB, c1591Ph1, jnM2, null, false, null, null, null, AbstractC8231ud0.a(0L, 0L, C8427vM.b(0.25f, C4506gi.c().k), 0L, c7639sQ12, 3967), null, null, null, c7639sQ12, 384, 0, 3832);
                        AbstractC4857i13.a(c7639sQ12, d.p(c2527Yh1, 6));
                    }
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0858Ig(Object obj, Object obj2, InterfaceC6123mk1 interfaceC6123mk1, int i, boolean z) {
        super(3);
        this.P = i;
        this.S = obj;
        this.Q = obj2;
        this.R = interfaceC6123mk1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0858Ig(Object obj, Object obj2, Object obj3, int i) {
        super(3);
        this.P = i;
        this.S = obj;
        this.R = obj2;
        this.Q = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0858Ig(Object obj, Object obj2, Object obj3, int i, boolean z) {
        super(3);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.Q = obj3;
    }
}
