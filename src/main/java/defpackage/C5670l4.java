package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: renamed from: l4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5670l4 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5670l4(C7328rF0 c7328rF0, Context context, String str, InterfaceC6123mk1 interfaceC6123mk1) {
        super(1);
        this.P = 14;
        this.Q = c7328rF0;
        this.T = context;
        this.S = str;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z;
        float f;
        float f2;
        String string = "";
        float f3 = 3.0f;
        int i = 2;
        UG2 ug2 = UG2.a;
        Object obj2 = this.T;
        Object obj3 = this.S;
        Object obj4 = this.R;
        Object obj5 = this.Q;
        switch (this.P) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                ((InterfaceC6123mk1) obj4).setValue(bool);
                ((InterfaceC6123mk1) obj3).setValue(bool);
                AbstractC5030if3.f((WU) obj5, null, 0, new C5402k4(null, (Context) obj2, zBooleanValue), 3);
                return ug2;
            case 1:
                C9034xd c9034xd = (C9034xd) obj;
                C2505Yc c2505Yc = (C2505Yc) obj5;
                AbstractC3013b73.i(c9034xd, c2505Yc.c);
                C9126xy1 c9126xy1 = c9034xd.e;
                Object objA = C2505Yc.a(c2505Yc, c9126xy1.getValue());
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) obj3;
                if (!AbstractC2894ag3.b(objA, c9126xy1.getValue())) {
                    c2505Yc.c.P.setValue(objA);
                    ((C9570zd) obj4).P.setValue(objA);
                    if (interfaceC0139Bi0 != null) {
                        interfaceC0139Bi0.k(c2505Yc);
                    }
                    c9034xd.a();
                    ((C4696hQ1) obj2).O = true;
                } else if (interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k(c2505Yc);
                }
                return ug2;
            case 2:
                EnumC0847Id0 enumC0847Id0 = (EnumC0847Id0) obj;
                if (enumC0847Id0 == EnumC0847Id0.O) {
                    AbstractC6494o8.p(((C5303jh) obj5).a, "fingerprint", true);
                    ((InterfaceC0035Ai0) obj3).a();
                } else if (enumC0847Id0 != EnumC0847Id0.P) {
                    ((InterfaceC6123mk1) obj4).setValue(AbstractC8765wc3.h((Context) obj2, R.string.settings_safety_applock_finger_unavailable, new Object[0]));
                }
                return ug2;
            case 3:
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj4;
                C2017Tk c2017Tk = (C2017Tk) obj5;
                if (!((Boolean) obj).booleanValue()) {
                    interfaceC6123mk1.setValue(Boolean.FALSE);
                    AbstractC6494o8.p(c2017Tk.a, "support_enabled", false);
                } else if (c2017Tk.a.getBoolean("support_setup_done", false)) {
                    interfaceC6123mk1.setValue(Boolean.TRUE);
                    SharedPreferences sharedPreferences = c2017Tk.a;
                    sharedPreferences.edit().putBoolean("support_setup_done", true).apply();
                    sharedPreferences.edit().putBoolean("support_enabled", true).apply();
                    C7833t8.i((Context) obj2);
                } else {
                    ((InterfaceC6123mk1) obj3).setValue(Boolean.TRUE);
                }
                return ug2;
            case 4:
                InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) obj5;
                C6009mK0.k((C6009mK0) obj, ((List) interfaceC2232Vl2.getValue()).size(), null, new JN(new UZ0((InterfaceC6123mk1) interfaceC2232Vl2, (InterfaceC6123mk1) obj4, (InterfaceC6123mk1) obj3, (C2772aE) obj2, 5), true, -2113586427), 6);
                return ug2;
            case 5:
                C3875eM0 c3875eM0 = (C3875eM0) obj5;
                if (c3875eM0.b()) {
                    C5766lQ1 c5766lQ1 = new C5766lQ1();
                    C0317Da2 c0317Da2 = new C0317Da2(c3875eM0.d, c3875eM0.t, c5766lQ1);
                    C8382vA2 c8382vA2 = (C8382vA2) obj4;
                    InterfaceC8133uF1 interfaceC8133uF1 = c8382vA2.a;
                    interfaceC8133uF1.b((C6775pA2) obj3, (C8593vz0) obj2, c0317Da2, c3875eM0.u);
                    AA2 aa2 = new AA2(c8382vA2, interfaceC8133uF1);
                    c8382vA2.b.set(aa2);
                    c5766lQ1.O = aa2;
                    c3875eM0.e = aa2;
                }
                return new C2501Yb(2);
            case 6:
                C9034xd c9034xd2 = (C9034xd) obj;
                C4964iQ1 c4964iQ1 = (C4964iQ1) obj5;
                float fFloatValue = ((Number) c9034xd2.e.getValue()).floatValue() - c4964iQ1.O;
                float fA = ((T02) obj4).a(fFloatValue);
                c4964iQ1.O = ((Number) c9034xd2.e.getValue()).floatValue();
                ((C4964iQ1) obj3).O = ((Number) c9034xd2.a.b.k(c9034xd2.f)).floatValue();
                if (Math.abs(fFloatValue - fA) > 0.5f) {
                    c9034xd2.a();
                }
                ((C6060mX) obj2).getClass();
                return ug2;
            case 7:
                C6996q10.f((C6996q10) obj5, (String) obj4, (File) obj, (String) obj3, (String) ((C5766lQ1) obj2).O);
                return ug2;
            case 8:
                File file = (File) obj;
                String str = (String) obj4;
                if (AbstractC2894ag3.b(str, "excel")) {
                    String name = ((File) obj3).getName();
                    string = AbstractC5868ln2.s0(AbstractC5868ln2.n0(name, '.', name).replace('-', ' ')).toString();
                }
                C6996q10.f((C6996q10) obj5, str, file, string, (String) obj2);
                return ug2;
            case 9:
                C5412k6 c5412k6 = (C5412k6) obj4;
                return new C2575Yt1((String) obj5, c5412k6.b, c5412k6.l, (List) obj3, (C3816e8) obj2, (InterfaceC7594sE2) obj);
            case 10:
                EnumC0523Fa0 enumC0523Fa0 = (EnumC0523Fa0) obj3;
                C0835Ia0 c0835Ia0 = (C0835Ia0) obj5;
                C8322uy1 c8322uy1 = (C8322uy1) obj2;
                if (((Boolean) obj).booleanValue()) {
                    ((InterfaceC6123mk1) obj4).setValue(new C4595h3(c0835Ia0, enumC0523Fa0, c8322uy1, 18));
                } else {
                    c0835Ia0.a.edit().putBoolean("lock_" + enumC0523Fa0.O, false).apply();
                    F73.c(c8322uy1.h() + 1, c8322uy1);
                }
                return ug2;
            case 11:
                C0835Ia0 c0835Ia1 = (C0835Ia0) obj5;
                C8322uy1 c8322uy2 = (C8322uy1) obj2;
                if (((Boolean) obj).booleanValue()) {
                    ((InterfaceC6123mk1) obj3).setValue(new C4595h3(c0835Ia1, c8322uy2, (InterfaceC6123mk1) obj4, 19));
                } else {
                    AbstractC6494o8.p(c0835Ia1.a, "app_lock_on", false);
                    F73.c(c8322uy2.h() + 1, c8322uy2);
                }
                return ug2;
            case 12:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                AbstractC6885pb3.k(interfaceC2990b30, 1.0f, 1.0f, 76.0f, 76.0f, 8.0f, C0247Cj0.Q);
                InterfaceC2990b30.Q(interfaceC2990b30, (InterfaceC0620Fy1) obj5, C0247Cj0.R, new C8279un2(1.5f, 0.0f, 0, 0, null, 30), 52);
                long j = C0247Cj0.S;
                AbstractC6885pb3.i(interfaceC2990b30, (C1461Ob) ((InterfaceC0620Fy1) obj4), j, 4.0f);
                AbstractC6885pb3.i(interfaceC2990b30, (C1461Ob) ((InterfaceC0620Fy1) obj3), j, 3.0f);
                long j2 = C0247Cj0.T;
                AbstractC6885pb3.i(interfaceC2990b30, (C1461Ob) ((InterfaceC0620Fy1) obj2), j2, 7.0f);
                AbstractC6885pb3.m(interfaceC2990b30, 62.0f, 10.0f, 5.5f, j2);
                AbstractC6885pb3.m(interfaceC2990b30, 63.5f, 8.5f, 1.3f, C0247Cj0.U);
                return ug2;
            case TYPE_UINT32_VALUE:
                long jLongValue = ((Number) obj).longValue();
                InterfaceC2232Vl2 interfaceC2232Vl3 = (InterfaceC2232Vl2) ((InterfaceC6123mk1) obj4).getValue();
                long jLongValue2 = interfaceC2232Vl3 != null ? ((Number) interfaceC2232Vl3.getValue()).longValue() : jLongValue;
                BA0 ba0 = (BA0) obj3;
                long j3 = ba0.c;
                C8266uk1 c8266uk1 = ba0.a;
                WU wu = (WU) obj5;
                C4964iQ1 c4964iQ2 = (C4964iQ1) obj2;
                if (j3 == Long.MIN_VALUE || c4964iQ2.O != AbstractC3013b73.g(wu.i())) {
                    ba0.c = jLongValue;
                    int i2 = c8266uk1.Q;
                    if (i2 > 0) {
                        Object[] objArr = c8266uk1.O;
                        int i3 = 0;
                        do {
                            ((C9184yA0) objArr[i3]).U = true;
                            i3++;
                        } while (i3 < i2);
                    }
                    c4964iQ2.O = AbstractC3013b73.g(wu.i());
                }
                float f4 = c4964iQ2.O;
                if (f4 == 0.0f) {
                    int i4 = c8266uk1.Q;
                    if (i4 > 0) {
                        Object[] objArr2 = c8266uk1.O;
                        int i5 = 0;
                        do {
                            C9184yA0 c9184yA0 = (C9184yA0) objArr2[i5];
                            c9184yA0.R.setValue(c9184yA0.S.c);
                            c9184yA0.U = true;
                            i5++;
                        } while (i5 < i4);
                    }
                } else {
                    long j4 = (long) ((jLongValue2 - ba0.c) / f4);
                    int i6 = c8266uk1.Q;
                    if (i6 > 0) {
                        Object[] objArr3 = c8266uk1.O;
                        int i7 = 0;
                        z = true;
                        do {
                            C9184yA0 c9184yA1 = (C9184yA0) objArr3[i7];
                            if (!c9184yA1.T) {
                                c9184yA1.W.b.setValue(Boolean.FALSE);
                                if (c9184yA1.U) {
                                    c9184yA1.U = false;
                                    c9184yA1.V = j4;
                                }
                                long j5 = j4 - c9184yA1.V;
                                c9184yA1.R.setValue(c9184yA1.S.b(j5));
                                c9184yA1.T = c9184yA1.S.g(j5);
                            }
                            if (!c9184yA1.T) {
                                z = false;
                            }
                            i7++;
                        } while (i7 < i6);
                    } else {
                        z = true;
                    }
                    ba0.d.setValue(Boolean.valueOf(!z));
                }
                return ug2;
            case TYPE_ENUM_VALUE:
                String str2 = (String) obj;
                C7328rF0 c7328rF0 = (C7328rF0) obj5;
                if (str2.length() - c7328rF0.c().length() >= 10) {
                    C3639dU c3639dU = AbstractC1698Qi0.a;
                    StringBuilder sbB = AbstractC2868ab2.b("KEYGUIDE pasted via=field shape=", Dg3.m(str2), " from=");
                    sbB.append((String) obj3);
                    AbstractC1698Qi0.b((Context) obj2, sbB.toString());
                }
                ((InterfaceC6123mk1) obj4).setValue(Boolean.FALSE);
                c7328rF0.a.setValue(str2);
                return ug2;
            case TYPE_SFIXED32_VALUE:
                C3332cK0 c3332cK0 = (C3332cK0) obj5;
                c3332cK0.c = new C2231Vl1((RJ0) obj4, (C4534go2) obj3, (InterfaceC6546oK1) obj2, 2);
                return new P2(c3332cK0, 10);
            case 16:
                GU1 gu1 = (GU1) obj;
                boolean zC = gu1.c();
                C6026mO1 c6026mO1 = gu1.U;
                if (zC) {
                    return AP0.a.a((String) obj5, c6026mO1.w(), (C1799Rh1) obj4, (SD0) obj3, (C8440vP0) obj2);
                }
                AP0 ap0 = AP0.a;
                String strD = gu1.T.d("Retry-After");
                if (strD == null) {
                    strD = null;
                }
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                return AP0.d(gu1.R, (String) obj5, strD, strY != null ? strY : "");
            case TYPE_SINT32_VALUE:
                String str3 = ((C5286jd2) obj3).a;
                int i8 = ((C5020id2) obj2).b;
                C0853Ie2 c0853Ie2 = (C0853Ie2) obj5;
                c0853Ie2.getClass();
                c0853Ie2.b.g(new C9209yG1(i8, (String) obj, 5), str3);
                c0853Ie2.I();
                ((InterfaceC6123mk1) obj4).setValue(null);
                return ug2;
            case TYPE_SINT64_VALUE:
                for (C7866tF2 c7866tF2 : (List) obj) {
                    int iIntValue = ((Number) c7866tF2.O).intValue();
                    boolean zBooleanValue2 = ((Boolean) c7866tF2.P).booleanValue();
                    String str4 = (String) c7866tF2.Q;
                    C5286jd2 c5286jd2 = (C5286jd2) obj3;
                    String str5 = c5286jd2.a;
                    C0853Ie2 c0853Ie3 = (C0853Ie2) obj5;
                    c0853Ie3.getClass();
                    C0125Be2 c0125Be2 = new C0125Be2(iIntValue, zBooleanValue2);
                    MH1 mh1 = c0853Ie3.b;
                    mh1.g(c0125Be2, str5);
                    c0853Ie3.I();
                    mh1.g(new C9209yG1(iIntValue, str4, 5), c5286jd2.a);
                    c0853Ie3.I();
                }
                ((InterfaceC6123mk1) obj4).setValue(null);
                Context context = (Context) obj2;
                AbstractC6190n03.h(context, AbstractC8765wc3.h(context, R.string.toolsui_home_channels_updated, new Object[0]));
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                String str6 = (String) obj;
                J91 j91 = (J91) obj3;
                C4724hX1.f((C4724hX1) obj5, j91.a, str6, null, 4);
                C2628Zg2 c2628Zg2 = (C2628Zg2) obj2;
                ListIterator listIterator = c2628Zg2.listIterator();
                int i9 = 0;
                while (true) {
                    C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                    if (!c2042Tq0.hasNext()) {
                        i9 = -1;
                    } else if (((J91) c2042Tq0.next()).a != j91.a) {
                        i9++;
                    }
                }
                if (i9 >= 0) {
                    c2628Zg2.set(i9, J91.a((J91) c2628Zg2.get(i9), 0L, str6, false, 13));
                }
                ((InterfaceC6123mk1) obj4).setValue(null);
                return ug2;
            case 20:
                if (!((Boolean) obj).booleanValue()) {
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj4;
                    AbstractC3538d53.e((Context) obj2, (InterfaceC6123mk1) obj3, interfaceC6123mk2, B52.d((Set) interfaceC6123mk2.getValue(), ((C0854If) obj5).a));
                }
                return ug2;
            case 21:
                C5201jJ0 c5201jJ0 = (C5201jJ0) obj;
                C5201jJ0.i(c5201jJ0, C1371Ne1.l0, new JN(new C4064f4(15, (InterfaceC6123mk1) obj4, (C8322uy1) obj2), true, 2124355772));
                List list = (List) obj5;
                if (list == null) {
                    C5201jJ0.i(c5201jJ0, C1371Ne1.m0, YO.b);
                } else if (list.isEmpty()) {
                    C5201jJ0.i(c5201jJ0, C1371Ne1.n0, YO.c);
                } else {
                    c5201jJ0.j(list.size(), new ZW0(5, list), new ZW0(6, list), new JN(new C1666Qa0(list, (InterfaceC6123mk1) obj3, 1), true, 699646206));
                }
                return ug2;
            case 22:
                ((C4696hQ1) obj5).O = true;
                ((C3454cm1) obj4).a((AbstractC2439Xl1) obj3, (Bundle) obj2, (C1192Ll1) obj, Q50.O);
                return ug2;
            case 23:
                InterfaceC2990b30 interfaceC2990b31 = (InterfaceC2990b30) obj;
                C9184yA0 c9184yA2 = (C9184yA0) ((InterfaceC2232Vl2) obj3);
                C8427vM c8427vM = new C8427vM(C8427vM.b((((Number) c9184yA2.R.getValue()).floatValue() * 0.12f) + 0.1f, Qh3.d(4282219519L)));
                long j6 = C8427vM.g;
                InterfaceC2990b30.u0(interfaceC2990b31, C0675Gm0.Q(AbstractC6820pM.i(c8427vM, new C8427vM(j6)), R73.a(C2088Ub2.d(interfaceC2990b31.d()) * 0.5f, C2088Ub2.b(interfaceC2990b31.d()) * 0.92f), C2088Ub2.d(interfaceC2990b31.d()) * 0.9f, 8), 0L, 0L, 0.0f, null, 126);
                float f5 = 1.0f;
                InterfaceC2990b30.u0(interfaceC2990b31, C0675Gm0.Q(AbstractC6820pM.i(new C8427vM(C8427vM.b(((1.0f - ((Number) c9184yA2.R.getValue()).floatValue()) * 0.08f) + 0.06f, Qh3.d(4294922200L))), new C8427vM(j6)), R73.a(C2088Ub2.d(interfaceC2990b31.d()) * 0.45f, C2088Ub2.b(interfaceC2990b31.d()) * 0.18f), C2088Ub2.d(interfaceC2990b31.d()) * 0.7f, 8), 0L, 0L, 0.0f, null, 126);
                InterfaceC2990b30.u0(interfaceC2990b31, C0675Gm0.e0(new C5911ly1[]{new C5911ly1(Float.valueOf(0.0f), new C8427vM(Qh3.d(2567375646L))), new C5911ly1(Float.valueOf(0.12f), new C8427vM(j6)), new C5911ly1(Float.valueOf(0.62f), new C8427vM(j6)), new C5911ly1(Float.valueOf(1.0f), new C8427vM(Qh3.d(4060547870L)))}, 0.0f, 14), 0L, 0L, 0.0f, null, 126);
                Iterator it = ((List) obj5).iterator();
                while (true) {
                    double d = 3.141592653589793d;
                    InterfaceC2232Vl2 interfaceC2232Vl4 = (InterfaceC2232Vl2) obj2;
                    if (!it.hasNext()) {
                        for (C8021tq0 c8021tq0 : (List) obj4) {
                            float fFloatValue2 = ((Number) ((C9184yA0) interfaceC2232Vl4).R.getValue()).floatValue();
                            float f6 = c8021tq0.c;
                            long j7 = c8021tq0.f;
                            float f7 = fFloatValue2 * f6;
                            float f8 = c8021tq0.d;
                            float f9 = (f7 + f8) % f5;
                            float fB = (0.78f - (f9 * 0.62f)) * C2088Ub2.b(interfaceC2990b31.d());
                            double d2 = ((double) (f9 * 2.0f)) * d;
                            float fC = (interfaceC2990b31.C(c8021tq0.e) * ((float) Math.sin((float) ((((double) 1.3f) * d2) + ((double) (f8 * 6.0f)))))) + (C2088Ub2.d(interfaceC2990b31.d()) * c8021tq0.a);
                            if (f9 < 0.15f) {
                                f2 = f9 / 0.15f;
                                f = 1.0f;
                            } else if (f9 > 0.75f) {
                                f = 1.0f;
                                f2 = (1.0f - f9) / 0.25f;
                            } else {
                                f = 1.0f;
                                f2 = 1.0f;
                            }
                            float fH = AbstractC9316yf3.h(f2, 0.0f, f);
                            float fR = AbstractC6494o8.r(f9, 0.3f, 0.8f, interfaceC2990b31.C(c8021tq0.b));
                            long jA = R73.a(fC, fB);
                            C1461Ob c1461ObA = AbstractC7148qa3.a();
                            float f10 = fR * 0.92f;
                            float f11 = 0.42f * f10;
                            c1461ObA.i(C1935Sp1.e(jA), C1935Sp1.f(jA) + f11);
                            float f12 = fR * 0.62f;
                            float f13 = 0.02f * f10;
                            float f14 = 0.55f * fR;
                            float f15 = f10 * 0.52f;
                            c1461ObA.f(C1935Sp1.e(jA) - f12, C1935Sp1.f(jA) + f13, C1935Sp1.e(jA) - f14, C1935Sp1.f(jA) - f15, C1935Sp1.e(jA), C1935Sp1.f(jA) - (f10 * 0.22f));
                            c1461ObA.f(C1935Sp1.e(jA) + f14, C1935Sp1.f(jA) - f15, C1935Sp1.e(jA) + f12, C1935Sp1.f(jA) + f13, C1935Sp1.e(jA), C1935Sp1.f(jA) + f11);
                            c1461ObA.e();
                            float fSin = ((float) Math.sin((float) d2)) * 12.0f;
                            long jA2 = R73.a(fC, fB);
                            C7398rW2 c7398rW2H = interfaceC2990b31.H();
                            UG2 ug3 = ug2;
                            long jC = c7398rW2H.C();
                            c7398rW2H.t().o();
                            try {
                                ((LW1) c7398rW2H.P).I(fSin, jA2);
                                InterfaceC2990b30.Q(interfaceC2990b31, c1461ObA, C8427vM.b(0.16f * fH, j7), new C8279un2(f14, 0.0f, 1, 0, null, 26), 52);
                                InterfaceC2990b30.Q(interfaceC2990b31, c1461ObA, C8427vM.b(fH * 0.35f, j7), new C8279un2(fR * 0.28f, 0.0f, 1, 0, null, 26), 52);
                                InterfaceC2990b30.Q(interfaceC2990b31, c1461ObA, C8427vM.b(0.95f * fH, j7), new C8279un2(fR * 0.12f, 0.0f, 1, 0, null, 26), 52);
                                InterfaceC2990b30.Q(interfaceC2990b31, c1461ObA, C8427vM.b(fH * 0.7f, C8427vM.d), new C8279un2(fR * 0.04f, 0.0f, 1, 0, null, 26), 52);
                                AbstractC3708dj.p(c7398rW2H, jC);
                                ug2 = ug3;
                                f5 = 1.0f;
                                d = 3.141592653589793d;
                            } catch (Throwable th) {
                                AbstractC3708dj.p(c7398rW2H, jC);
                                throw th;
                            }
                        }
                        UG2 ug4 = ug2;
                        float fFloatValue3 = ((Number) ((C9184yA0) interfaceC2232Vl4).R.getValue()).floatValue();
                        long jA3 = R73.a(C2088Ub2.d(interfaceC2990b31.d()) * 0.66f, C2088Ub2.b(interfaceC2990b31.d()) * 0.4f);
                        int i10 = 0;
                        for (int i11 = 3; i10 < i11; i11 = 3) {
                            float f16 = ((i10 / 3.0f) + (1.4f * fFloatValue3)) % 1.0f;
                            float fH2 = AbstractC9316yf3.h(f16 < 0.2f ? f16 / 0.2f : f16 > 0.7f ? (1.0f - f16) / 0.3f : 1.0f, 0.0f, 1.0f);
                            float fC2 = interfaceC2990b31.C((f16 * 7.0f) + 9.0f);
                            long jA4 = R73.a((interfaceC2990b31.C(6) * ((float) Math.sin(f16 * 6.0f))) + (C2088Ub2.d(interfaceC2990b31.d()) * f16 * 0.12f) + C1935Sp1.e(jA3), C1935Sp1.f(jA3) - ((C2088Ub2.b(interfaceC2990b31.d()) * f16) * 0.16f));
                            C1461Ob c1461ObA2 = AbstractC7148qa3.a();
                            float f17 = fC2 / 2;
                            c1461ObA2.i(C1935Sp1.e(jA4) - f17, C1935Sp1.f(jA4) - f17);
                            c1461ObA2.h(C1935Sp1.e(jA4) + f17, C1935Sp1.f(jA4) - f17);
                            c1461ObA2.h(C1935Sp1.e(jA4) - f17, C1935Sp1.f(jA4) + f17);
                            c1461ObA2.h(C1935Sp1.e(jA4) + f17, C1935Sp1.f(jA4) + f17);
                            long jD = Qh3.d(4290369535L);
                            InterfaceC2990b30.Q(interfaceC2990b31, c1461ObA2, C8427vM.b(fH2 * 0.22f, jD), new C8279un2(fC2 * 0.32f, 0.0f, 1, 0, null, 26), 52);
                            InterfaceC2990b30.Q(interfaceC2990b31, c1461ObA2, C8427vM.b(fH2 * 0.95f, jD), new C8279un2(fC2 * 0.12f, 0.0f, 1, 0, null, 26), 52);
                            i10++;
                            ug4 = ug4;
                        }
                        return ug4;
                    }
                    C1089Kl2 c1089Kl2 = (C1089Kl2) it.next();
                    float fH3 = AbstractC9316yf3.h((((float) Math.sin((float) (((double) (((((Number) ((C9184yA0) interfaceC2232Vl4).R.getValue()).floatValue() * f3) + c1089Kl2.d) * 2.0f)) * 3.141592653589793d))) * 0.5f) + 0.5f, 0.0f, 1.0f);
                    long jA5 = R73.a(C2088Ub2.d(interfaceC2990b31.d()) * c1089Kl2.a, C2088Ub2.b(interfaceC2990b31.d()) * c1089Kl2.b);
                    float fR2 = AbstractC6494o8.r(fH3, 0.8f, 0.6f, interfaceC2990b31.C(c1089Kl2.c));
                    long jB = C8427vM.b((fH3 * 0.75f) + 0.25f, Qh3.d(4292733183L));
                    interfaceC2990b31.G(C8427vM.b(C8427vM.d(jB) * 0.25f, jB), fR2 * 1.8f, (120 & 4) != 0 ? interfaceC2990b31.b0() : jA5, 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                    float f18 = 0.35f * fR2;
                    interfaceC2990b31.y(jB, R73.a(C1935Sp1.e(jA5) - fR2, C1935Sp1.f(jA5)), R73.a(C1935Sp1.e(jA5) + fR2, C1935Sp1.f(jA5)), f18, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                    interfaceC2990b31.y(jB, R73.a(C1935Sp1.e(jA5), C1935Sp1.f(jA5) - fR2), R73.a(C1935Sp1.e(jA5), C1935Sp1.f(jA5) + fR2), f18, (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
                    f3 = 3.0f;
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue3 = bool2.booleanValue();
                ((InterfaceC6123mk1) obj4).setValue(bool2);
                AbstractC5030if3.f((WU) obj5, null, 0, new C2447Xn1((S72) obj3, zBooleanValue3, (Context) obj2, null), 3);
                return ug2;
            case 25:
                AbstractC7718sh3.g((C3773dz1) obj5, (C2628Zg2) obj2, (InterfaceC6123mk1) obj4, (InterfaceC6123mk1) obj3, ((C1935Sp1) obj).a);
                return ug2;
            case 26:
                C6009mK0 c6009mK0 = (C6009mK0) obj;
                C6009mK0.i(c6009mK0, "suggested", new JN(new C7536s20(i, (C2045Tr) ((InterfaceC0139Bi0) obj4)), true, 942399174), 2);
                List list2 = (List) obj5;
                if (!list2.isEmpty()) {
                    C6009mK0.i(c6009mK0, "recent_head", new JN(new C9416z3(13, (TW0) ((InterfaceC0035Ai0) obj3)), true, -910254325), 2);
                    c6009mK0.j(list2.size(), new ZW0(23, list2), new ZW0(24, list2), new JN(new C6674oo0(list2, (InterfaceC0139Bi0) obj2, 4), true, -632812321));
                }
                return ug2;
            case 27:
                InterfaceC2300Wc2 interfaceC2300Wc2 = (InterfaceC2300Wc2) ((AD1) obj5).b.get((String) obj);
                if (interfaceC2300Wc2 == null) {
                    return null;
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj2;
                InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) obj3;
                C5766lQ1 c5766lQ2 = (C5766lQ1) obj4;
                if (interfaceC2300Wc2 instanceof C1884Sc2) {
                    return AbstractC8271ul2.d(c5766lQ2, interfaceC0139Bi1, linkedHashMap, ((C1884Sc2) interfaceC2300Wc2).a, true);
                }
                if (interfaceC2300Wc2 instanceof C2092Uc2) {
                    return AbstractC8271ul2.d(c5766lQ2, interfaceC0139Bi1, linkedHashMap, ((C2092Uc2) interfaceC2300Wc2).a, false);
                }
                if (interfaceC2300Wc2 instanceof C2196Vc2) {
                    return (String) C0985Jl2.Z.get(((C2196Vc2) interfaceC2300Wc2).a);
                }
                if (!(interfaceC2300Wc2 instanceof C1988Tc2)) {
                    throw new C6288nN();
                }
                int i12 = ((C1988Tc2) interfaceC2300Wc2).a;
                if (i12 < 0) {
                    return null;
                }
                return AbstractC1730Qq0.r(i12, true);
            default:
                C9529zT1 c9529zT1 = (C9529zT1) obj;
                LQ1 lq1 = AbstractC7653sT1.a;
                C9261yT1 c9261yT1 = (C9261yT1) obj5;
                c9261yT1.g(C9529zT1.a(c9529zT1, AbstractC7653sT1.f(c9529zT1.b), null, null, null, null, 0L, null, 254));
                ((InterfaceC6123mk1) obj4).setValue(c9261yT1.h());
                ((InterfaceC6123mk1) obj3).setValue(c9261yT1.c());
                ((InterfaceC6123mk1) obj2).setValue(null);
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5670l4(InterfaceC6123mk1 interfaceC6123mk1, BA0 ba0, C4964iQ1 c4964iQ1, WU wu) {
        super(1);
        this.P = 13;
        this.R = interfaceC6123mk1;
        this.S = ba0;
        this.T = c4964iQ1;
        this.Q = wu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5670l4(Context context, C0853Ie2 c0853Ie2, C5286jd2 c5286jd2, InterfaceC6123mk1 interfaceC6123mk1) {
        super(1);
        this.P = 18;
        this.T = context;
        this.Q = c0853Ie2;
        this.S = c5286jd2;
        this.R = interfaceC6123mk1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5670l4(Object obj, InterfaceC6123mk1 interfaceC6123mk1, Object obj2, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
        this.R = interfaceC6123mk1;
        this.T = obj2;
        this.S = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5670l4(Object obj, Object obj2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
        this.T = obj2;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5670l4(Object obj, Object obj2, Object obj3, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
        this.S = obj2;
        this.T = obj3;
        this.R = interfaceC6123mk1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5670l4(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
    }
}
