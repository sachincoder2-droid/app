package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Ya0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2498Ya0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Enum S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2498Ya0(C0835Ia0 c0835Ia0, boolean z, EnumC6721p enumC6721p, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(3);
        this.R = c0835Ia0;
        this.Q = z;
        this.S = enumC6721p;
        this.T = c8322uy1;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = context;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:98:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:99:0x042f  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strH;
        boolean z;
        String strC;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C8322uy1 c8322uy1 = (C8322uy1) this.T;
                    int iH = c8322uy1.h();
                    C0835Ia0 c0835Ia0 = (C0835Ia0) this.R;
                    boolean z2 = iH >= 0 && c0835Ia0.a.getBoolean("app_lock_on", false);
                    String strI = AbstractC5952m63.i(R.string.settings_safety_flset_app_lock, c7639sQ);
                    boolean z3 = this.Q || z2;
                    String strI2 = AbstractC5952m63.i(R.string.settings_safety_flset_app_lock_sub, c7639sQ);
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.V;
                    InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.U;
                    AbstractC2904ai3.k(strI, z2, new C5670l4((Object) c0835Ia0, (Object) c8322uy1, interfaceC6123mk2, interfaceC6123mk1, 11), strI2, null, z3, "face_lock.app_lock", c7639sQ, 1572864, 16);
                    AbstractC2904ai3.f(null, c7639sQ, 0);
                    int size = c0835Ia0.a().size();
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    float f = 10;
                    InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.d(c2527Yh1, 1.0f), RW1.b(f));
                    c7639sQ.b0(801792252);
                    Object objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = new C7879tJ(interfaceC6123mk2, 21);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1O = a.o(androidx.compose.foundation.a.e(interfaceC3170bi1A, false, null, null, (InterfaceC0035Ai0) objQ, 7), 0.0f, 6, 1);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z4 = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z4) {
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
                    if (!z4) {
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
                    String strI3 = AbstractC5952m63.i(R.string.settings_safety_flset_choose_apps, c7639sQ);
                    ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strI3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    if (size == 0) {
                        strH = PU1.c(c7639sQ, 1164149313, R.string.settings_safety_flset_none_chosen, c7639sQ, false);
                    } else {
                        c7639sQ.b0(1164152153);
                        strH = AbstractC5952m63.h(R.plurals.settings_safety_flset_apps_locked, size, new Object[]{String.valueOf(size)}, c7639sQ);
                        c7639sQ.r(false);
                    }
                    ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
                    c7639sQ.r(true);
                    String strI4 = AbstractC5952m63.i(R.string.settings_safety_common_edit, c7639sQ);
                    ZA2 za2L = C6536oI.L();
                    c4506gi.a();
                    DA2.b(strI4, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2L, c7639sQ, 0, 0, 65530);
                    c7639sQ.r(true);
                    if (z2) {
                        EnumC6721p enumC6721p = EnumC6721p.O;
                        EnumC6721p enumC6721p2 = (EnumC6721p) this.S;
                        if (enumC6721p2 != enumC6721p && enumC6721p2 != EnumC6721p.P) {
                            c7639sQ.b0(-913368739);
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                            if (enumC6721p2 == EnumC6721p.Q) {
                                z = false;
                                strC = PU1.c(c7639sQ, 801824036, R.string.settings_safety_flset_a11y_stopped, c7639sQ, false);
                            } else {
                                z = false;
                                strC = PU1.c(c7639sQ, 801826752, R.string.settings_safety_flset_a11y_off, c7639sQ, false);
                            }
                            AbstractC2904ai3.a(strC, null, EnumC4567gx.Q, c7639sQ, 384, 2);
                            AbstractC6905pf3.c(new E0((Context) this.W, 22), null, false, null, null, null, null, null, null, AbstractC9239yO.a, c7639sQ, 805306368, 510);
                            c7639sQ.r(z);
                        } else if (z2) {
                            c7639sQ.b0(-912858665);
                            String strD = PU1.d(c2527Yh1, 8, c7639sQ, R.string.settings_safety_flset_a11y_note, c7639sQ);
                            ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                            c4506gi.a();
                            DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 0, 0, 65530);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(-912610727);
                            c7639sQ.r(false);
                        }
                    } else if (z2) {
                        c7639sQ.b0(-912858665);
                        String strD2 = PU1.d(c2527Yh1, 8, c7639sQ, R.string.settings_safety_flset_a11y_note, c7639sQ);
                        ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        c4506gi.a();
                        DA2.b(strD2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ, 0, 0, 65530);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-912610727);
                        c7639sQ.r(false);
                    }
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.V;
                    boolean z5 = this.Q;
                    Integer num = (Integer) this.R;
                    if (num != null) {
                        c7639sQ2.b0(-2010845520);
                        String strI5 = AbstractC5952m63.i(num.intValue(), c7639sQ2);
                        c7639sQ2.b0(-1588885167);
                        EnumC3746ds2 enumC3746ds2 = (EnumC3746ds2) this.S;
                        boolean zG = c7639sQ2.g(enumC3746ds2);
                        InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) this.T;
                        boolean zG2 = zG | c7639sQ2.g(interfaceC0035Ai1);
                        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.U;
                        boolean zG3 = zG2 | c7639sQ2.g(interfaceC0139Bi0);
                        Object objQ2 = c7639sQ2.Q();
                        if (zG3 || objQ2 == C6300nQ.a) {
                            objQ2 = new C0761Hh2(enumC3746ds2, (C0085Au2) interfaceC0035Ai1, (C2316Wg2) interfaceC0139Bi0, 5);
                            c7639sQ2.l0(objQ2);
                        }
                        c7639sQ2.r(false);
                        AbstractC9647zu2.c(strI5, (InterfaceC0035Ai0) objQ2, c7639sQ2, 0);
                        c7639sQ2.b0(-1588882477);
                        if (z5) {
                            AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_quick_share, c7639sQ2), interfaceC0035Ai0, c7639sQ2, 0);
                        }
                        c7639sQ2.r(false);
                        if (enumC3746ds2 != EnumC3746ds2.P && enumC3746ds2 != EnumC3746ds2.T) {
                            AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_retry, c7639sQ2), interfaceC0035Ai1, c7639sQ2, 0);
                        }
                        c7639sQ2.r(false);
                    } else if (z5) {
                        c7639sQ2.b0(-1588871556);
                        AbstractC9647zu2.c(AbstractC5952m63.i(R.string.system_tapsend_quick_share, c7639sQ2), interfaceC0035Ai0, c7639sQ2, 0);
                        c7639sQ2.r(false);
                    } else {
                        c7639sQ2.b0(-1588868493);
                        c7639sQ2.r(false);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) this.W;
                    if (num != null || z5) {
                        c7639sQ2.b0(-1588863693);
                        AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_close, c7639sQ2), interfaceC0035Ai2, c7639sQ2, 0);
                        c7639sQ2.r(false);
                    } else {
                        c7639sQ2.b0(-1588866255);
                        AbstractC9647zu2.c(AbstractC5952m63.i(R.string.system_tapsend_close, c7639sQ2), interfaceC0035Ai2, c7639sQ2, 0);
                        c7639sQ2.r(false);
                    }
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2498Ya0(Integer num, EnumC3746ds2 enumC3746ds2, C0085Au2 c0085Au2, C2316Wg2 c2316Wg2, boolean z, C0085Au2 c0085Au3, C0085Au2 c0085Au4) {
        super(3);
        this.R = num;
        this.S = enumC3746ds2;
        this.T = c0085Au2;
        this.U = c2316Wg2;
        this.Q = z;
        this.V = c0085Au3;
        this.W = c0085Au4;
    }
}
