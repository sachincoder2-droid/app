package defpackage;

import java.util.List;

/* JADX INFO: renamed from: lJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5736lJ extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5736lJ(List list, InterfaceC3170bi1 interfaceC3170bi1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = list;
        this.R = interfaceC3170bi1;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                Bh3.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                Bh3.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
