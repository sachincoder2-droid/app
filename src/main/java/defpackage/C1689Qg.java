package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Qg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1689Qg extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ WU S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC2142Up0 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC0139Bi0 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ C8322uy1 a0;
    public final /* synthetic */ C8590vy1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1689Qg(int i, C3639dU c3639dU, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC2142Up0 interfaceC2142Up0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, C8322uy1 c8322uy1, C8590vy1 c8590vy1, Context context, Context context2) {
        super(1);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.S = c3639dU;
        this.T = interfaceC6123mk3;
        this.U = context;
        this.V = interfaceC2142Up0;
        this.W = context2;
        this.X = interfaceC0139Bi0;
        this.Y = interfaceC6123mk4;
        this.Z = interfaceC6123mk5;
        this.a0 = c8322uy1;
        this.b0 = c8590vy1;
        this.c0 = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        char cCharValue = ((Character) obj).charValue();
        InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
        if (((String) interfaceC6123mk1.getValue()).length() < 6) {
            interfaceC6123mk1.setValue(((String) interfaceC6123mk1.getValue()) + cCharValue);
        }
        this.R.setValue(null);
        int i = this.P;
        if (4 <= i && i < 7 && ((String) interfaceC6123mk1.getValue()).length() == i) {
            AbstractC3137bb3.m((C3639dU) this.S, this.T, this.R, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC6123mk1, this.b0, this.c0, (String) interfaceC6123mk1.getValue());
        }
        return UG2.a;
    }
}
