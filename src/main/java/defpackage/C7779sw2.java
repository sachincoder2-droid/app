package defpackage;

import java.util.List;

/* JADX INFO: renamed from: sw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7779sw2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7779sw2(C6333nY0 c6333nY0, InterfaceC0139Bi0 interfaceC0139Bi0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = c6333nY0;
        this.R = interfaceC0139Bi0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.S | 1);
                Y83.c((C6333nY0) this.Q, this.R, c7639sQ, iE);
                break;
            default:
                int iE2 = Gf3.e(this.S | 1);
                Y83.c((C6333nY0) this.Q, this.R, c7639sQ, iE2);
                break;
        }
        return UG2.a;
    }
}
