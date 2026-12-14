package defpackage;

import androidx.compose.ui.graphics.a;
import java.util.List;

/* JADX INFO: renamed from: aq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2934aq0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ List P;
    public final /* synthetic */ QV2 Q;
    public final /* synthetic */ InterfaceC2232Vl2 R;
    public final /* synthetic */ int[] S;
    public final /* synthetic */ float T;
    public final /* synthetic */ C2353Wq[] U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2934aq0(List list, QV2 qv2, C8590vy1 c8590vy1, int[] iArr, float f, C2353Wq[] c2353WqArr) {
        super(3);
        this.P = list;
        this.Q = qv2;
        this.R = c8590vy1;
        this.S = iArr;
        this.T = f;
        this.U = c2353WqArr;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i = 0;
            for (Object obj4 : this.P) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                C3469cq0 c3469cq0 = (C3469cq0) obj4;
                String str = c3469cq0.a;
                boolean z = c3469cq0.b;
                QV2 qv2 = this.Q;
                DA2.b(str, a.a(C2527Yh1.b, new M8((C8590vy1) this.R, this.S, i, this.T, this.U)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z ? qv2.b : qv2.a, c7639sQ, 0, 0, 65532);
                i = i2;
            }
        }
        return UG2.a;
    }
}
