package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Hr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0801Hr2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0801Hr2(int i, int i2) {
        super(3);
        this.P = i2;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                ((Number) obj3).intValue();
                C0697Gr2 c0697Gr2 = C0697Gr2.a;
                c0697Gr2.a(0.0f, 3072, 0L, (C7639sQ) obj2, AbstractC3172bi3.a(C2527Yh1.b, new C3410cd((C0489Er2) ((List) obj).get(this.Q), 27)));
                break;
            default:
                List list = (List) obj;
                C7639sQ c7639sQ = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                int size = list.size();
                int i = this.Q;
                if (i < size) {
                    C0697Gr2.a.a(0.0f, 3072, 0L, c7639sQ, AbstractC3172bi3.a(C2527Yh1.b, new C3410cd((C0489Er2) list.get(i), 27)));
                }
                break;
        }
        return UG2.a;
    }
}
