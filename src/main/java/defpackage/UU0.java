package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class UU0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UU0(ArrayList arrayList, boolean z, InterfaceC3170bi1 interfaceC3170bi1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = arrayList;
        this.R = z;
        this.S = interfaceC3170bi1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC7864tF0.b((ArrayList) this.Q, this.R, this.S, c7639sQ, Gf3.e(this.T | 1));
                break;
            default:
                AbstractC7864tF0.b((ArrayList) this.Q, this.R, this.S, c7639sQ, Gf3.e(this.T | 1));
                break;
        }
        return UG2.a;
    }
}
