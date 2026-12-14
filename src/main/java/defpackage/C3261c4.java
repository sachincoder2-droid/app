package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: c4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3261c4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3261c4(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, EH0 eh0, C5625ku c5625ku, C5911ly1 c5911ly1) {
        super(3);
        this.P = 9;
        this.T = c3639dU;
        this.Q = interfaceC6123mk1;
        this.S = eh0;
        this.R = c5625ku;
        this.U = c5911ly1;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Ze3.a(new C5533kZ0((WU) this.T, (String) this.S, (C3454cm1) this.Q, (C5398k30) this.R, 22), null, false, null, null, ZF2.m(1493483457, c7639sQ, new C2289Wa((InterfaceC6123mk1) ((InterfaceC2232Vl2) this.U), 4)), c7639sQ, 196608, 30);
            AbstractC5375jy1 abstractC5375jy1D = AbstractC9291ya3.d(R.drawable.maya_logo, c7639sQ);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC7156qc1.c;
            AbstractC5030if3.a(abstractC5375jy1D, null, AbstractC7183qh3.a(d.l(a.q(c2527Yh1, 0.0f, 0.0f, f, 0.0f, 11), 32), RW1.b(f)), null, null, 0.0f, null, c7639sQ, 56, 120);
        }
        return UG2.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC2904ai3.i(AbstractC6086mc3.p(), AbstractC5952m63.i(R.string.settings_core_hub_maya_title, c7639sQ), (InterfaceC0035Ai0) this.S, null, AbstractC5952m63.i(R.string.settings_core_hub_maya_sub, c7639sQ), null, 0L, false, "page.maya", c7639sQ, 100663296, 232);
            AbstractC2904ai3.i(Hf3.a(), AbstractC5952m63.i(R.string.settings_core_hub_voice_engine_title, c7639sQ), (InterfaceC0035Ai0) this.Q, null, AbstractC5952m63.i(R.string.settings_core_hub_voice_engine_sub, c7639sQ), null, 0L, false, "page.voice_engine", c7639sQ, 100663296, 232);
            AbstractC2904ai3.i(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_core_hub_secret_title, c7639sQ), (InterfaceC0035Ai0) this.R, null, AbstractC5952m63.i(R.string.settings_core_hub_secret_sub, c7639sQ), null, 0L, false, "page.secret", c7639sQ, 100663296, 232);
            AbstractC2904ai3.i(Ze3.b(), AbstractC5952m63.i(R.string.settings_core_hub_skills_title, c7639sQ), (InterfaceC0035Ai0) this.T, null, AbstractC5952m63.i(R.string.settings_core_hub_skills_sub, c7639sQ), null, 0L, false, "page.skills", c7639sQ, 100663296, 232);
            AbstractC2904ai3.i(AbstractC6726p03.u0(), AbstractC5952m63.i(R.string.settings_core_hub_subagents_title, c7639sQ), (InterfaceC0035Ai0) this.U, null, AbstractC5952m63.i(R.string.settings_core_hub_subagents_sub, c7639sQ), null, 0L, false, "page.subagents", c7639sQ, 113246208, 104);
        }
        return UG2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String str = (String) ((InterfaceC6123mk1) this.Q).getValue();
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            JN jn = ((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? AbstractC7635sP.a : null;
            IH.i(str, new C8878x22((C3639dU) ((WU) this.T), (InterfaceC6123mk1) this.Q, (InterfaceC6123mk1) this.S, (InterfaceC6123mk1) this.R, (S72) this.U), d.d(C2527Yh1.b, 1.0f), false, false, null, null, AbstractC7635sP.b, null, null, null, null, jn, zBooleanValue, null, null, null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ), c7639sQ, 12583296, 12582912, 0, 1953656);
        }
        return UG2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        String strG;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_safety_social_daily_callout, c7639sQ), null, EnumC4567gx.O, c7639sQ, 384, 2);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 10;
            String strH = AbstractC7896tN0.h(c2527Yh1, f, c7639sQ, R.string.settings_safety_social_daily_title, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            C2528Yh2 c2528Yh2 = (C2528Yh2) this.T;
            Context context = (Context) this.S;
            C0317Da2 c0317Da2 = new C0317Da2(c2528Yh2, context, interfaceC6123mk1, 6);
            boolean zBooleanValue2 = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.R;
            if (zBooleanValue2) {
                c7639sQ.b0(987126524);
                strG = AbstractC5952m63.j(R.string.settings_safety_social_daily_on, new Object[]{((C2632Zh2) interfaceC6123mk2.getValue()).a()}, c7639sQ);
                c7639sQ.r(false);
            } else {
                strG = AbstractC7896tN0.g(c7639sQ, 987129542, R.string.settings_safety_common_off, c7639sQ, false);
            }
            AbstractC2904ai3.k(strH, zBooleanValue, c0317Da2, strG, null, false, "social.daily", c7639sQ, 1572864, 48);
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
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
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.U;
                String str = (String) interfaceC6123mk3.getValue();
                C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                c7639sQ.b0(-516713213);
                Object objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    objQ = new C3819e82(interfaceC6123mk3, 5);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                IH.i(str, (InterfaceC0139Bi0) objQ, layoutWeightElement, false, false, null, null, AbstractC8975xP.c, null, null, null, null, null, false, null, null, null, true, 0, 0, null, c1041Jz2N, c7639sQ, 12582960, 12582912, 0, 1965944);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 0));
                IH.g(new C1591Ph1(interfaceC6123mk3, c2528Yh2, context, interfaceC6123mk2, 14), a.q(c2527Yh1, 8, 0.0f, 0.0f, 0.0f, 14), false, null, null, null, null, null, null, AbstractC8975xP.d, c7639sQ, 805306416, 508);
                c7639sQ.r(true);
            }
        }
        return UG2.a;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) throws Throwable {
        C6986pz0 c6986pz0G0;
        int i;
        C6986pz0 c6986pz0;
        C6536oI c6536oI = C6300nQ.a;
        int i2 = 16;
        UG2 ug2 = UG2.a;
        Object obj4 = this.U;
        Object obj5 = this.T;
        Object obj6 = this.Q;
        Object obj7 = this.R;
        Object obj8 = this.S;
        switch (this.P) {
            case 0:
                NM nm = (NM) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((14 & iIntValue) == 0) {
                    iIntValue |= c7639sQ.g(nm) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2904ai3.h(AbstractC3409cc3.c(), AbstractC5952m63.i(R.string.settings_core_adv_wallpaper_set_title, c7639sQ), AbstractC5952m63.i(R.string.settings_core_adv_wallpaper_set_sub, c7639sQ), new E0(nm, (Context) obj8, 7), null, 0L, "appearance.wallpaper", c7639sQ, 1572864);
                    Lf3.b(0, c7639sQ);
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj6;
                    String str = (String) interfaceC6123mk1.getValue();
                    G3 g3 = new G3(10, (C3639dU) ((WU) obj5), interfaceC6123mk1, (S72) obj4);
                    c7639sQ.b0(2137881821);
                    Object objQ = c7639sQ.Q();
                    if (objQ == c6536oI) {
                        objQ = new C7540s3((InterfaceC6123mk1) obj7, 1);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    L83.o(str, g3, (InterfaceC0139Bi0) objQ, c7639sQ, 384);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    BrowserActivity browserActivity = (BrowserActivity) obj8;
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj6;
                    BrowserActivity.n(browserActivity, R.string.toolsui_browser_new_tab, AbstractC6726p03.e(), false, new C3213bt(browserActivity, interfaceC6123mk2, 0), c7639sQ2, 32768, 4);
                    BrowserActivity.n((BrowserActivity) obj8, R.string.toolsui_browser_reload, AbstractC6726p03.i0(), false, new C3213bt(browserActivity, interfaceC6123mk2, 1), c7639sQ2, 32768, 4);
                    C6986pz0 c6986pz0B = AbstractC4778hi3.a;
                    if (c6986pz0B == null) {
                        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Computer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i3 = ZJ2.a;
                        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
                        C0724Gy1 c0724Gy1C = AbstractC1329Mu.c(20.0f, 18.0f);
                        c0724Gy1C.d(1.1f, 0.0f, 1.99f, -0.9f, 1.99f, -2.0f);
                        c0724Gy1C.g(22.0f, 6.0f);
                        c0724Gy1C.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        c0724Gy1C.e(4.0f);
                        c0724Gy1C.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        c0724Gy1C.m(10.0f);
                        c0724Gy1C.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        c0724Gy1C.e(1.0f);
                        c0724Gy1C.d(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        c0724Gy1C.k(0.45f, 1.0f, 1.0f, 1.0f);
                        c0724Gy1C.f(22.0f);
                        c0724Gy1C.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        c0724Gy1C.k(-0.45f, -1.0f, -1.0f, -1.0f);
                        c0724Gy1C.f(-3.0f);
                        c0724Gy1C.b();
                        c0724Gy1C.i(5.0f, 6.0f);
                        c0724Gy1C.f(14.0f);
                        c0724Gy1C.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        c0724Gy1C.m(8.0f);
                        c0724Gy1C.d(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        c0724Gy1C.e(5.0f);
                        c0724Gy1C.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        c0724Gy1C.l(7.0f);
                        c0724Gy1C.d(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        c0724Gy1C.b();
                        C6450nz0.a(c6450nz0, c0724Gy1C.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        c6986pz0B = c6450nz0.b();
                        AbstractC4778hi3.a = c6986pz0B;
                    }
                    C3747dt c3747dt = (C3747dt) obj5;
                    BrowserActivity.n((BrowserActivity) obj8, R.string.toolsui_browser_desktop_site, c6986pz0B, c3747dt != null && c3747dt.a(), new C3213bt(browserActivity, interfaceC6123mk2, 2), c7639sQ2, 32768, 0);
                    c7639sQ2.b0(-1673804441);
                    if (((C1668Qa2) obj4) == null) {
                        BrowserActivity.n((BrowserActivity) obj8, R.string.toolsui_browser_share, AbstractC6726p03.o0(), false, new C3213bt(browserActivity, interfaceC6123mk2, 3), c7639sQ2, 32768, 4);
                        BrowserActivity.n((BrowserActivity) obj8, R.string.toolsui_browser_copy, AbstractC6726p03.z(), false, new C3213bt(browserActivity, interfaceC6123mk2, 4), c7639sQ2, 32768, 4);
                    }
                    c7639sQ2.r(false);
                    BrowserActivity.n((BrowserActivity) obj8, R.string.toolsui_browser_open_chrome, AbstractC6726p03.a0(), false, new C3213bt(browserActivity, interfaceC6123mk2, 5), c7639sQ2, 32768, 4);
                    BrowserActivity.n((BrowserActivity) obj8, R.string.toolsui_browser_downloads, AbstractC6726p03.C(), false, new C3213bt(browserActivity, interfaceC6123mk2, 6), c7639sQ2, 32768, 4);
                    C6986pz0 c6986pz0N0 = AbstractC6726p03.n0();
                    c7639sQ2.b0(-1673783040);
                    Object objQ2 = c7639sQ2.Q();
                    if (objQ2 == c6536oI) {
                        objQ2 = new C6643oh(interfaceC6123mk2, (InterfaceC6123mk1) obj7, 3);
                        c7639sQ2.l0(objQ2);
                    }
                    c7639sQ2.r(false);
                    BrowserActivity.n((BrowserActivity) obj8, R.string.toolsui_browser_settings, c6986pz0N0, false, (InterfaceC0035Ai0) objQ2, c7639sQ2, 35840, 4);
                    BrowserActivity.n((BrowserActivity) obj8, R.string.toolsui_browser_close, AbstractC6726p03.v(), false, new C3213bt(browserActivity, interfaceC6123mk2, 7), c7639sQ2, 32768, 4);
                }
                return ug2;
            case 2:
                NM nm2 = (NM) obj;
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if ((iIntValue2 & 14) == 0) {
                    iIntValue2 |= c7639sQ3.g(nm2) ? 4 : 2;
                }
                if ((iIntValue2 & 91) == 18 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C8322uy1 c8322uy1 = (C8322uy1) obj7;
                    int iH = c8322uy1.h();
                    InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) obj8;
                    if (iH == 0) {
                        c7639sQ3.b0(-665307331);
                        PE pe = (PE) interfaceC2232Vl2.getValue();
                        c7639sQ3.b0(-665305739);
                        boolean zG = c7639sQ3.g(interfaceC2232Vl2) | c7639sQ3.g(c8322uy1);
                        Object objQ3 = c7639sQ3.Q();
                        if (zG || objQ3 == c6536oI) {
                            objQ3 = new C4595h3((InterfaceC6123mk1) interfaceC2232Vl2, c8322uy1, (InterfaceC6123mk1) obj6, 11);
                            c7639sQ3.l0(objQ3);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ3;
                        c7639sQ3.r(false);
                        c7639sQ3.b0(-665302528);
                        boolean zG2 = c7639sQ3.g(c8322uy1);
                        Object objQ4 = c7639sQ3.Q();
                        if (zG2 || objQ4 == c6536oI) {
                            objQ4 = new C8250uh(6, c8322uy1);
                            c7639sQ3.l0(objQ4);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ4;
                        c7639sQ3.r(false);
                        c7639sQ3.b0(-665300960);
                        boolean zG3 = c7639sQ3.g(c8322uy1);
                        Object objQ5 = c7639sQ3.Q();
                        if (zG3 || objQ5 == c6536oI) {
                            objQ5 = new C8250uh(7, c8322uy1);
                            c7639sQ3.l0(objQ5);
                        }
                        c7639sQ3.r(false);
                        AbstractC5307jh3.p(pe, interfaceC0035Ai0, interfaceC0035Ai1, (InterfaceC0035Ai0) objQ5, c7639sQ3, 8);
                        c7639sQ3.r(false);
                    } else if (iH == 1) {
                        c7639sQ3.b0(-665298911);
                        PE pe2 = (PE) interfaceC2232Vl2.getValue();
                        c7639sQ3.b0(-665297984);
                        boolean zG4 = c7639sQ3.g(c8322uy1);
                        Object objQ6 = c7639sQ3.Q();
                        if (zG4 || objQ6 == c6536oI) {
                            objQ6 = new C8250uh(8, c8322uy1);
                            c7639sQ3.l0(objQ6);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) objQ6;
                        c7639sQ3.r(false);
                        c7639sQ3.b0(-665296928);
                        boolean zG5 = c7639sQ3.g(c8322uy1);
                        Object objQ7 = c7639sQ3.Q();
                        if (zG5 || objQ7 == c6536oI) {
                            objQ7 = new C8250uh(9, c8322uy1);
                            c7639sQ3.l0(objQ7);
                        }
                        c7639sQ3.r(false);
                        AbstractC5307jh3.u(nm2, pe2, (String) obj5, (String) obj4, interfaceC0035Ai2, (InterfaceC0035Ai0) objQ7, c7639sQ3, (iIntValue2 & 14) | 64);
                        c7639sQ3.r(false);
                    } else if (iH != 2) {
                        c7639sQ3.b0(-665294346);
                        AbstractC5307jh3.s((PE) interfaceC2232Vl2.getValue(), c7639sQ3, 8);
                        c7639sQ3.r(false);
                    } else {
                        c7639sQ3.b0(-665295370);
                        AbstractC5307jh3.t((PE) interfaceC2232Vl2.getValue(), c7639sQ3, 8);
                        c7639sQ3.r(false);
                    }
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    float f = 6;
                    InterfaceC3170bi1 interfaceC3170bi1P = a.p(C2527Yh1.b, 16, f, 4, f);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ4, 48);
                    int i4 = c7639sQ4.P;
                    AB1 ab1N = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ4, interfaceC3170bi1P);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ4.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(c4643hD0);
                    } else {
                        c7639sQ4.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ4, mp, c3118bX1B);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ4, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ4, i4, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ4, mp4, interfaceC3170bi1C);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ4, 0);
                    int i5 = c7639sQ4.P;
                    AB1 ab1N2 = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ4, layoutWeightElement);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(c4643hD0);
                    } else {
                        c7639sQ4.o0();
                    }
                    Ve3.g(c7639sQ4, mp, mmA);
                    Ve3.g(c7639sQ4, mp2, ab1N2);
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ4, i5, mp3);
                    }
                    Ve3.g(c7639sQ4, mp4, interfaceC3170bi1C2);
                    File file = (File) obj5;
                    String name = file.getName();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(name, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ4, 0, 0, 65530);
                    String strJ = AbstractC5952m63.j(R.string.settings_safety_docs_file_meta, new Object[]{AbstractC3946ed0.i(file).toUpperCase(Locale.ROOT), String.valueOf(file.length() / ((long) 1024))}, c7639sQ4);
                    c4506gi.a();
                    DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ4, 0, 0, 65530);
                    c7639sQ4.r(true);
                    T00 t00 = (T00) obj4;
                    Context context = (Context) obj8;
                    Ze3.a(new C8637w8((Object) t00, (Object) file, context, (InterfaceC6123mk1) obj6, 11), null, false, null, null, AbstractC7363rO.a, c7639sQ4, 196608, 30);
                    Ze3.a(new C7263r10(context, t00, file, 1), null, false, null, null, AbstractC7363rO.b, c7639sQ4, 196608, 30);
                    Ze3.a(new D1(26, file, (InterfaceC6123mk1) obj7), null, false, null, null, AbstractC7363rO.c, c7639sQ4, 196608, 30);
                    c7639sQ4.r(true);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    V70 v70 = (V70) obj8;
                    AbstractC2904ai3.j(AbstractC3429cg3.a(), AbstractC5952m63.i(R.string.settings_safety_triggers_title, c7639sQ5), null, AbstractC5952m63.i(R.string.settings_safety_triggers_subtitle, c7639sQ5), 0L, null, false, "events.master", ZF2.m(-1419517634, c7639sQ5, new C8880x3((InterfaceC6123mk1) obj6, v70, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj5, 10)), c7639sQ5, 113246208, 116);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, AbstractC7156qc1.d));
                    AbstractC2904ai3.a(AbstractC5952m63.j(R.string.settings_safety_triggers_callout, new Object[]{AbstractC5952m63.i(AbstractC4083f73.b(D70.Z), c7639sQ5)}, c7639sQ5), null, null, c7639sQ5, 0, 6);
                    c7639sQ5.b0(1798712566);
                    for (C70 c70 : C70.T) {
                        C5954m70 c5954m70 = D70.o0;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj9 : c5954m70) {
                            if (((D70) obj9).Q == c70) {
                                arrayList.add(obj9);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, AbstractC7156qc1.d));
                            int iOrdinal = c70.ordinal();
                            if (iOrdinal == 0) {
                                c6986pz0G0 = AbstractC6726p03.g0();
                            } else if (iOrdinal == 1) {
                                c6986pz0G0 = AbstractC6086mc3.p();
                            } else if (iOrdinal == 2) {
                                c6986pz0G0 = AbstractC6726p03.Z();
                            } else {
                                if (iOrdinal != 3) {
                                    throw new C6288nN();
                                }
                                c6986pz0G0 = AbstractC6726p03.f();
                            }
                            C6986pz0 c6986pz1 = c6986pz0G0;
                            int iOrdinal2 = c70.ordinal();
                            if (iOrdinal2 == 0) {
                                i = R.string.settings_safety_triggers_group_power;
                            } else if (iOrdinal2 == 1) {
                                i = R.string.settings_safety_triggers_group_audio;
                            } else if (iOrdinal2 == 2) {
                                i = R.string.settings_safety_triggers_group_network;
                            } else {
                                if (iOrdinal2 != 3) {
                                    throw new C6288nN();
                                }
                                i = R.string.settings_safety_triggers_group_system;
                            }
                            AbstractC2904ai3.j(c6986pz1, AbstractC5952m63.i(i, c7639sQ5), null, null, 0L, null, false, "", ZF2.m(544698916, c7639sQ5, new C0858Ig(arrayList, (C3166bh2) obj4, v70, 8)), c7639sQ5, 113246208, 124);
                        }
                    }
                    c7639sQ5.r(false);
                    AbstractC4857i13.a(c7639sQ5, d.f(c2527Yh1, AbstractC7156qc1.e));
                }
                return ug2;
            case 5:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    AbstractC7956tb3.g(AbstractC5952m63.i(R.string.toolsui_ludo_players, c7639sQ6), null, 0L, c7639sQ6, 0);
                    List listI = AbstractC6820pM.i(2, 3, 4);
                    ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listI, 10));
                    Iterator it = listI.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new C7477ro0(String.valueOf(((Number) it.next()).intValue()), null));
                    }
                    C8322uy1 c8322uy2 = (C8322uy1) obj4;
                    AbstractC7956tb3.c(arrayList2, listI.indexOf(Integer.valueOf(c8322uy2.h())), new C6581oT0(listI, c8322uy2, 0), null, AbstractC0143Bj0.n, c7639sQ6, 24584, 8);
                    AbstractC7956tb3.g(AbstractC5952m63.i(R.string.toolsui_ludo_your_colour, c7639sQ6), null, 0L, c7639sQ6, 0);
                    c7639sQ6.b0(-749184490);
                    List<ZR0> list = (List) obj8;
                    ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(list, 10));
                    for (ZR0 zr0 : list) {
                        arrayList3.add(new C7477ro0(AbstractC0762Hi.j(zr0, c7639sQ6), new C8427vM(AbstractC8452vS0.b(zr0))));
                    }
                    c7639sQ6.r(false);
                    ZR0 zr1 = (ZR0) obj7;
                    int iIndexOf = list.indexOf(zr1);
                    AbstractC7956tb3.c(arrayList3, iIndexOf < 0 ? 0 : iIndexOf, new C7851tC(list, (InterfaceC6123mk1) obj6, 3), null, null, c7639sQ6, 8, 24);
                    AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_ludo_her_seats, new Object[]{String.valueOf(c8322uy2.h() - 1)}, c7639sQ6), null, false, false, null, null, c7639sQ6, 0, 62);
                    String strI = AbstractC5952m63.i(R.string.toolsui_ludo_start, c7639sQ6);
                    c7639sQ6.b0(-749173322);
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) obj5;
                    boolean zG6 = c7639sQ6.g(interfaceC0555Fi0) | c7639sQ6.g(c8322uy2) | c7639sQ6.g(zr1);
                    Object objQ8 = c7639sQ6.Q();
                    if (zG6 || objQ8 == c6536oI) {
                        objQ8 = new C4595h3((S8) interfaceC0555Fi0, zr1, c8322uy2, 27);
                        c7639sQ6.l0(objQ8);
                    }
                    c7639sQ6.r(false);
                    AbstractC7956tb3.q(strI, (InterfaceC0035Ai0) objQ8, null, null, false, c7639sQ6, 0, 28);
                }
                return ug2;
            case 6:
                C7639sQ c7639sQ7 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    C8322uy1 c8322uy3 = (C8322uy1) obj8;
                    InterfaceC2232Vl2 interfaceC2232Vl3 = (InterfaceC2232Vl2) obj4;
                    if (c8322uy3.h() == 0) {
                        c7639sQ7.b0(-345323483);
                        C3632dS0 c3632dS0 = (C3632dS0) interfaceC2232Vl3.getValue();
                        c7639sQ7.b0(-345322309);
                        boolean zG7 = c7639sQ7.g(c8322uy3);
                        Object objQ9 = c7639sQ7.Q();
                        if (zG7 || objQ9 == c6536oI) {
                            objQ9 = new C8250uh(i2, c8322uy3);
                            c7639sQ7.l0(objQ9);
                        }
                        c7639sQ7.r(false);
                        AbstractC0762Hi.d(c3632dS0, (InterfaceC0035Ai0) objQ9, new S8(20, (C3639dU) ((WU) obj5), c8322uy3), c7639sQ7, 8);
                        c7639sQ7.r(false);
                    } else {
                        c7639sQ7.b0(-345317861);
                        C3632dS0 c3632dS1 = (C3632dS0) interfaceC2232Vl3.getValue();
                        c7639sQ7.b0(-345316901);
                        boolean zG8 = c7639sQ7.g(c8322uy3);
                        Object objQ10 = c7639sQ7.Q();
                        if (zG8 || objQ10 == c6536oI) {
                            objQ10 = new C8250uh(17, c8322uy3);
                            c7639sQ7.l0(objQ10);
                        }
                        c7639sQ7.r(false);
                        AbstractC0762Hi.e(c3632dS1, (String) obj6, (String) obj7, (InterfaceC0035Ai0) objQ10, c7639sQ7, 8);
                        c7639sQ7.r(false);
                    }
                }
                return ug2;
            case 7:
                ((Number) obj3).intValue();
                AbstractC9264yU0.n(((C5771lR2) obj8).a, (C0029Ag2) obj6, (C3644dV0) obj7, (InterfaceC0035Ai0) obj5, (C7081qK0) ((InterfaceC0139Bi0) obj4), (C7639sQ) obj2, 576);
                return ug2;
            case 8:
                return c(obj, obj2, obj3);
            case 9:
                ((InterfaceC6123mk1) obj6).setValue(Boolean.FALSE);
                AbstractC5030if3.f((WU) obj5, null, 0, new C6411np1((Map) obj, (EH0) obj8, (C5625ku) obj7, (String) obj2, (C5911ly1) obj4, (String) obj3, null), 3);
                return ug2;
            case 10:
                return e(obj, obj2, obj3);
            case 11:
                return f(obj, obj2, obj3);
            case 12:
                return h(obj, obj2, obj3);
            default:
                C7639sQ c7639sQ8 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj6;
                    C9261yT1 c9261yT1 = (C9261yT1) obj8;
                    AbstractC2904ai3.j(AbstractC6726p03.L(), AbstractC5952m63.i(R.string.settings_safety_wagroups_groups_title, c7639sQ8), null, AbstractC5952m63.i(R.string.settings_safety_wagroups_groups_subtitle, c7639sQ8), 0L, null, false, "wagroups.groups", ZF2.m(526184994, c7639sQ8, new RT2(interfaceC6123mk3, c9261yT1, (InterfaceC6123mk1) obj7)), c7639sQ8, 113246208, 116);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    float f2 = 16;
                    AbstractC4857i13.a(c7639sQ8, d.f(c2527Yh2, f2));
                    C6986pz0 c6986pz2 = AbstractC7956tb3.a;
                    if (c6986pz2 != null) {
                        c6986pz0 = c6986pz2;
                    } else {
                        C6450nz0 c6450nz1 = new C6450nz0("AutoMirrored.Rounded.Assignment", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        int i6 = ZJ2.a;
                        C0453Ei2 c0453Ei3 = new C0453Ei2(C8427vM.b);
                        C0724Gy1 c0724Gy1 = new C0724Gy1();
                        c0724Gy1.i(19.0f, 3.0f);
                        c0724Gy1.f(-4.18f);
                        c0724Gy1.c(14.4f, 1.84f, 13.3f, 1.0f, 12.0f, 1.0f);
                        c0724Gy1.k(-2.4f, 0.84f, -2.82f, 2.0f);
                        c0724Gy1.g(5.0f, 3.0f);
                        c0724Gy1.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        c0724Gy1.m(14.0f);
                        c0724Gy1.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        c0724Gy1.f(14.0f);
                        c0724Gy1.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        c0724Gy1.g(21.0f, 5.0f);
                        c0724Gy1.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        c0724Gy1.b();
                        c0724Gy1.i(12.0f, 3.0f);
                        c0724Gy1.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        c0724Gy1.k(-0.45f, 1.0f, -1.0f, 1.0f);
                        c0724Gy1.k(-1.0f, -0.45f, -1.0f, -1.0f);
                        c0724Gy1.k(0.45f, -1.0f, 1.0f, -1.0f);
                        AbstractC7896tN0.k(c0724Gy1, 13.0f, 17.0f, 8.0f, 17.0f);
                        c0724Gy1.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        c0724Gy1.k(0.45f, -1.0f, 1.0f, -1.0f);
                        c0724Gy1.f(5.0f);
                        c0724Gy1.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        c0724Gy1.k(-0.45f, 1.0f, -1.0f, 1.0f);
                        AbstractC7896tN0.k(c0724Gy1, 16.0f, 13.0f, 8.0f, 13.0f);
                        c0724Gy1.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        c0724Gy1.k(0.45f, -1.0f, 1.0f, -1.0f);
                        c0724Gy1.f(8.0f);
                        c0724Gy1.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        c0724Gy1.k(-0.45f, 1.0f, -1.0f, 1.0f);
                        AbstractC7896tN0.k(c0724Gy1, 16.0f, 9.0f, 8.0f, 9.0f);
                        c0724Gy1.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        c0724Gy1.k(0.45f, -1.0f, 1.0f, -1.0f);
                        c0724Gy1.f(8.0f);
                        c0724Gy1.d(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        c0724Gy1.k(-0.45f, 1.0f, -1.0f, 1.0f);
                        c0724Gy1.b();
                        C6450nz0.a(c6450nz1, c0724Gy1.O, "", c0453Ei3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                        C6986pz0 c6986pz0B2 = c6450nz1.b();
                        AbstractC7956tb3.a = c6986pz0B2;
                        c6986pz0 = c6986pz0B2;
                    }
                    InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj5;
                    InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj4;
                    AbstractC2904ai3.j(c6986pz0, AbstractC5952m63.i(R.string.settings_safety_wagroups_formats_title, c7639sQ8), null, AbstractC5952m63.j(R.string.settings_safety_wagroups_formats_count, new Object[]{String.valueOf(((List) interfaceC6123mk4.getValue()).size()), "20"}, c7639sQ8), 0L, null, false, "wagroups.formats", ZF2.m(707586265, c7639sQ8, new C8880x3(interfaceC6123mk4, interfaceC6123mk5, c9261yT1, interfaceC6123mk3, 27)), c7639sQ8, 113246208, 116);
                    C9529zT1 c9529zT1 = (C9529zT1) interfaceC6123mk5.getValue();
                    c7639sQ8.b0(-1162903979);
                    if (c9529zT1 != null) {
                        List list2 = (List) AbstractC6494o8.s(c2527Yh2, f2, c7639sQ8, interfaceC6123mk3);
                        c7639sQ8.b0(245167675);
                        Object objQ11 = c7639sQ8.Q();
                        if (objQ11 == c6536oI) {
                            objQ11 = new C5372jx2(interfaceC6123mk5, 14);
                            c7639sQ8.l0(objQ11);
                        }
                        c7639sQ8.r(false);
                        AbstractC7981tg3.c(c9529zT1, list2, (InterfaceC0035Ai0) objQ11, new C5670l4((Object) c9261yT1, (Object) interfaceC6123mk4, (Object) interfaceC6123mk3, (Object) interfaceC6123mk5, 28), c7639sQ8, 456);
                    }
                    c7639sQ8.r(false);
                    AbstractC4857i13.a(c7639sQ8, d.f(c2527Yh2, 24));
                }
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3261c4(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, S72 s72) {
        super(3);
        this.P = 11;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.T = c3639dU;
        this.S = interfaceC6123mk3;
        this.U = s72;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3261c4(WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, InterfaceC6123mk1 interfaceC6123mk1) {
        super(3);
        this.P = 8;
        this.T = wu;
        this.S = str;
        this.Q = c3454cm1;
        this.R = c5398k30;
        this.U = interfaceC6123mk1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3261c4(InterfaceC6123mk1 interfaceC6123mk1, C2528Yh2 c2528Yh2, Context context, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.P = 12;
        this.Q = interfaceC6123mk1;
        this.T = c2528Yh2;
        this.S = context;
        this.R = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3261c4(InterfaceC6123mk1 interfaceC6123mk1, Object obj, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Object obj2, int i) {
        super(3);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.S = obj;
        this.R = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3261c4(C8322uy1 c8322uy1, String str, String str2, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU) {
        super(3);
        this.P = 6;
        this.S = c8322uy1;
        this.Q = str;
        this.R = str2;
        this.U = interfaceC6123mk1;
        this.T = c3639dU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3261c4(Context context, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, S72 s72, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.P = 0;
        this.S = context;
        this.Q = interfaceC6123mk1;
        this.T = c3639dU;
        this.U = s72;
        this.R = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3261c4(BrowserActivity browserActivity, C3747dt c3747dt, C1668Qa2 c1668Qa2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.P = 1;
        this.S = browserActivity;
        this.T = c3747dt;
        this.U = c1668Qa2;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3261c4(File file, T00 t00, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.P = 3;
        this.T = file;
        this.U = t00;
        this.S = context;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3261c4(Object obj, Object obj2, Serializable serializable, Object obj3, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(3);
        this.P = i;
        this.S = obj;
        this.R = obj2;
        this.T = serializable;
        this.U = obj3;
        this.Q = interfaceC6123mk1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3261c4(Object obj, Object obj2, Object obj3, InterfaceC0035Ai0 interfaceC0035Ai0, HH0 hh0, int i) {
        super(3);
        this.P = i;
        this.S = obj;
        this.Q = obj2;
        this.R = obj3;
        this.T = interfaceC0035Ai0;
        this.U = hh0;
    }
}
