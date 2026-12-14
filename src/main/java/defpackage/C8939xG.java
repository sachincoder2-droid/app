package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: xG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8939xG extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC0555Fi0 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8939xG(String str, int i, ArrayList arrayList, int i2, boolean z, boolean z2, InterfaceC0555Fi0 interfaceC0555Fi0, int i3, int i4) {
        super(2);
        this.P = str;
        this.Q = i;
        this.R = arrayList;
        this.S = i2;
        this.T = z;
        this.U = z2;
        this.V = interfaceC0555Fi0;
        this.W = i3;
        this.X = i4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        boolean z = this.U;
        ArrayList arrayList = (ArrayList) this.R;
        AbstractC5307jh3.h(this.P, this.Q, arrayList, this.S, this.T, z, this.V, (C7639sQ) obj, iE, this.X);
        return UG2.a;
    }
}
