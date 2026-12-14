package defpackage;

/* JADX INFO: renamed from: aa2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2863aa2 implements InterfaceC8062u00 {
    public final C3398ca2 O;
    public final long P;
    public final Object Q;
    public final InterfaceC4174fU R;

    public C2863aa2(C3398ca2 c3398ca2, long j, Object obj, C2181Uz c2181Uz) {
        this.O = c3398ca2;
        this.P = j;
        this.Q = obj;
        this.R = c2181Uz;
    }

    @Override // defpackage.InterfaceC8062u00
    public final void a() {
        C3398ca2 c3398ca2 = this.O;
        synchronized (c3398ca2) {
            if (this.P < c3398ca2.q()) {
                return;
            }
            Object[] objArr = c3398ca2.V;
            long j = this.P;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            A63.c(objArr, j, A63.a);
            c3398ca2.i();
        }
    }
}
