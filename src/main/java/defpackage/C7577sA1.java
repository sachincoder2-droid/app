package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: sA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7577sA1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ C5124j2 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7577sA1(Context context, WU wu, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C5124j2 c5124j2, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = wu;
        this.S = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = c5124j2;
        this.X = interfaceC6123mk5;
        this.Y = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                Ma3.i(this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, false);
                break;
            default:
                Ma3.i(this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, true);
                break;
        }
        return UG2.a;
    }
}
