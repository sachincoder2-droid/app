package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: wp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8820wp extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ C0950Jd Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Map T;
    public final /* synthetic */ ZA2 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ InterfaceC7175qg0 Z;
    public final /* synthetic */ Z22 a0;
    public final /* synthetic */ InterfaceC9499zM b0;
    public final /* synthetic */ InterfaceC0139Bi0 c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8820wp(InterfaceC3170bi1 interfaceC3170bi1, C0950Jd c0950Jd, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z, Map map, ZA2 za2, int i, boolean z2, int i2, int i3, InterfaceC7175qg0 interfaceC7175qg0, Z22 z22, InterfaceC9499zM interfaceC9499zM, InterfaceC0139Bi0 interfaceC0139Bi1, int i4, int i5) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = c0950Jd;
        this.R = interfaceC0139Bi0;
        this.S = z;
        this.T = map;
        this.U = za2;
        this.V = i;
        this.W = z2;
        this.X = i2;
        this.Y = i3;
        this.Z = interfaceC7175qg0;
        this.a0 = z22;
        this.b0 = interfaceC9499zM;
        this.c0 = interfaceC0139Bi1;
        this.d0 = i4;
        this.e0 = i5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.d0 | 1);
        int iE2 = Gf3.e(this.e0);
        Z22 z22 = this.a0;
        InterfaceC9499zM interfaceC9499zM = this.b0;
        Cc3.c(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, z22, interfaceC9499zM, this.c0, (C7639sQ) obj, iE, iE2);
        return UG2.a;
    }
}
