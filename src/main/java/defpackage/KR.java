package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class KR extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ C8179uR R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KR(ArrayList arrayList, C8179uR c8179uR, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(3);
        this.P = i;
        this.Q = arrayList;
        this.R = c8179uR;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    List list = this.Q;
                    int i = 0;
                    for (Object obj4 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C8715wR c8715wR = (C8715wR) obj4;
                        AbstractC5312ji3.k(this.R.l(c8715wR), i != AbstractC6820pM.f(list), new JR(c8715wR, this.S, 0), c7639sQ, 8);
                        i = i2;
                    }
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    List list2 = this.Q;
                    int i3 = 0;
                    for (Object obj5 : list2) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C8715wR c8715wR2 = (C8715wR) obj5;
                        AbstractC5312ji3.k(this.R.l(c8715wR2), i3 != AbstractC6820pM.f(list2), new JR(c8715wR2, this.S, 1), c7639sQ2, 8);
                        i3 = i4;
                    }
                }
                return UG2.a;
        }
    }
}
