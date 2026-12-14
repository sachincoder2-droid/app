package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.compose.ui.viewinterop.a;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Map;

/* JADX INFO: renamed from: Rc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1777Rc extends HH0 implements InterfaceC0555Fi0 {
    public static final C1777Rc Q = new C1777Rc(2, 0);
    public static final C1777Rc R = new C1777Rc(2, 1);
    public static final C1777Rc S = new C1777Rc(2, 2);
    public static final C1777Rc T = new C1777Rc(2, 3);
    public static final C1777Rc U = new C1777Rc(2, 4);
    public static final C1777Rc V = new C1777Rc(2, 5);
    public static final C1777Rc W = new C1777Rc(2, 6);
    public static final C1777Rc X = new C1777Rc(2, 7);
    public static final C1777Rc Y = new C1777Rc(2, 8);
    public static final C1777Rc Z = new C1777Rc(2, 9);
    public static final C1777Rc a0 = new C1777Rc(2, 10);
    public static final C1777Rc b0 = new C1777Rc(2, 11);
    public static final C1777Rc c0 = new C1777Rc(2, 12);
    public static final C1777Rc d0 = new C1777Rc(2, 13);
    public static final C1777Rc e0 = new C1777Rc(2, 14);
    public static final C1777Rc f0 = new C1777Rc(2, 15);
    public static final C1777Rc g0 = new C1777Rc(2, 16);
    public static final C1777Rc h0 = new C1777Rc(2, 17);
    public static final C1777Rc i0 = new C1777Rc(2, 18);
    public static final C1777Rc j0 = new C1777Rc(2, 19);
    public static final C1777Rc k0 = new C1777Rc(2, 20);
    public static final C1777Rc l0 = new C1777Rc(2, 21);
    public static final C1777Rc m0 = new C1777Rc(2, 22);
    public static final C1777Rc n0 = new C1777Rc(2, 23);
    public static final C1777Rc o0 = new C1777Rc(2, 24);
    public static final C1777Rc p0 = new C1777Rc(2, 25);
    public static final C1777Rc q0 = new C1777Rc(2, 26);
    public static final C1777Rc r0 = new C1777Rc(2, 27);
    public static final C1777Rc s0 = new C1777Rc(2, 28);
    public static final C1777Rc t0 = new C1777Rc(2, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1777Rc(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                a.c((HI0) obj).setUpdateBlock((InterfaceC0139Bi0) obj2);
                return ug2;
            case 1:
                a.c((HI0) obj).setReleaseBlock((InterfaceC0139Bi0) obj2);
                return ug2;
            case 2:
                a.c((HI0) obj).setModifier((InterfaceC3170bi1) obj2);
                return ug2;
            case 3:
                a.c((HI0) obj).setDensity((GY) obj2);
                return ug2;
            case 4:
                a.c((HI0) obj).setLifecycleOwner((InterfaceC6289nN0) obj2);
                return ug2;
            case 5:
                a.c((HI0) obj).setSavedStateRegistryOwner((YX1) obj2);
                return ug2;
            case 6:
                OL2 ol2C = a.c((HI0) obj);
                int iOrdinal = ((EnumC8144uI0) obj2).ordinal();
                if (iOrdinal == 0) {
                    i = 0;
                } else {
                    if (iOrdinal != 1) {
                        throw new C6288nN();
                    }
                    i = 1;
                }
                ol2C.setLayoutDirection(i);
                return ug2;
            case 7:
                long j = ((C3568dC0) obj).a;
                long j2 = ((C3568dC0) obj2).a;
                Map map = AbstractC8430vM2.a;
                return Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1);
            case 8:
                Z60 z60 = (Z60) obj2;
                return Boolean.valueOf(((Z60) obj) == z60 && z60 == Z60.Q);
            case 9:
                return Integer.valueOf(Math.round((1 + (((EnumC8144uI0) obj2) != EnumC8144uI0.O ? (-1.0f) * (-1) : -1.0f)) * (((Number) obj).intValue() / 2.0f)));
            case 10:
                String str = (String) obj;
                NU nu = (NU) obj2;
                if (str.length() == 0) {
                    return nu.toString();
                }
                return str + ", " + nu;
            case 11:
                String str2 = (String) obj;
                InterfaceC2631Zh1 interfaceC2631Zh1 = (InterfaceC2631Zh1) obj2;
                if (str2.length() == 0) {
                    return interfaceC2631Zh1.toString();
                }
                return str2 + ", " + interfaceC2631Zh1;
            case 12:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_adult_birth_year_hint, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                return ug2;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_adult_rated_title, c7639sQ2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ2, 0, 0, 131070);
                }
                return ug2;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(d.h(c2527Yh1, 0.0f, 440, 1), AbstractC9058xh3.c(0, c7639sQ3, 0, 1));
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ3, 0);
                    int i2 = c7639sQ3.P;
                    AB1 ab1N = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(c4643hD0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ3, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ3, i2, mp);
                    }
                    Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C);
                    String strI = AbstractC5952m63.i(R.string.settings_core_adult_rated_intro, c7639sQ3);
                    ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ3, 0, 0, 65530);
                    float f = 14;
                    String strH = AbstractC7896tN0.h(c2527Yh1, f, c7639sQ3, R.string.settings_core_adult_what_changes, c7639sQ3);
                    ZA2 za2B1 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ3, 0, 0, 65530);
                    float f2 = 6;
                    G83.g(0, c7639sQ3, AbstractC7896tN0.h(c2527Yh1, f2, c7639sQ3, R.string.settings_core_adult_changes_open, c7639sQ3));
                    G83.g(0, c7639sQ3, AbstractC5952m63.i(R.string.settings_core_adult_changes_swear, c7639sQ3));
                    G83.g(0, c7639sQ3, AbstractC5952m63.i(R.string.settings_core_adult_changes_no_lecture, c7639sQ3));
                    String strH2 = AbstractC7896tN0.h(c2527Yh1, f, c7639sQ3, R.string.settings_core_adult_what_stays, c7639sQ3);
                    ZA2 za2B2 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    c4506gi.a();
                    DA2.b(strH2, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ3, 0, 0, 65530);
                    G83.g(0, c7639sQ3, AbstractC7896tN0.h(c2527Yh1, f2, c7639sQ3, R.string.settings_core_adult_stays_never_starts, c7639sQ3));
                    G83.g(0, c7639sQ3, AbstractC5952m63.i(R.string.settings_core_adult_stays_normal_phrase, c7639sQ3));
                    G83.g(0, c7639sQ3, AbstractC5952m63.j(R.string.settings_core_adult_stays_minors, new Object[]{"18"}, c7639sQ3));
                    G83.g(0, c7639sQ3, AbstractC5952m63.i(R.string.settings_core_adult_stays_no_pretend, c7639sQ3));
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, f));
                    AbstractC2904ai3.a(AbstractC5952m63.i(R.string.settings_core_adult_speaker_warning, c7639sQ3), null, EnumC4567gx.P, c7639sQ3, 384, 2);
                    c7639sQ3.r(true);
                }
                return ug2;
            case TYPE_SFIXED32_VALUE:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_adult_confirm_title, c7639sQ4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                return ug2;
            case 16:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_adult_blocked_title, c7639sQ5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                return ug2;
            case TYPE_SINT32_VALUE:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_adult_terms_title, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ6, 0, 0, 131070);
                }
                return ug2;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ7 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ7.F()) {
                    c7639sQ7.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_adult_age_title, c7639sQ7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ7, 0, 0, 131070);
                }
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7639sQ c7639sQ8 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ8.F()) {
                    c7639sQ8.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_core_adult_birth_year, c7639sQ8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ8, 0, 0, 131070);
                }
                return ug2;
            case 20:
                C7639sQ c7639sQ9 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ9.F()) {
                    c7639sQ9.V();
                } else {
                    DA2.b("com.google.android.keep, com.termux…", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ9, 6, 0, 131070);
                }
                return ug2;
            case 21:
                C7639sQ c7639sQ10 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ10.F()) {
                    c7639sQ10.V();
                }
                return ug2;
            case 22:
                C7639sQ c7639sQ11 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ11.F()) {
                    c7639sQ11.V();
                }
                return ug2;
            case 23:
                C7639sQ c7639sQ12 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ12.F()) {
                    c7639sQ12.V();
                } else {
                    DA2.b("Understand what they wrote and answer it properly, using what you know about me. Keep it short, warm and natural, in the language they wrote in. If it needs my decision, or you are not sure, say I will reply myself soon.", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ12, 6, 0, 131070);
                }
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ13 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ13.F()) {
                    c7639sQ13.V();
                } else {
                    DA2.b("Abhi busy hoon, thodi der me reply karta hoon.", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ13, 6, 0, 131070);
                }
                return ug2;
            case 25:
                C7639sQ c7639sQ14 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ14.F()) {
                    c7639sQ14.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_autoreply_allow_hint, c7639sQ14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ14, 0, 0, 131070);
                }
                return ug2;
            case 26:
                C7639sQ c7639sQ15 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ15.F()) {
                    c7639sQ15.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_autoreply_block_hint, c7639sQ15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ15, 0, 0, 131070);
                }
                return ug2;
            case 27:
                C7639sQ c7639sQ16 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ16.F()) {
                    c7639sQ16.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_autoreply_confirm_title, c7639sQ16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ16, 0, 0, 131070);
                }
                return ug2;
            case 28:
                C7639sQ c7639sQ17 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ17.F()) {
                    c7639sQ17.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_autoreply_confirm_body, c7639sQ17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ17, 0, 0, 131070);
                }
                return ug2;
            default:
                C7639sQ c7639sQ18 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ18.F()) {
                    c7639sQ18.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_home_box_pw, c7639sQ18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ18, 0, 0, 131070);
                }
                return ug2;
        }
    }
}
