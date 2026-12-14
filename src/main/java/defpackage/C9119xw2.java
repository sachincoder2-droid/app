package defpackage;

import java.util.List;

/* JADX INFO: renamed from: xw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9119xw2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ QO0 Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ ZA2 S;
    public final /* synthetic */ C8322uy1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ C8322uy1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9119xw2(boolean z, QO0 qo0, List list, ZA2 za2, C8322uy1 c8322uy1, boolean z2, C8322uy1 c8322uy2) {
        super(1);
        this.P = z;
        this.Q = qo0;
        this.R = list;
        this.S = za2;
        this.T = c8322uy1;
        this.U = z2;
        this.V = c8322uy2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C6009mK0 c6009mK0 = (C6009mK0) obj;
        C8322uy1 c8322uy1 = this.T;
        QO0 qo0 = this.Q;
        ZA2 za2 = this.S;
        C6009mK0.i(c6009mK0, "h", new JN(new C0858Ig((Object) qo0, (Object) za2, (Object) c8322uy1, 24), true, -823294201), 2);
        if (this.P) {
            int i = 0;
            for (Object obj2 : qo0.k) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                C6009mK0.i(c6009mK0, AbstractC6494o8.j("e", i), new JN(new C8583vw2((PO0) obj2, this.U, 0), true, 1194026172), 2);
                i = i2;
            }
            if (qo0.l > 0) {
                C6009mK0.i(c6009mK0, "cut", new JN(new C8851ww2(qo0, 0), true, 92358609), 2);
            }
            C8322uy1 c8322uy2 = this.V;
            C6009mK0.k(c6009mK0, c8322uy2.h(), C2248Vp2.k0, new JN(new C8135uG(3, qo0, za2), true, -103765213), 4);
            if (c8322uy2.h() >= this.R.size()) {
                C6009mK0.i(c6009mK0, "f", new JN(new C8851ww2(qo0, 1), true, 1160587386), 2);
            }
        }
        return UG2.a;
    }
}
