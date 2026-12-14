package defpackage;

/* JADX INFO: renamed from: Ec2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0429Ec2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C1572Pc2 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ float U;
    public final /* synthetic */ float V;
    public final /* synthetic */ InterfaceC0555Fi0 W;
    public final /* synthetic */ InterfaceC0659Gi0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0429Ec2(C1572Pc2 c1572Pc2, long j, long j2, long j3, long j4, float f, float f2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0659Gi0 interfaceC0659Gi0) {
        super(1);
        this.P = c1572Pc2;
        this.Q = j;
        this.R = j2;
        this.S = j3;
        this.T = j4;
        this.U = f;
        this.V = f2;
        this.W = interfaceC0555Fi0;
        this.X = interfaceC0659Gi0;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0156  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        float fC;
        InterfaceC0555Fi0 interfaceC0555Fi0;
        float f;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        C0637Gc2 c0637Gc2 = C0637Gc2.a;
        C1572Pc2 c1572Pc2 = this.P;
        float[] fArr = c1572Pc2.T;
        float fC2 = c1572Pc2.c();
        float fB0 = interfaceC2990b30.B0(c1572Pc2.W.h());
        float fZ0 = interfaceC2990b30.z0(0);
        float fB1 = interfaceC2990b30.B0(c1572Pc2.X.h());
        long jA = R73.a(0.0f, C1935Sp1.f(interfaceC2990b30.b0()));
        long jA2 = R73.a(C2088Ub2.d(interfaceC2990b30.d()), C1935Sp1.f(interfaceC2990b30.b0()));
        float fC3 = interfaceC2990b30.C(fB0);
        long jA3 = R73.a(((C1935Sp1.e(jA2) - C1935Sp1.e(jA)) * fC2) + C1935Sp1.e(jA), C1935Sp1.f(interfaceC2990b30.b0()));
        long jA4 = R73.a(((C1935Sp1.e(jA2) - C1935Sp1.e(jA)) * 0.0f) + C1935Sp1.e(jA), C1935Sp1.f(interfaceC2990b30.b0()));
        float f2 = 2;
        float f3 = fC3 / f2;
        float fC4 = interfaceC2990b30.C(this.V);
        float f4 = this.U;
        if (Float.compare(f4, 0) > 0) {
            interfaceC2990b30.C(fZ0);
            interfaceC2990b30.C(f4);
            fC = interfaceC2990b30.C(f4) + (interfaceC2990b30.C(fB1) / f2);
        } else {
            fC = 0.0f;
        }
        float fE = C1935Sp1.e(jA3);
        float fE2 = (C1935Sp1.e(jA2) - fC) - f3;
        InterfaceC0555Fi0 interfaceC0555Fi1 = this.W;
        if (fE < fE2) {
            float fE3 = C1935Sp1.e(jA3) + fC;
            float fE4 = C1935Sp1.e(jA2);
            interfaceC0555Fi0 = interfaceC0555Fi1;
            f = fC3;
            C0637Gc2.d(interfaceC2990b30, R73.a(fE3, 0.0f), AbstractC4986iW.a(fE4 - fE3, fC3), this.Q, fC4, f3);
            if (interfaceC0555Fi0 != null) {
                interfaceC0555Fi0.j(interfaceC2990b30, new C1935Sp1(R73.a(fE4 - f3, C1935Sp1.f(interfaceC2990b30.b0()))));
            }
        } else {
            interfaceC0555Fi0 = interfaceC0555Fi1;
            f = fC3;
        }
        float fE5 = (C1935Sp1.e(jA3) - fC) - 0.0f;
        if (fE5 > f3) {
            C0637Gc2.d(interfaceC2990b30, R73.a(0.0f, 0.0f), AbstractC4986iW.a(fE5, f), this.R, f3, fC4);
        }
        long jA5 = R73.a(C1935Sp1.e(jA) + f3, C1935Sp1.f(jA));
        long jA6 = R73.a(C1935Sp1.e(jA2) - f3, C1935Sp1.f(jA2));
        C1935Sp1.e(jA4);
        C1935Sp1.e(jA4);
        float fE6 = C1935Sp1.e(jA3) - fC;
        float fE7 = C1935Sp1.e(jA3) + fC;
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            float f5 = fArr[i];
            int i3 = i2 + 1;
            if (interfaceC0555Fi0 == null || i2 != fArr.length - 1) {
                boolean z = f5 > fC2 || f5 < 0.0f;
                long jA7 = R73.a(C1935Sp1.e(R73.i(f5, jA5, jA6)), C1935Sp1.f(interfaceC2990b30.b0()));
                float fE8 = C1935Sp1.e(jA7);
                if (fE8 < fE6 || fE8 > fE7) {
                    this.X.i(interfaceC2990b30, new C1935Sp1(jA7), new C8427vM(z ? this.S : this.T));
                }
            }
            i++;
            i2 = i3;
            jA5 = jA5;
        }
        return UG2.a;
    }
}
