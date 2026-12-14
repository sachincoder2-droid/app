package defpackage;

import java.util.List;

/* JADX INFO: renamed from: yj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9333yj0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ long V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9333yj0(String str, List list, String str2, String str3, boolean z, boolean z2, long j, int i) {
        super(2);
        this.P = str;
        this.Q = list;
        this.R = str2;
        this.S = str3;
        this.T = z;
        this.U = z2;
        this.V = j;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        String str = this.S;
        boolean z = this.T;
        AbstractC4738ha3.d(this.P, this.Q, this.R, str, z, this.U, this.V, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
