package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: h82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4623h82 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ InterfaceC6123mk1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC2232Vl2 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ WU V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC0141Bi2 X;
    public final /* synthetic */ InterfaceC0139Bi0 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC0139Bi0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4623h82(InterfaceC6123mk1 interfaceC6123mk1, boolean z, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, C3639dU c3639dU, Context context, InterfaceC0141Bi2 interfaceC0141Bi2, OZ0 oz0, InterfaceC6123mk1 interfaceC6123mk6, OZ0 oz1) {
        super(1);
        this.P = interfaceC6123mk1;
        this.Q = z;
        this.R = interfaceC6123mk2;
        this.S = interfaceC6123mk3;
        this.T = interfaceC6123mk4;
        this.U = interfaceC6123mk5;
        this.V = c3639dU;
        this.W = context;
        this.X = interfaceC0141Bi2;
        this.Y = oz0;
        this.Z = interfaceC6123mk6;
        this.a0 = oz1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C6009mK0 c6009mK0 = (C6009mK0) obj;
        List list = (List) this.P.getValue();
        c6009mK0.j(list.size(), new ZW0(25, list), new ZW0(26, list), new JN(new SZ0(list, this.Q, (InterfaceC6123mk1) this.R, this.S, this.T, this.U, (C3639dU) this.V, this.W, this.X, (OZ0) this.Y, this.Z), true, -632812321));
        int i = 21;
        C6009mK0.i(c6009mK0, "ask", new JN(new C4064f4(i, (OZ0) this.a0, this.S), true, 1559082502), 2);
        return UG2.a;
    }
}
