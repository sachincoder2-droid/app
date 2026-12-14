package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Jr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1009Jr2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0659Gi0 Q;
    public final /* synthetic */ List R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1009Jr2(InterfaceC0659Gi0 interfaceC0659Gi0, ArrayList arrayList, int i) {
        super(2);
        this.P = i;
        this.Q = interfaceC0659Gi0;
        this.R = arrayList;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    this.Q.i(this.R, c7639sQ, 0);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    this.Q.i(this.R, c7639sQ2, 0);
                }
                break;
        }
        return UG2.a;
    }
}
