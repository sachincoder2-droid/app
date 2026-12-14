package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: To0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2034To0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2034To0(String str, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z) {
        super(2);
        this.R = str;
        this.S = interfaceC0035Ai0;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        String strG;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String str = (String) this.R;
                    if (str != null && (interfaceC0035Ai0 = (InterfaceC0035Ai0) this.S) != null) {
                        AbstractC6905pf3.c(interfaceC0035Ai0, null, false, null, null, null, null, null, null, ZF2.m(15237603, c7639sQ, new C0995Jo0(str, 1, this.Q)), c7639sQ, 805306368, 510);
                    }
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
                    int i = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ2, mp, c3118bX1B);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ2, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, layoutWeightElement);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp, mmA);
                    Ve3.g(c7639sQ2, mp2, ab1N2);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
                    }
                    Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
                    C3064bK c3064bK = (C3064bK) this.R;
                    String str2 = c3064bK.b;
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ2, 0, 0, 65530);
                    String str3 = c3064bK.j;
                    if (str3.length() > 0) {
                        c7639sQ2.b0(-535710608);
                        strG = AbstractC5952m63.j(R.string.toolsui_sites_at, new Object[]{str3, "getmaya.cloud"}, c7639sQ2);
                        c7639sQ2.r(false);
                    } else {
                        strG = AbstractC7896tN0.g(c7639sQ2, -535707084, R.string.toolsui_sites_not_online, c7639sQ2, false);
                    }
                    c4506gi.a();
                    DA2.b(strG, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                    c7639sQ2.r(true);
                    AbstractC4857i13.a(c7639sQ2, d.l(c2527Yh1, 8));
                    IH.g(new C3866eK(c3064bK, (InterfaceC6123mk1) this.S, 2), null, !this.Q, null, null, null, null, null, null, ZF2.m(286704702, c7639sQ2, new C3410cd(c3064bK, 24)), c7639sQ2, 805306368, 506);
                    c7639sQ2.r(true);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2034To0(boolean z, C3064bK c3064bK, InterfaceC6123mk1 interfaceC6123mk1) {
        super(2);
        this.Q = z;
        this.R = c3064bK;
        this.S = interfaceC6123mk1;
    }
}
