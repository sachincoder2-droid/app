package defpackage;

/* JADX INFO: renamed from: oo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6676oo2 extends C3398ca2 implements InterfaceC2336Wl2 {
    @Override // defpackage.InterfaceC2336Wl2
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.V;
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.W + ((long) ((int) ((q() + ((long) this.Y)) - this.W)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void x(int i) {
        synchronized (this) {
            Object[] objArr = this.V;
            n(Integer.valueOf(((Number) objArr[((int) ((this.W + ((long) ((int) ((q() + ((long) this.Y)) - this.W)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
