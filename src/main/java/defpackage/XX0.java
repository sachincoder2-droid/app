package defpackage;

import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class XX0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ String X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ InterfaceC0035Ai0 a0;
    public final /* synthetic */ WU b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ C5730lH1 d0;
    public final /* synthetic */ String e0;
    public final /* synthetic */ C8322uy1 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;
    public final /* synthetic */ InterfaceC0139Bi0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XX0(String str, JN jn, String str2, String str3, boolean z, String str4, KZ0 kz0, boolean z2, String str5, boolean z3, String str6, TZ0 tz0, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, C5730lH1 c5730lH1, String str7, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk2, VZ0 vz0) {
        super(3);
        this.P = str;
        this.Q = jn;
        this.R = str2;
        this.S = str3;
        this.T = z;
        this.U = str4;
        this.V = kz0;
        this.W = z2;
        this.X = str5;
        this.Y = z3;
        this.Z = str6;
        this.a0 = tz0;
        this.b0 = c3639dU;
        this.c0 = interfaceC6123mk1;
        this.d0 = c5730lH1;
        this.e0 = str7;
        this.f0 = c8322uy1;
        this.g0 = interfaceC6123mk2;
        this.h0 = vz0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        InterfaceC0035Ai0 wx0;
        TX0 tx0;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC1618Po0.d(this.P, null, null, c7639sQ, 0, 6);
            this.Q.j(c7639sQ, 6);
            c7639sQ.b0(1218291304);
            boolean z = this.T;
            String strI = z ? AbstractC5952m63.i(R.string.toolsui_pmatch_resume, c7639sQ) : this.U;
            c7639sQ.r(false);
            if (z) {
                wx0 = this.V;
            } else {
                if (this.W) {
                    wx0 = new WX0((C3639dU) this.b0, this.c0, this.d0, this.e0, this.f0, this.g0);
                } else {
                    interfaceC0035Ai0 = null;
                }
                if (this.Y) {
                    tx0 = new TX0(this.d0, (VZ0) this.h0, this.e0, 1);
                } else {
                    tx0 = null;
                }
                AbstractC1618Po0.c(this.R, this.S, null, strI, interfaceC0035Ai0, this.X, tx0, this.Z, this.a0, c7639sQ, 0);
            }
            interfaceC0035Ai0 = wx0;
            if (this.Y) {
                tx0 = new TX0(this.d0, (VZ0) this.h0, this.e0, 1);
            } else {
                tx0 = null;
            }
            AbstractC1618Po0.c(this.R, this.S, null, strI, interfaceC0035Ai0, this.X, tx0, this.Z, this.a0, c7639sQ, 0);
        }
        return UG2.a;
    }
}
