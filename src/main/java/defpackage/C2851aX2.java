package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: aX2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2851aX2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ C2628Zg2 R;
    public final /* synthetic */ C2628Zg2 S;
    public final /* synthetic */ C2628Zg2 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2851aX2(boolean z, C3639dU c3639dU, C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, C2628Zg2 c2628Zg4, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.P = z;
        this.Q = c3639dU;
        this.R = c2628Zg2;
        this.S = c2628Zg3;
        this.T = c2628Zg4;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        boolean z = this.P;
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        if (z) {
            AbstractC5030if3.f(this.Q, null, 0, new ZW2(this.U, null), 3);
            this.R.clear();
            this.V.setValue(0);
            this.W.setValue(new BL1());
            this.S.clear();
            this.T.clear();
            interfaceC6123mk1.setValue(0);
        } else {
            interfaceC6123mk1.setValue(2);
        }
        return UG2.a;
    }
}
