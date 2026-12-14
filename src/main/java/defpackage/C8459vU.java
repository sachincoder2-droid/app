package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.relocation.a;

/* JADX INFO: renamed from: vU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8459vU extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C3875eM0 P;
    public final /* synthetic */ ZA2 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ C4365gA2 T;
    public final /* synthetic */ C6775pA2 U;
    public final /* synthetic */ InterfaceC9234yM2 V;
    public final /* synthetic */ InterfaceC3170bi1 W;
    public final /* synthetic */ InterfaceC3170bi1 X;
    public final /* synthetic */ InterfaceC3170bi1 Y;
    public final /* synthetic */ InterfaceC3170bi1 Z;
    public final /* synthetic */ C0490Es a0;
    public final /* synthetic */ C4901iA2 b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ InterfaceC0139Bi0 e0;
    public final /* synthetic */ InterfaceC2247Vp1 f0;
    public final /* synthetic */ GY g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8459vU(C3875eM0 c3875eM0, ZA2 za2, int i, int i2, C4365gA2 c4365gA2, C6775pA2 c6775pA2, InterfaceC9234yM2 interfaceC9234yM2, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC3170bi1 interfaceC3170bi2, InterfaceC3170bi1 interfaceC3170bi3, InterfaceC3170bi1 interfaceC3170bi4, C0490Es c0490Es, C4901iA2 c4901iA2, boolean z, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC2247Vp1 interfaceC2247Vp1, GY gy) {
        super(2);
        this.P = c3875eM0;
        this.Q = za2;
        this.R = i;
        this.S = i2;
        this.T = c4365gA2;
        this.U = c6775pA2;
        this.V = interfaceC9234yM2;
        this.W = interfaceC3170bi1;
        this.X = interfaceC3170bi2;
        this.Y = interfaceC3170bi3;
        this.Z = interfaceC3170bi4;
        this.a0 = c0490Es;
        this.b0 = c4901iA2;
        this.c0 = z;
        this.d0 = z2;
        this.e0 = interfaceC0139Bi0;
        this.f0 = interfaceC2247Vp1;
        this.g0 = gy;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        InterfaceC3170bi1 lk2;
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3875eM0 c3875eM0 = this.P;
            InterfaceC3170bi1 interfaceC3170bi1H = d.h(c2527Yh1, ((K10) c3875eM0.g.getValue()).O, 0.0f, 2);
            int i = this.R;
            int i2 = this.S;
            ZA2 za2 = this.Q;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC3172bi3.a(interfaceC3170bi1H, new C8403vG(i, i2, za2));
            boolean zI = c7639sQ.i(c3875eM0);
            Object objQ = c7639sQ.Q();
            if (zI || objQ == C6300nQ.a) {
                objQ = new C8864x(c3875eM0, 20);
                c7639sQ.l0(objQ);
            }
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
            C4365gA2 c4365gA2 = this.T;
            EnumC1855Rv1 enumC1855Rv1 = (EnumC1855Rv1) c4365gA2.e.getValue();
            C6775pA2 c6775pA2 = this.U;
            long j = c6775pA2.b;
            int i3 = SA2.c;
            int iE = (int) (j >> 32);
            long j2 = c4365gA2.d;
            if (iE == ((int) (j2 >> 32)) && (iE = (int) (j & 4294967295L)) == ((int) (4294967295L & j2))) {
                iE = SA2.e(j);
            }
            c4365gA2.d = c6775pA2.b;
            DE2 de2A = OJ2.a(this.V, c6775pA2.a);
            int iOrdinal = enumC1855Rv1.ordinal();
            if (iOrdinal == 0) {
                lk2 = new LK2(c4365gA2, iE, de2A, interfaceC0035Ai0);
            } else {
                if (iOrdinal != 1) {
                    throw new C6288nN();
                }
                lk2 = new C4548gs0(c4365gA2, iE, de2A, interfaceC0035Ai0);
            }
            AbstractC0762Hi.c(a.a(AbstractC3172bi3.a(AbstractC7183qh3.b(interfaceC3170bi1A).k(lk2).k(this.W).k(this.X), new C4570gx2(za2, 1)).k(this.Y).k(this.Z), this.a0), ZF2.m(-363167407, c7639sQ, new C8191uU(this.b0, this.P, this.c0, this.d0, this.e0, this.U, this.f0, this.g0, this.S)), c7639sQ, 48);
        }
        return UG2.a;
    }
}
