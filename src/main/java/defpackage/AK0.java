package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AK0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ LX1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AK0(LX1 lx1, int i) {
        super(1);
        this.P = i;
        this.Q = lx1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                LX1 lx1 = this.Q;
                return Boolean.valueOf(lx1 != null ? lx1.b(obj) : true);
            default:
                return new BK0(this.Q, (Map) obj);
        }
    }
}
