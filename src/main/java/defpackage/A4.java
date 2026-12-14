package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class A4 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ C3724dn R;
    public final /* synthetic */ WU S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A4(G3 g3, C3724dn c3724dn, WU wu, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context, InterfaceC6123mk1 interfaceC6123mk4, int i) {
        super(0);
        this.P = i;
        this.Q = g3;
        this.R = c3724dn;
        this.S = wu;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.W = context;
        this.X = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.k(this.R.a);
                C3724dn c3724dn = this.R;
                L83.m(this.S, this.T, (InterfaceC6123mk1) this.U, this.V, this.W, this.X, c3724dn);
                break;
            default:
                this.Q.k(this.R.a);
                C3724dn c3724dn2 = this.R;
                L83.m(this.S, this.T, (InterfaceC6123mk1) this.U, this.V, this.W, this.X, c3724dn2);
                break;
        }
        return UG2.a;
    }
}
