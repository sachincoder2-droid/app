package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class ZC0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ InterfaceC0139Bi0 W;
    public final /* synthetic */ C6517oD0 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC2232Vl2 a0;
    public final /* synthetic */ C8322uy1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZC0(boolean z, String str, String str2, String str3, Context context, boolean z2, boolean z3, InterfaceC0139Bi0 interfaceC0139Bi0, C6517oD0 c6517oD0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C8322uy1 c8322uy1) {
        super(1);
        this.P = z;
        this.Q = str;
        this.R = str2;
        this.S = str3;
        this.T = context;
        this.U = z2;
        this.V = z3;
        this.W = interfaceC0139Bi0;
        this.X = c6517oD0;
        this.Y = interfaceC6123mk1;
        this.Z = interfaceC6123mk2;
        this.a0 = interfaceC6123mk3;
        this.b0 = c8322uy1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C5137j42 c5137j42 = (C5137j42) obj;
        if (this.P) {
            int iH = this.b0.h();
            String strI = this.S;
            if (iH == 4) {
                strI = AbstractC1329Mu.i(this.R, ". ", strI, new StringBuilder());
            }
            AbstractC8084u42.e(c5137j42, strI);
            AbstractC8084u42.f(c5137j42);
        } else {
            String str = this.Q;
            AbstractC8084u42.e(c5137j42, str);
            c5137j42.f(AbstractC4871i42.b, new I0(str, new YC0(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, (InterfaceC6123mk1) this.a0)));
        }
        return UG2.a;
    }
}
