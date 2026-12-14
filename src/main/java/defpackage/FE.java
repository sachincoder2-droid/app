package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class FE extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int[] P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ InterfaceC3170bi1 U;
    public final /* synthetic */ C3710dj1 V;
    public final /* synthetic */ List W;
    public final /* synthetic */ Map X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ InterfaceC0139Bi0 a0;
    public final /* synthetic */ InterfaceC0139Bi0 b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FE(int[] iArr, boolean z, List list, int i, int i2, InterfaceC3170bi1 interfaceC3170bi1, C3710dj1 c3710dj1, List list2, Map map, int i3, String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, int i4, int i5, int i6) {
        super(2);
        this.P = iArr;
        this.Q = z;
        this.R = list;
        this.S = i;
        this.T = i2;
        this.U = interfaceC3170bi1;
        this.V = c3710dj1;
        this.W = list2;
        this.X = map;
        this.Y = i3;
        this.Z = str;
        this.a0 = interfaceC0139Bi0;
        this.b0 = interfaceC0139Bi1;
        this.c0 = i4;
        this.d0 = i5;
        this.e0 = i6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.c0 | 1);
        int iE2 = Gf3.e(this.d0);
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.a0;
        InterfaceC0139Bi0 interfaceC0139Bi1 = this.b0;
        GE.a(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC0139Bi0, interfaceC0139Bi1, (C7639sQ) obj, iE, iE2, this.e0);
        return UG2.a;
    }
}
