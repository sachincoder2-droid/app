package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: gE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4378gE extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4378gE(long j, Context context) {
        super(4);
        this.Q = j;
        this.R = context;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        switch (this.P) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                C7639sQ c7639sQ = (C7639sQ) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 112) == 0) {
                    iIntValue2 |= c7639sQ.e(iIntValue) ? 32 : 16;
                }
                if ((iIntValue2 & 721) == 144 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C3307cE c3307cE = (C3307cE) ((List) this.R).get(iIntValue);
                    boolean z = c3307cE.a;
                    Sg3.b(z, c3307cE.b, this.Q, null, z && !c3307cE.c, null, c7639sQ, 0, 40);
                }
                break;
            default:
                ((Number) obj4).intValue();
                OK2.a(this.Q, new C6742p4((Context) this.R, 9), (C7639sQ) obj3, 0);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4378gE(List list, long j) {
        super(4);
        this.R = list;
        this.Q = j;
    }
}
