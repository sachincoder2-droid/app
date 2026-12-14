package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: dG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3583dG extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3583dG(int i, int i2, ArrayList arrayList) {
        super(2);
        this.P = i2;
        this.Q = arrayList;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC5307jh3.o((ArrayList) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            default:
                AbstractC5307jh3.o((ArrayList) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
        }
        return UG2.a;
    }
}
