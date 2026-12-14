package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Cr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0278Cr extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0278Cr(C7599sG c7599sG, boolean z, boolean z2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(2);
        this.V = c7599sG;
        this.Q = z;
        this.R = z2;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    c7639sQ.b0(-1003349613);
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) this.V;
                    boolean zG = c7639sQ.g(interfaceC0555Fi0);
                    Object objQ = c7639sQ.Q();
                    InterfaceC6123mk1 interfaceC6123mk1 = this.T;
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C8637w8(interfaceC0555Fi0, this.S, interfaceC6123mk1, this.U, 4);
                        c7639sQ.l0(objQ);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
                    boolean z3 = false;
                    c7639sQ.r(false);
                    if (!this.Q && this.R && ((String) interfaceC6123mk1.getValue()).length() > 0) {
                        z3 = true;
                    }
                    AbstractC6905pf3.c(interfaceC0035Ai0, null, z3, null, null, null, null, null, null, AbstractC3080bO.d, c7639sQ, 805306368, 506);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1D = AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ2, 0, 1));
                    MM mmA = KM.a(AbstractC8255ui.g(10), C8289uq0.a0, c7639sQ2, 6);
                    int i = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                    String strJ = AbstractC5952m63.j(R.string.toolsui_home_add_id_body, new Object[]{"admin"}, c7639sQ2);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                    InterfaceC6123mk1 interfaceC6123mk2 = this.S;
                    String str = (String) interfaceC6123mk2.getValue();
                    boolean z4 = this.Q;
                    boolean z5 = !z4;
                    boolean z6 = ((String) interfaceC6123mk2.getValue()).length() >= 12 && !this.R;
                    C9476zG0 c9476zG0 = new C9476zG0(1, Boolean.FALSE, 0, 0, 124);
                    C1041Jz2 c1041Jz2N = AbstractC2904ai3.n(c7639sQ2);
                    InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
                    c7639sQ2.b0(-1308984203);
                    Object objQ2 = c7639sQ2.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (objQ2 == c6536oI) {
                        objQ2 = new C7540s3(interfaceC6123mk2, 8);
                        c7639sQ2.l0(objQ2);
                    }
                    c7639sQ2.r(false);
                    IH.i(str, (InterfaceC0139Bi0) objQ2, interfaceC3170bi1D2, z5, false, null, AbstractC3080bO.g, AbstractC3080bO.h, null, null, null, null, null, z6, null, c9476zG0, null, true, 0, 0, null, c1041Jz2N, c7639sQ2, 14156208, 12779520, 0, 1924912);
                    InterfaceC6123mk1 interfaceC6123mk3 = this.T;
                    String str2 = (String) interfaceC6123mk3.getValue();
                    C9476zG0 c9476zG1 = AbstractC1629Pr.a;
                    C1041Jz2 c1041Jz2N2 = AbstractC2904ai3.n(c7639sQ2);
                    InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh1, 1.0f);
                    c7639sQ2.b0(-1308958929);
                    Object objQ3 = c7639sQ2.Q();
                    if (objQ3 == c6536oI) {
                        objQ3 = new C7540s3(interfaceC6123mk3, 9);
                        c7639sQ2.l0(objQ3);
                    }
                    c7639sQ2.r(false);
                    IH.i(str2, (InterfaceC0139Bi0) objQ3, interfaceC3170bi1D3, z5, false, null, AbstractC3080bO.i, null, null, null, null, null, null, false, null, c9476zG1, null, true, 0, 0, null, c1041Jz2N2, c7639sQ2, 1573296, 12779520, 0, 1933232);
                    c7639sQ2.b0(-1308946143);
                    if (z4) {
                        z = false;
                        AbstractC1629Pr.e(0, c7639sQ2, AbstractC5952m63.i(R.string.toolsui_home_asking_box, c7639sQ2));
                    } else {
                        z = false;
                    }
                    c7639sQ2.r(z);
                    String str3 = (String) this.V;
                    if (str3 == null || !AbstractC2894ag3.b((C5911ly1) this.U.getValue(), new C5911ly1((String) interfaceC6123mk2.getValue(), (String) interfaceC6123mk3.getValue()))) {
                        str3 = null;
                    }
                    c7639sQ2.b0(-1308941467);
                    if (str3 == null) {
                        z2 = z;
                    } else {
                        c4506gi.a();
                        DA2.b(str3, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                        z2 = false;
                    }
                    c7639sQ2.r(z2);
                    c7639sQ2.r(true);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0278Cr(boolean z, boolean z2, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(2);
        this.Q = z;
        this.R = z2;
        this.V = str;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }
}
