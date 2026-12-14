package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ko0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1099Ko0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 2;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1099Ko0(WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.S = wu;
        this.Q = str;
        this.T = c3454cm1;
        this.U = c5398k30;
        this.R = z;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0664  */
    /* JADX WARN: Code duplicated, block: B:102:0x0666  */
    /* JADX WARN: Code duplicated, block: B:105:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:108:0x071b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0722  */
    /* JADX WARN: Code duplicated, block: B:112:0x072a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0746  */
    /* JADX WARN: Code duplicated, block: B:123:0x081f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0412  */
    /* JADX WARN: Code duplicated, block: B:72:0x0414  */
    /* JADX WARN: Code duplicated, block: B:93:0x046b  */
    /* JADX WARN: Code duplicated, block: B:96:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:98:0x05d0  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        MP mp;
        boolean z3;
        boolean z4;
        WU wu;
        C5398k30 c5398k30;
        boolean z5;
        boolean z6;
        C4506gi c4506gi;
        C3118bX1 c3118bX1B;
        int i;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        boolean z7;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(8), C8289uq0.Z, c7639sQ, 54);
                    int i2 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z8 = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z8) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    MP mp2 = C4962iQ.f;
                    Ve3.g(c7639sQ, mp2, c3118bX1B2);
                    MP mp3 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp3, ab1N2);
                    MP mp4 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
                    }
                    MP mp5 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA = KM.a(AbstractC8255ui.g(2), C8289uq0.a0, c7639sQ, 6);
                    int i3 = c7639sQ.P;
                    AB1 ab1N3 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                    if (!z8) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp2, mmA);
                    Ve3.g(c7639sQ, mp3, ab1N3);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp4);
                    }
                    Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_gz_rm_title, c7639sQ), AbstractC5673l42.b(c2527Yh1, false, C3461co0.c0), C0247Cj0.n, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.h, c7639sQ, 0, 1572864, 65528);
                    String strI = AbstractC5952m63.i(R.string.toolsui_gz_rm_sub, c7639sQ);
                    ZA2 za2 = AbstractC0143Bj0.J;
                    long j = C0247Cj0.j;
                    DA2.b(strI, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 1572864, 65530);
                    c7639sQ.r(true);
                    c7639sQ.b0(194337438);
                    String str = (String) this.U;
                    if (str != null) {
                        z = false;
                        AbstractC8492vb3.h(str, null, c7639sQ, 0);
                    } else {
                        z = false;
                    }
                    c7639sQ.r(z);
                    c7639sQ.r(true);
                    AbstractC8492vb3.e((ArrayList) ((List) this.S), this.Q, (InterfaceC0139Bi0) this.W, null, c7639sQ, 8);
                    float f = 12;
                    float f2 = 6;
                    Bb3.e((InterfaceC0035Ai0) this.X, AbstractC4532go0.a, d.h(d.d(c2527Yh1, 1.0f), AbstractC0039Aj0.H, 0.0f, 2), this.R, false, null, null, new C2175Ux1(f, f2, f, f2), ZF2.m(-295595031, c7639sQ, new C0995Jo0((String) this.V, 0, this.R)), c7639sQ, 113246640, 112);
                    String str2 = (String) this.T;
                    if (str2 != null && !AbstractC8011tn2.o(str2)) {
                        DA2.b((String) this.T, d.d(c2527Yh1, 1.0f), j, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC0143Bj0.O, c7639sQ, 48, 1572864, 65016);
                    }
                }
                return UG2.a;
            case 1:
                NM nm = (NM) obj;
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ2.g(nm) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    AbstractC8331v01.b(0, c7639sQ2);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    float f3 = AbstractC7156qc1.b;
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f3));
                    WU wu2 = (WU) this.S;
                    String str3 = this.Q;
                    C3454cm1 c3454cm1 = (C3454cm1) this.T;
                    C5398k30 c5398k31 = (C5398k30) this.U;
                    C5533kZ0 c5533kZ0 = new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 2);
                    float f4 = AbstractC7156qc1.d;
                    AbstractC5693l82.c(c5533kZ0, a.n(c2527Yh2, f4, f3), c7639sQ2, 48, 0);
                    InterfaceC3170bi1 interfaceC3170bi1D2 = AbstractC9058xh3.d(nm.a(c2527Yh2, true), AbstractC9058xh3.c(0, c7639sQ2, 0, 1));
                    MM mmA2 = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i4 = c7639sQ2.P;
                    AB1 ab1N4 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1D2);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    boolean z9 = c7639sQ2.a instanceof InterfaceC5041ii;
                    if (!z9) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    MP mp6 = C4962iQ.f;
                    Ve3.g(c7639sQ2, mp6, mmA2);
                    MP mp7 = C4962iQ.e;
                    Ve3.g(c7639sQ2, mp7, ab1N4);
                    MP mp8 = C4962iQ.g;
                    if (c7639sQ2.O) {
                        z2 = z9;
                    } else {
                        z2 = z9;
                        if (!AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i4))) {
                        }
                        mp = C4962iQ.d;
                        Ve3.g(c7639sQ2, mp, interfaceC3170bi1C4);
                        AbstractC8331v01.d(0, c7639sQ2, AbstractC5952m63.i(R.string.shell_common_home, c7639sQ2));
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_common_home, c7639sQ2), AbstractC9301yc3.g(), str3.equals("home"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 11), c7639sQ2, 0, 24);
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_maya_home, c7639sQ2), AbstractC9301yc3.g(), str3.equals("maya_home"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 12), c7639sQ2, 0, 24);
                        AbstractC8331v01.d(0, c7639sQ2, AbstractC5952m63.i(R.string.shell_app_drawer_productivity, c7639sQ2));
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_markets, c7639sQ2), AbstractC6726p03.U(), str3.equals("markets"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 13), c7639sQ2, 0, 24);
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_marketing, c7639sQ2), AbstractC6726p03.T(), str3.equals("marketing"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 14), c7639sQ2, 0, 24);
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_documents, c7639sQ2), Z03.c(), str3.equals("documents"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 15), c7639sQ2, 0, 24);
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.toolsui_images_menu, c7639sQ2), AbstractC6726p03.K(), str3.equals("my_pictures"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 16), c7639sQ2, 0, 24);
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_coding, c7639sQ2), AbstractC6726p03.w(), str3.equals("code_projects"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 17), c7639sQ2, 0, 24);
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.toolsui_term_title, c7639sQ2), AbstractC6726p03.x0(), str3.equals("terminal"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 18), c7639sQ2, 0, 24);
                        if (Nh3.i(c7639sQ2) != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        String strI2 = AbstractC5952m63.i(R.string.toolsui_games_title, c7639sQ2);
                        C6986pz0 c6986pz0O = AbstractC6726p03.o();
                        if (!str3.equals("games") || str3.equals("chess") || str3.equals("ludo") || str3.equals("carrom") || str3.equals("play_friends") || str3.equals("play_room") || str3.equals("play_chat/{peer}") || str3.equals("snakes") || str3.equals("play_match/{game}")) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        AbstractC8331v01.c(strI2, c6986pz0O, z4, z3, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 19), c7639sQ2, 0, 16);
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.toolsui_browser_menu, c7639sQ2), AbstractC6726p03.S(), false, false, 0L, new TW0((Object) wu2, (Context) c7639sQ2.l(AndroidCompositionLocals_androidKt.b), (Object) c5398k31, 2), c7639sQ2, 384, 24);
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.a11y_menu, c7639sQ2), AbstractC6726p03.d(), str3.equals("settings_accessibility"), ((Boolean) ((InterfaceC6123mk1) this.V).getValue()).booleanValue(), 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 3), c7639sQ2, 0, 16);
                        AbstractC8331v01.d(0, c7639sQ2, AbstractC5952m63.i(R.string.shell_app_drawer_system, c7639sQ2));
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_common_settings, c7639sQ2), AbstractC6726p03.n0(), str3.equals("settings"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 4), c7639sQ2, 0, 24);
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_maya_rules, c7639sQ2), AbstractC6726p03.l0(), str3.equals("maya_rules"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 5), c7639sQ2, 0, 24);
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_pc_phone, c7639sQ2), AbstractC6726p03.c0(), str3.equals("pc_hub"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 6), c7639sQ2, 0, 24);
                        c7639sQ2.b0(-1530672525);
                        if (this.R) {
                            c5398k30 = c5398k31;
                            wu = wu2;
                            AbstractC8331v01.c(AbstractC5952m63.i(R.string.settings_safety_applock_lock_now, c7639sQ2), AbstractC3707di3.d(), false, false, 0L, new C9016xZ0(wu2, c5398k31, 0), c7639sQ2, 384, 24);
                        } else {
                            wu = wu2;
                            c5398k30 = c5398k31;
                        }
                        c7639sQ2.r(false);
                        AbstractC8331v01.d(0, c7639sQ2, AbstractC5952m63.i(R.string.shell_app_drawer_other, c7639sQ2));
                        z5 = false;
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_privacy, c7639sQ2), AbstractC3707di3.d(), str3.equals("privacy"), false, 0L, new C5533kZ0(wu, str3, c3454cm1, c5398k30, 7), c7639sQ2, 0, 24);
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_about, c7639sQ2), AbstractC6726p03.c(), str3.equals("about"), false, 0L, new C5533kZ0(wu, str3, c3454cm1, c5398k30, 8), c7639sQ2, 0, 24);
                        String strI3 = AbstractC5952m63.i(R.string.shell_app_upgrade, c7639sQ2);
                        C6986pz0 c6986pz0B = K53.b();
                        boolean zEquals = str3.equals("license");
                        if (((C4665hI2) ((InterfaceC2232Vl2) this.W).getValue()) != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        c4506gi = C4506gi.a;
                        c4506gi.a();
                        AbstractC8331v01.c(strI3, c6986pz0B, zEquals, z6, C4506gi.c().m, new C5533kZ0(wu, str3, c3454cm1, c5398k30, 9), c7639sQ2, 0, 0);
                        String strI4 = AbstractC5952m63.i(R.string.shell_common_notifications, c7639sQ2);
                        C6986pz0 c6986pz0P = AbstractC6726p03.P();
                        boolean zEquals2 = str3.equals("notices");
                        if (((Number) ((InterfaceC6123mk1) ((InterfaceC2232Vl2) this.X)).getValue()).intValue() > 0) {
                            z5 = true;
                        }
                        AbstractC8331v01.c(strI4, c6986pz0P, zEquals2, z5, 0L, new C5533kZ0(wu, str3, c3454cm1, c5398k30, 10), c7639sQ2, 0, 16);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f4));
                        c7639sQ2.r(true);
                        c4506gi.a();
                        AbstractC5927m13.a(0.0f, 0, 3, C4506gi.c().j, c7639sQ2, null);
                        InterfaceC3170bi1 interfaceC3170bi1N = a.n(d.d(c2527Yh2, 1.0f), AbstractC7156qc1.e, f4);
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ2, 48);
                        i = c7639sQ2.P;
                        ab1N = c7639sQ2.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1N);
                        if (z2) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ2.f0();
                        if (c7639sQ2.O) {
                            c7639sQ2.m(c4643hD1);
                        } else {
                            c7639sQ2.o0();
                        }
                        Ve3.g(c7639sQ2, mp6, c3118bX1B);
                        Ve3.g(c7639sQ2, mp7, ab1N);
                        if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                            AbstractC6494o8.n(i, c7639sQ2, i, mp8);
                        }
                        Ve3.g(c7639sQ2, mp, interfaceC3170bi1C);
                        ZA2 za2R = C6536oI.R();
                        c4506gi.a();
                        DA2.b("v5.2.73", null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ2, 0, 0, 65530);
                        AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh2, f3));
                        ZA2 za2R2 = C6536oI.R();
                        c4506gi.a();
                        DA2.b("·", null, C4506gi.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R2, c7639sQ2, 6, 0, 65530);
                        AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh2, f3));
                        ZA2 za2R3 = C6536oI.R();
                        c4506gi.a();
                        DA2.b("The Hunter AI", null, C4506gi.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R3, c7639sQ2, 6, 0, 65530);
                        c7639sQ2.r(true);
                    }
                    AbstractC6494o8.n(i4, c7639sQ2, i4, mp8);
                    mp = C4962iQ.d;
                    Ve3.g(c7639sQ2, mp, interfaceC3170bi1C4);
                    AbstractC8331v01.d(0, c7639sQ2, AbstractC5952m63.i(R.string.shell_common_home, c7639sQ2));
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_common_home, c7639sQ2), AbstractC9301yc3.g(), str3.equals("home"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 11), c7639sQ2, 0, 24);
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_maya_home, c7639sQ2), AbstractC9301yc3.g(), str3.equals("maya_home"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 12), c7639sQ2, 0, 24);
                    AbstractC8331v01.d(0, c7639sQ2, AbstractC5952m63.i(R.string.shell_app_drawer_productivity, c7639sQ2));
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_markets, c7639sQ2), AbstractC6726p03.U(), str3.equals("markets"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 13), c7639sQ2, 0, 24);
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_marketing, c7639sQ2), AbstractC6726p03.T(), str3.equals("marketing"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 14), c7639sQ2, 0, 24);
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_documents, c7639sQ2), Z03.c(), str3.equals("documents"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 15), c7639sQ2, 0, 24);
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.toolsui_images_menu, c7639sQ2), AbstractC6726p03.K(), str3.equals("my_pictures"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 16), c7639sQ2, 0, 24);
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_coding, c7639sQ2), AbstractC6726p03.w(), str3.equals("code_projects"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 17), c7639sQ2, 0, 24);
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.toolsui_term_title, c7639sQ2), AbstractC6726p03.x0(), str3.equals("terminal"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 18), c7639sQ2, 0, 24);
                    if (Nh3.i(c7639sQ2) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    String strI5 = AbstractC5952m63.i(R.string.toolsui_games_title, c7639sQ2);
                    C6986pz0 c6986pz0O2 = AbstractC6726p03.o();
                    if (str3.equals("games")) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    AbstractC8331v01.c(strI5, c6986pz0O2, z4, z3, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 19), c7639sQ2, 0, 16);
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.toolsui_browser_menu, c7639sQ2), AbstractC6726p03.S(), false, false, 0L, new TW0((Object) wu2, (Context) c7639sQ2.l(AndroidCompositionLocals_androidKt.b), (Object) c5398k31, 2), c7639sQ2, 384, 24);
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.a11y_menu, c7639sQ2), AbstractC6726p03.d(), str3.equals("settings_accessibility"), ((Boolean) ((InterfaceC6123mk1) this.V).getValue()).booleanValue(), 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 3), c7639sQ2, 0, 16);
                    AbstractC8331v01.d(0, c7639sQ2, AbstractC5952m63.i(R.string.shell_app_drawer_system, c7639sQ2));
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_common_settings, c7639sQ2), AbstractC6726p03.n0(), str3.equals("settings"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 4), c7639sQ2, 0, 24);
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_maya_rules, c7639sQ2), AbstractC6726p03.l0(), str3.equals("maya_rules"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 5), c7639sQ2, 0, 24);
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_pc_phone, c7639sQ2), AbstractC6726p03.c0(), str3.equals("pc_hub"), false, 0L, new C5533kZ0(wu2, str3, c3454cm1, c5398k31, 6), c7639sQ2, 0, 24);
                    c7639sQ2.b0(-1530672525);
                    if (this.R) {
                        c5398k30 = c5398k31;
                        wu = wu2;
                        AbstractC8331v01.c(AbstractC5952m63.i(R.string.settings_safety_applock_lock_now, c7639sQ2), AbstractC3707di3.d(), false, false, 0L, new C9016xZ0(wu2, c5398k31, 0), c7639sQ2, 384, 24);
                    } else {
                        wu = wu2;
                        c5398k30 = c5398k31;
                    }
                    c7639sQ2.r(false);
                    AbstractC8331v01.d(0, c7639sQ2, AbstractC5952m63.i(R.string.shell_app_drawer_other, c7639sQ2));
                    z5 = false;
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_privacy, c7639sQ2), AbstractC3707di3.d(), str3.equals("privacy"), false, 0L, new C5533kZ0(wu, str3, c3454cm1, c5398k30, 7), c7639sQ2, 0, 24);
                    AbstractC8331v01.c(AbstractC5952m63.i(R.string.shell_app_about, c7639sQ2), AbstractC6726p03.c(), str3.equals("about"), false, 0L, new C5533kZ0(wu, str3, c3454cm1, c5398k30, 8), c7639sQ2, 0, 24);
                    String strI6 = AbstractC5952m63.i(R.string.shell_app_upgrade, c7639sQ2);
                    C6986pz0 c6986pz0B2 = K53.b();
                    boolean zEquals3 = str3.equals("license");
                    if (((C4665hI2) ((InterfaceC2232Vl2) this.W).getValue()) != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    c4506gi = C4506gi.a;
                    c4506gi.a();
                    AbstractC8331v01.c(strI6, c6986pz0B2, zEquals3, z6, C4506gi.c().m, new C5533kZ0(wu, str3, c3454cm1, c5398k30, 9), c7639sQ2, 0, 0);
                    String strI7 = AbstractC5952m63.i(R.string.shell_common_notifications, c7639sQ2);
                    C6986pz0 c6986pz0P2 = AbstractC6726p03.P();
                    boolean zEquals4 = str3.equals("notices");
                    if (((Number) ((InterfaceC6123mk1) ((InterfaceC2232Vl2) this.X)).getValue()).intValue() > 0) {
                        z5 = true;
                    }
                    AbstractC8331v01.c(strI7, c6986pz0P2, zEquals4, z5, 0L, new C5533kZ0(wu, str3, c3454cm1, c5398k30, 10), c7639sQ2, 0, 16);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, f4));
                    c7639sQ2.r(true);
                    c4506gi.a();
                    AbstractC5927m13.a(0.0f, 0, 3, C4506gi.c().j, c7639sQ2, null);
                    InterfaceC3170bi1 interfaceC3170bi1N2 = a.n(d.d(c2527Yh2, 1.0f), AbstractC7156qc1.e, f4);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ2, 48);
                    i = c7639sQ2.P;
                    ab1N = c7639sQ2.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1N2);
                    if (z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp6, c3118bX1B);
                    Ve3.g(c7639sQ2, mp7, ab1N);
                    if (c7639sQ2.O) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp8);
                    } else {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp8);
                    }
                    Ve3.g(c7639sQ2, mp, interfaceC3170bi1C);
                    ZA2 za2R4 = C6536oI.R();
                    c4506gi.a();
                    DA2.b("v5.2.73", null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R4, c7639sQ2, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh2, f3));
                    ZA2 za2R5 = C6536oI.R();
                    c4506gi.a();
                    DA2.b("·", null, C4506gi.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R5, c7639sQ2, 6, 0, 65530);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh2, f3));
                    ZA2 za2R6 = C6536oI.R();
                    c4506gi.a();
                    DA2.b("The Hunter AI", null, C4506gi.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R6, c7639sQ2, 6, 0, 65530);
                    c7639sQ2.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    AbstractC1718Qn0 abstractC1718Qn0 = (AbstractC1718Qn0) this.S;
                    if (abstractC1718Qn0 == null) {
                        c7639sQ3.b0(-387271316);
                        c7639sQ3.r(false);
                    } else {
                        boolean zEquals5 = abstractC1718Qn0.equals(C1614Pn0.a);
                        Context context = (Context) this.U;
                        C1199Ln0 c1199Ln0 = (C1199Ln0) this.T;
                        if (zEquals5) {
                            c7639sQ3.b0(1234435607);
                            AbstractC6905pf3.c(new SN2(context, c1199Ln0, 0), null, false, null, null, null, null, null, null, OP.a, c7639sQ3, 805306368, 510);
                            c7639sQ3.r(false);
                        } else if (abstractC1718Qn0 instanceof C1302Mn0) {
                            c7639sQ3.b0(1234444849);
                            c7639sQ3.b0(1234445335);
                            boolean zG = c7639sQ3.g(c1199Ln0);
                            Object objQ = c7639sQ3.Q();
                            if (zG || objQ == C6300nQ.a) {
                                objQ = new C8918xA2(c1199Ln0, 7);
                                c7639sQ3.l0(objQ);
                            }
                            c7639sQ3.r(false);
                            AbstractC6905pf3.c((InterfaceC0035Ai0) objQ, null, false, null, null, null, null, null, null, OP.b, c7639sQ3, 805306368, 510);
                            c7639sQ3.r(false);
                        } else if (abstractC1718Qn0 instanceof C1406Nn0) {
                            c7639sQ3.b0(1234453746);
                            AbstractC6905pf3.c(new SN2(context, c1199Ln0, 1), null, false, null, null, null, null, null, null, OP.c, c7639sQ3, 805306368, 510);
                            c7639sQ3.r(false);
                        } else {
                            boolean z10 = abstractC1718Qn0 instanceof C1510On0;
                            if (z10) {
                                c7639sQ3.b0(-386328637);
                                c7639sQ3.b0(1234464070);
                                if (this.R) {
                                    z7 = false;
                                } else {
                                    AbstractC6905pf3.c(new C6727p1((Context) this.U, (C1199Ln0) this.T, (CG2) this.V, this.Q, (InterfaceC6123mk1) this.W, (InterfaceC6123mk1) this.X), null, false, null, null, null, null, null, null, OP.d, c7639sQ3, 805306368, 510);
                                    z7 = false;
                                }
                                c7639sQ3.r(z7);
                                if (z10 && !((C1510On0) abstractC1718Qn0).b) {
                                    AbstractC6905pf3.c(new AS((Context) this.U, (C1199Ln0) this.T, this.R, (CG2) this.V, this.Q, (InterfaceC6123mk1) this.X), null, false, null, null, null, null, null, null, OP.e, c7639sQ3, 805306368, 510);
                                }
                                c7639sQ3.r(z7);
                            } else {
                                c7639sQ3.b0(-385127666);
                                c7639sQ3.r(false);
                            }
                        }
                    }
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1099Ko0(AbstractC1718Qn0 abstractC1718Qn0, C1199Ln0 c1199Ln0, boolean z, Context context, CG2 cg2, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.S = abstractC1718Qn0;
        this.T = c1199Ln0;
        this.R = z;
        this.U = context;
        this.V = cg2;
        this.Q = str;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1099Ko0(ArrayList arrayList, String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, String str2, String str3, String str4) {
        super(3);
        this.S = arrayList;
        this.Q = str;
        this.W = interfaceC0139Bi0;
        this.X = interfaceC0035Ai0;
        this.R = z;
        this.T = str2;
        this.U = str3;
        this.V = str4;
    }
}
