package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Fu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0603Fu0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0603Fu0(List list, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = list;
        this.R = interfaceC0035Ai0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                Te3.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 1:
                Te3.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 2:
                Te3.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                AbstractC1984Tb2.e(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
