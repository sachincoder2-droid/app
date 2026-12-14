package defpackage;

import java.util.List;

/* JADX INFO: renamed from: vo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8549vo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ List P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ ZA2 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8549vo0(List list, int i, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, ZA2 za2, int i2, int i3) {
        super(2);
        this.P = list;
        this.Q = i;
        this.R = interfaceC0139Bi0;
        this.S = interfaceC3170bi1;
        this.T = za2;
        this.U = i2;
        this.V = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.U | 1);
        InterfaceC3170bi1 interfaceC3170bi1 = this.S;
        ZA2 za2 = this.T;
        AbstractC7956tb3.c(this.P, this.Q, this.R, interfaceC3170bi1, za2, (C7639sQ) obj, iE, this.V);
        return UG2.a;
    }
}
