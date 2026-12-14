package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: aD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2768aD extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ Set R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2768aD(I i, Set set, int i2) {
        super(1);
        this.P = i2;
        this.Q = i;
        this.R = set;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                Set set = this.R;
                return Ig3.a((I) this.Q, set, (C4105fC2) obj);
            default:
                Set set2 = this.R;
                return Ig3.a((I) this.Q, set2, (C4105fC2) obj);
        }
    }
}
