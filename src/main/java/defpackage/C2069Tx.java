package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Tx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2069Tx implements InterfaceC3496cx, InterfaceC1905Si {
    public final /* synthetic */ C2173Ux O;

    @Override // defpackage.InterfaceC1905Si
    /* JADX INFO: renamed from: apply */
    public InterfaceFutureC7364rO0 mo2apply(Object obj) {
        C5407k5 c5407k5 = new C5407k5(2);
        long j = C2173Ux.e;
        C8316ux c8316ux = this.O.a;
        Set set = C2277Vx.h;
        C1965Sx c1965Sx = new C1965Sx(j, c5407k5);
        c8316ux.a(c1965Sx);
        return c1965Sx.b;
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        this.O.a.W.b(c3229bx, true);
        return "TorchOn";
    }
}
