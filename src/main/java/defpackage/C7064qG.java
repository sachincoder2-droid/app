package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: qG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7064qG extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7064qG(int i, int i2, List list, List list2) {
        super(2);
        this.P = i2;
        this.Q = list;
        this.R = list2;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.S | 1);
                AbstractC5307jh3.f(this.Q, (ArrayList) this.R, c7639sQ, iE);
                break;
            case 1:
                int iE2 = Gf3.e(this.S | 1);
                AbstractC5307jh3.f(this.Q, (ArrayList) this.R, c7639sQ, iE2);
                break;
            case 2:
                AbstractC9647zu2.f(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 3:
                AbstractC9647zu2.f(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 4:
                AbstractC9647zu2.f(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                AbstractC9647zu2.f(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
