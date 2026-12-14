package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: zT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9528zT0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ FT0 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Set T;
    public final /* synthetic */ Set U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9528zT0(FT0 ft0, int i, ArrayList arrayList, int i2, Set set, Set set2, int i3, int i4) {
        super(2);
        this.P = ft0;
        this.Q = i;
        this.R = arrayList;
        this.S = i2;
        this.T = set;
        this.U = set2;
        this.V = i3;
        this.W = i4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.V | 1);
        int i = this.W;
        ArrayList arrayList = (ArrayList) this.R;
        AbstractC0762Hi.b(this.P, this.Q, arrayList, this.S, this.T, this.U, (C7639sQ) obj, iE, i);
        return UG2.a;
    }
}
