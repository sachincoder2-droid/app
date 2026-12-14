package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ZB0 extends XB0 {
    public static final ZB0 R = new ZB0(1, 0, 1);

    public final boolean e(int i) {
        return this.O <= i && i <= this.P;
    }

    @Override // defpackage.XB0
    public final boolean equals(Object obj) {
        if (obj instanceof ZB0) {
            if (!isEmpty() || !((ZB0) obj).isEmpty()) {
                ZB0 zb0 = (ZB0) obj;
                if (this.O == zb0.O) {
                    if (this.P == zb0.P) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.XB0
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.O * 31) + this.P;
    }

    @Override // defpackage.XB0
    public final boolean isEmpty() {
        return this.O > this.P;
    }

    @Override // defpackage.XB0
    public final String toString() {
        return this.O + ".." + this.P;
    }
}
