package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Rg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1793Rg extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC2142Up0 V;
    public final /* synthetic */ WU W;
    public final /* synthetic */ InterfaceC0139Bi0 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1793Rg(Context context, String str, String str2, String str3, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC2142Up0 interfaceC2142Up0, C3639dU c3639dU, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk2, Context context2, InterfaceC6123mk1 interfaceC6123mk3, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = str;
        this.S = str2;
        this.T = str3;
        this.U = interfaceC6123mk1;
        this.V = interfaceC2142Up0;
        this.W = c3639dU;
        this.X = interfaceC0139Bi0;
        this.Y = interfaceC6123mk2;
        this.Z = context2;
        this.a0 = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C3639dU c3639dU = (C3639dU) this.W;
                InterfaceC6123mk1 interfaceC6123mk1 = this.U;
                interfaceC6123mk1.setValue(null);
                Context context = this.Q;
                AbstractC3553d83.a(context, this.R, this.S, this.T, new C2209Vg(context, this.V, c3639dU, this.X, this.Y, this.Z, this.a0, interfaceC6123mk1));
                break;
            default:
                C3639dU c3639dU2 = (C3639dU) this.W;
                InterfaceC6123mk1 interfaceC6123mk2 = this.U;
                interfaceC6123mk2.setValue(null);
                Context context2 = this.Q;
                AbstractC3553d83.a(context2, this.R, this.S, this.T, new C2209Vg(context2, this.V, c3639dU2, this.X, this.Y, this.Z, this.a0, interfaceC6123mk2));
                break;
        }
        return UG2.a;
    }
}
