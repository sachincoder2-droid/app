package defpackage;

import android.graphics.Bitmap;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.LinearLayout;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class I extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(Object obj, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
    }

    /* JADX WARN: Code duplicated, block: B:177:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:187:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:292:0x0771  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Throwable {
        Object nu1;
        C5911ly1 c5911ly1;
        String str;
        C0482Eq c0482Eq;
        int i;
        boolean z;
        C7398rW2 c7398rW2;
        float f;
        Object value;
        int i2 = -1;
        int i3 = 0;
        boolean z2 = false;
        z = false;
        boolean z3 = false;
        switch (this.P) {
            case 0:
                return obj == ((J) this.Q) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC4312g0 abstractC4312g0 = (AbstractC4312g0) this.Q;
                abstractC4312g0.getClass();
                StringBuilder sb = new StringBuilder();
                Object key = entry.getKey();
                sb.append(key == abstractC4312g0 ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value2 = entry.getValue();
                sb.append(value2 != abstractC4312g0 ? String.valueOf(value2) : "(this Map)");
                return sb.toString();
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) ((C8890x5) this.Q).f;
                if (interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k(bool);
                }
                return UG2.a;
            case 3:
                int iIntValue = ((Number) obj).intValue();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = ((C9426z5) this.Q).b(iIntValue);
                return layoutParams;
            case 4:
                String string = AbstractC5868ln2.s0(AbstractC5868ln2.X(":", AbstractC5868ln2.s0((String) obj).toString())).toString();
                if (AbstractC8011tn2.u(string, "maya_plan", false)) {
                    try {
                        nu1 = new JSONObject(AbstractC5868ln2.s0(AbstractC5868ln2.X("maya_plan", string)).toString());
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    JSONObject jSONObject = (JSONObject) nu1;
                    if (jSONObject == null) {
                        c5911ly1 = null;
                    } else {
                        Double dK = Ub3.k(jSONObject.opt("daily_pct"));
                        Double dK2 = Ub3.k(jSONObject.opt("weekly_pct"));
                        if (dK == null && dK2 == null) {
                            c5911ly1 = null;
                        } else {
                            c5911ly1 = new C5911ly1(dK, dK2);
                        }
                    }
                    break;
                } else {
                    c5911ly1 = null;
                }
                if (c5911ly1 != null) {
                    ((C8933xE1) ((X7) this.Q).e).d((Double) c5911ly1.O, (Double) c5911ly1.P);
                }
                return UG2.a;
            case 5:
                InterfaceC3019b9 interfaceC3019b9 = (InterfaceC3019b9) obj;
                if (interfaceC3019b9.s()) {
                    if (interfaceC3019b9.c().b) {
                        interfaceC3019b9.r();
                    }
                    Iterator it = interfaceC3019b9.c().i.entrySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        II0 ii0 = (II0) this.Q;
                        if (zHasNext) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            II0.a(ii0, (C4012es0) entry2.getKey(), ((Number) entry2.getValue()).intValue(), interfaceC3019b9.m());
                        } else {
                            for (AbstractC0472En1 abstractC0472En1 = interfaceC3019b9.m().c0; !abstractC0472En1.equals(ii0.a.m()); abstractC0472En1 = abstractC0472En1.c0) {
                                for (C4012es0 c4012es0 : ii0.c(abstractC0472En1).keySet()) {
                                    II0.a(ii0, c4012es0, ii0.d(abstractC0472En1, c4012es0), abstractC0472En1);
                                }
                            }
                        }
                    }
                }
                return UG2.a;
            case 6:
                return new P2((C8330v00) this.Q, 1);
            case 7:
                ((C5137j42) obj).f(AbstractC5132j32.c, new C4866i32(EnumC5338jp0.O, ((InterfaceC2455Xp1) this.Q).a(), 2, true));
                return UG2.a;
            case 8:
                ((HI0) this.Q).X((GY) obj);
                return UG2.a;
            case 9:
                InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) ((C5819ld) this.Q).d.e(obj);
                return new C3568dC0(interfaceC2232Vl2 != null ? ((C3568dC0) interfaceC2232Vl2.getValue()).a : 0L);
            case 10:
                C3735dq c3735dq = (C3735dq) obj;
                C2628Zg2 c2628Zg2 = (C2628Zg2) this.Q;
                Iterator it2 = c2628Zg2.iterator();
                while (true) {
                    C2042Tq0 c2042Tq0 = (C2042Tq0) it2;
                    boolean zHasNext2 = c2042Tq0.hasNext();
                    str = c3735dq.a;
                    if (zHasNext2) {
                        if (AbstractC2894ag3.b(((C3735dq) c2042Tq0.next()).a, str)) {
                            i2 = i3;
                        } else {
                            i3++;
                        }
                    }
                }
                if (i2 < 0) {
                    c2628Zg2.add(c3735dq);
                } else {
                    String str2 = c3735dq.b;
                    if (AbstractC8011tn2.o(str2)) {
                        str2 = ((C3735dq) c2628Zg2.get(i2)).b;
                    }
                    c2628Zg2.set(i2, new C3735dq(str, c3735dq.c, str2));
                }
                return UG2.a;
            case 11:
                C2369Wu c2369Wu = (C2369Wu) obj;
                C6417nr c6417nr = (C6417nr) this.Q;
                if (c2369Wu.a() * c6417nr.e0 < 0.0f || C2088Ub2.c(c2369Wu.O.d()) <= 0.0f) {
                    return c2369Wu.b(C9616zn.U);
                }
                float f2 = 2;
                float fMin = Math.min(K10.a(c6417nr.e0, 0.0f) ? 1.0f : (float) Math.ceil(c2369Wu.a() * c6417nr.e0), (float) Math.ceil(C2088Ub2.c(c2369Wu.O.d()) / f2));
                float f3 = fMin / f2;
                long jA = R73.a(f3, f3);
                long jA2 = AbstractC4986iW.a(C2088Ub2.d(c2369Wu.O.d()) - fMin, C2088Ub2.b(c2369Wu.O.d()) - fMin);
                float f4 = fMin * f2;
                boolean z4 = f4 > C2088Ub2.c(c2369Wu.O.d());
                AbstractC2959aw1 abstractC2959aw1N = c6417nr.g0.n(c2369Wu.O.d(), c2369Wu.O.getLayoutDirection(), c2369Wu);
                if (!(abstractC2959aw1N instanceof C2479Xv1)) {
                    if (!(abstractC2959aw1N instanceof C2687Zv1)) {
                        if (!(abstractC2959aw1N instanceof C2583Yv1)) {
                            throw new C6288nN();
                        }
                        AbstractC8032tt abstractC8032tt = c6417nr.f0;
                        if (z4) {
                            jA = 0;
                        }
                        if (z4) {
                            jA2 = c2369Wu.O.d();
                        }
                        return c2369Wu.b(new C5613kr(abstractC8032tt, jA, jA2, z4 ? C6892pd0.a : new C8279un2(fMin, 0.0f, 0, 0, null, 30), 0));
                    }
                    AbstractC8032tt abstractC8032tt2 = c6417nr.f0;
                    PW1 pw1 = ((C2687Zv1) abstractC2959aw1N).a;
                    if (Ug3.e(pw1)) {
                        return c2369Wu.b(new C6149mr(z4, abstractC8032tt2, pw1.e, f3, fMin, jA, jA2, new C8279un2(fMin, 0.0f, 0, 0, null, 30)));
                    }
                    if (c6417nr.d0 == null) {
                        c6417nr.d0 = new C5345jr();
                    }
                    C5345jr c5345jr = c6417nr.d0;
                    InterfaceC0620Fy1 interfaceC0620Fy1 = c5345jr.d;
                    InterfaceC0620Fy1 interfaceC0620Fy2 = interfaceC0620Fy1;
                    if (interfaceC0620Fy1 == null) {
                        C1461Ob c1461ObA = AbstractC7148qa3.a();
                        c5345jr.d = c1461ObA;
                        interfaceC0620Fy2 = c1461ObA;
                    }
                    C1461Ob c1461Ob = (C1461Ob) interfaceC0620Fy2;
                    c1461Ob.k();
                    InterfaceC0620Fy1.c(c1461Ob, pw1);
                    if (!z4) {
                        InterfaceC0620Fy1 interfaceC0620Fy1A = AbstractC7148qa3.a();
                        InterfaceC0620Fy1.c(interfaceC0620Fy1A, new PW1(fMin, fMin, pw1.b() - fMin, pw1.a() - fMin, C4401gJ2.g(fMin, pw1.e), C4401gJ2.g(fMin, pw1.f), C4401gJ2.g(fMin, pw1.g), C4401gJ2.g(fMin, pw1.h)));
                        c1461Ob.j(c1461Ob, interfaceC0620Fy1A, 0);
                    }
                    return c2369Wu.b(new C1(17, c1461Ob, abstractC8032tt2));
                }
                AbstractC8032tt abstractC8032tt3 = c6417nr.f0;
                C2479Xv1 c2479Xv1 = (C2479Xv1) abstractC2959aw1N;
                if (z4) {
                    return c2369Wu.b(new C1(16, c2479Xv1, abstractC8032tt3));
                }
                if (abstractC8032tt3 instanceof C0453Ei2) {
                    long j = ((C0453Ei2) abstractC8032tt3).a;
                    c0482Eq = new C0482Eq(j, 5, Build.VERSION.SDK_INT >= 29 ? C0586Fq.a.a(j, 5) : new PorterDuffColorFilter(Qh3.n(j), T93.d(5)));
                    i = 1;
                } else {
                    c0482Eq = null;
                    i = 0;
                }
                InterfaceC0620Fy1 interfaceC0620Fy3 = c2479Xv1.a;
                C6298nP1 c6298nP1G = ((C1461Ob) interfaceC0620Fy3).g();
                if (c6417nr.d0 == null) {
                    c6417nr.d0 = new C5345jr();
                }
                C5345jr c5345jr2 = c6417nr.d0;
                InterfaceC0620Fy1 interfaceC0620Fy1A2 = c5345jr2.d;
                if (interfaceC0620Fy1A2 == null) {
                    interfaceC0620Fy1A2 = AbstractC7148qa3.a();
                    c5345jr2.d = interfaceC0620Fy1A2;
                }
                InterfaceC0620Fy1 interfaceC0620Fy4 = interfaceC0620Fy1A2;
                C1461Ob c1461Ob2 = (C1461Ob) interfaceC0620Fy4;
                c1461Ob2.k();
                InterfaceC0620Fy1.b(interfaceC0620Fy4, c6298nP1G);
                c1461Ob2.j(c1461Ob2, interfaceC0620Fy3, 0);
                C5766lQ1 c5766lQ1 = new C5766lQ1();
                long jA3 = Mf3.a((int) Math.ceil(c6298nP1G.g()), (int) Math.ceil(c6298nP1G.d()));
                C5345jr c5345jr3 = c6417nr.d0;
                C6613ob c6613obB = c5345jr3.a;
                InterfaceC3024bA interfaceC3024bAA = c5345jr3.b;
                C8581vw0 c8581vw0 = c6613obB != null ? new C8581vw0(c6613obB.a()) : null;
                if (!(c8581vw0 == null ? false : C8581vw0.a(c8581vw0.a, 0))) {
                    C8581vw0 c8581vw1 = c6613obB != null ? new C8581vw0(c6613obB.a()) : null;
                    z = (c8581vw1 instanceof C8581vw0) && i == c8581vw1.a;
                }
                if (c6613obB == null || interfaceC3024bAA == null) {
                    c6613obB = AbstractC2889af3.b((int) (jA3 >> 32), (int) (jA3 & 4294967295L), i);
                    c5345jr3.a = c6613obB;
                    interfaceC3024bAA = AbstractC5838lg3.a(c6613obB);
                    c5345jr3.b = interfaceC3024bAA;
                } else {
                    float fD = C2088Ub2.d(c2369Wu.O.d());
                    Bitmap bitmap = c6613obB.a;
                    if (fD > bitmap.getWidth() || C2088Ub2.b(c2369Wu.O.d()) > bitmap.getHeight() || !z) {
                        c6613obB = AbstractC2889af3.b((int) (jA3 >> 32), (int) (jA3 & 4294967295L), i);
                        c5345jr3.a = c6613obB;
                        interfaceC3024bAA = AbstractC5838lg3.a(c6613obB);
                        c5345jr3.b = interfaceC3024bAA;
                    }
                }
                C6613ob c6613ob = c6613obB;
                InterfaceC3024bA interfaceC3024bA = interfaceC3024bAA;
                C4898iA c4898iA = c5345jr3.c;
                if (c4898iA == null) {
                    c4898iA = new C4898iA();
                    c5345jr3.c = c4898iA;
                }
                long jD = Mf3.d(jA3);
                EnumC8144uI0 layoutDirection = c2369Wu.O.getLayoutDirection();
                C4630hA c4630hA = c4898iA.O;
                GY gy = c4630hA.a;
                EnumC8144uI0 enumC8144uI0 = c4630hA.b;
                InterfaceC3024bA interfaceC3024bA2 = c4630hA.c;
                long j2 = c4630hA.d;
                c4630hA.a = c2369Wu;
                c4630hA.b = layoutDirection;
                c4630hA.c = interfaceC3024bA;
                c4630hA.d = jD;
                interfaceC3024bA.o();
                InterfaceC2990b30.e0(c4898iA, C8427vM.b, 0L, jD, 0.0f, null, 58);
                float f5 = -c6298nP1G.a;
                float f6 = -c6298nP1G.b;
                C7398rW2 c7398rW3 = c4898iA.P;
                ((LW1) c7398rW3.P).M(f5, f6);
                try {
                    try {
                        InterfaceC2990b30.k(c4898iA, c2479Xv1.a, abstractC8032tt3, 0.0f, new C8279un2(f4, 0.0f, 0, 0, null, 30), 52);
                        float f7 = 1;
                        float fD2 = (C2088Ub2.d(c4898iA.d()) + f7) / C2088Ub2.d(c4898iA.d());
                        float fB = (C2088Ub2.b(c4898iA.d()) + f7) / C2088Ub2.b(c4898iA.d());
                        long jB0 = c4898iA.b0();
                        long jC = c7398rW3.C();
                        c7398rW3.t().o();
                        c7398rW2 = c7398rW3;
                        try {
                            ((LW1) c7398rW2.P).J(fD2, fB, jB0);
                            InterfaceC2990b30.k(c4898iA, interfaceC0620Fy4, abstractC8032tt3, 0.0f, null, 28);
                            try {
                                c7398rW2.t().k();
                                c7398rW2.W(jC);
                                ((LW1) c7398rW2.P).M(-f5, -f6);
                                interfaceC3024bA.k();
                                c4630hA.a = gy;
                                c4630hA.b = enumC8144uI0;
                                c4630hA.c = interfaceC3024bA2;
                                c4630hA.d = j2;
                                c6613ob.a.prepareToDraw();
                                c5766lQ1.O = c6613ob;
                                return c2369Wu.b(new C5881lr(c6298nP1G, c5766lQ1, jA3, c0482Eq));
                            } catch (Throwable th2) {
                                th = th2;
                                f = f6;
                                ((LW1) c7398rW2.P).M(-f5, -f);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            f = f6;
                            try {
                                c7398rW2.t().k();
                                c7398rW2.W(jC);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                ((LW1) c7398rW2.P).M(-f5, -f);
                                throw th;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        c7398rW2 = c7398rW3;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    c7398rW2 = c7398rW3;
                    f = f6;
                }
                break;
            case 12:
                WebView webView = (WebView) this.Q;
                ViewParent parent = webView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                return webView;
            case TYPE_UINT32_VALUE:
                Set set = BrowserActivity.q0;
                BrowserActivity browserActivity = (BrowserActivity) this.Q;
                C3747dt c3747dtU = browserActivity.u();
                WebView webView2 = c3747dtU != null ? c3747dtU.e : null;
                if (webView2 == null || !webView2.canGoBack()) {
                    browserActivity.finish();
                } else {
                    webView2.goBack();
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C4105fC2 c4105fC2 = (C4105fC2) obj;
                ((C5443kC2) ((InterfaceC0035Ai0) ((ND2) this.Q).b).a()).getClass();
                String str3 = c4105fC2.c;
                String strE = AbstractC8011tn2.o(str3) ? "(no parameters)" : AbstractC6079mb1.e("(", str3, ")");
                String strP0 = AbstractC5868ln2.p0(180, c4105fC2.b);
                StringBuilder sb2 = new StringBuilder();
                AbstractC0707Gu0.p(sb2, c4105fC2.a, " ", strE, " — ");
                sb2.append(strP0);
                return sb2.toString();
            case TYPE_SFIXED32_VALUE:
                long j3 = ((C1935Sp1) obj).a;
                C4126fI c4126fI = (C4126fI) this.Q;
                if (c4126fI.h0) {
                    c4126fI.i0.a();
                }
                return UG2.a;
            case 16:
                C0326Dd c0326Dd = (C0326Dd) obj;
                float f8 = c0326Dd.b;
                if (f8 < 0.0f) {
                    f8 = 0.0f;
                }
                if (f8 > 1.0f) {
                    f8 = 1.0f;
                }
                float f9 = c0326Dd.c;
                if (f9 < -0.5f) {
                    f9 = -0.5f;
                }
                if (f9 > 0.5f) {
                    f9 = 0.5f;
                }
                float f10 = c0326Dd.d;
                float f11 = f10 >= -0.5f ? f10 : -0.5f;
                float f12 = f11 <= 0.5f ? f11 : 0.5f;
                float f13 = c0326Dd.a;
                float f14 = f13 >= 0.0f ? f13 : 0.0f;
                return new C8427vM(C8427vM.a(Qh3.a(f8, f9, f12, f14 <= 1.0f ? f14 : 1.0f, GM.t), (CM) this.Q));
            case TYPE_SINT32_VALUE:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) this.Q).cancel();
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                ((C2836aU) this.Q).a.setValue(new YT(((C1935Sp1) obj).a));
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Throwable th7 = (Throwable) obj;
                PW pw = (PW) this.Q;
                if (th7 != null) {
                    pw.U.n(new C9303yd0(th7));
                }
                if (pw.W.P != C6536oI.m0) {
                    ((C6147mq1) pw.W.getValue()).close();
                }
                return UG2.a;
            case 20:
                D70 d70 = (D70) obj;
                V70 v70 = ((C9283yZ) this.Q).b;
                if (v70.c()) {
                    if (v70.a.getBoolean(d70.O, d70.R)) {
                        z3 = true;
                    }
                }
                return Boolean.valueOf(z3);
            case 21:
                C4859i20 c4859i20 = (C4859i20) obj;
                if (!c4859i20.O.a0) {
                    return EnumC2779aF2.P;
                }
                C4859i20 c4859i21 = c4859i20.c0;
                EnumC2779aF2 enumC2779aF2 = EnumC2779aF2.O;
                if (c4859i21 != null) {
                    I i4 = new I((LW1) this.Q, 21);
                    if (i4.k(c4859i21) == enumC2779aF2) {
                        Wb3.g(c4859i21, i4);
                    }
                }
                c4859i20.c0 = null;
                c4859i20.b0 = null;
                return enumC2779aF2;
            case 22:
                ((C9169y70) this.Q).getClass();
                return C9169y70.c((C6758p70) obj);
            case 23:
                String str4 = (String) obj;
                C2544Yl2 c2544Yl2 = ((C7843tA) this.Q).h;
                do {
                    value = c2544Yl2.getValue();
                } while (!c2544Yl2.h(value, CA.a((CA) value, null, 0, 0, 0.0f, false, null, null, str4, 127)));
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((C9293yb0) this.Q).getClass();
                return C9293yb0.g((P90) obj);
            case 25:
                return Boolean.valueOf(((C5013ic0) obj).a == ((C5013ic0) this.Q).a);
            case 26:
                C2206Vf0 c2206Vf0 = (C2206Vf0) obj;
                String lowerCase = (c2206Vf0.b + " " + c2206Vf0.c).toLowerCase(Locale.ROOT);
                String[] strArr = (String[]) this.Q;
                int length = strArr.length;
                for (int i5 = 0; i5 < length; i5++) {
                    if (AbstractC5868ln2.x(lowerCase, strArr[i5], false)) {
                        z2 = true;
                        return Boolean.valueOf(z2);
                    }
                }
                return Boolean.valueOf(z2);
            case 27:
                C5191jG2 c5191jG2 = (C5191jG2) obj;
                return ((C7710sg0) this.Q).a(new C5191jG2(null, c5191jG2.b, c5191jG2.c, c5191jG2.d, c5191jG2.e)).getValue();
            case 28:
                boolean zCompareAndSet = AbstractC8809wm0.b.compareAndSet(false, true);
                UG2 ug2 = UG2.a;
                if (zCompareAndSet) {
                    ((InterfaceC8659wD) this.Q).s(ug2);
                }
                return ug2;
            default:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                InterfaceC3024bA interfaceC3024bAT = interfaceC2990b30.H().t();
                InterfaceC0555Fi0 interfaceC0555Fi0 = ((C1298Mm0) this.Q).R;
                if (interfaceC0555Fi0 != null) {
                    interfaceC0555Fi0.j(interfaceC3024bAT, (C1091Km0) interfaceC2990b30.H().Q);
                }
                return UG2.a;
        }
    }
}
