package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class J63 extends P63 {
    public J63(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // defpackage.P63
    public final void A(Object obj, long j, float f) {
        ((Unsafe) this.O).putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.P63
    public final boolean B(long j, Object obj) {
        return S63.g ? S63.q(j, obj) : S63.r(j, obj);
    }

    @Override // defpackage.P63
    public final double v(long j, Object obj) {
        return Double.longBitsToDouble(((Unsafe) this.O).getLong(obj, j));
    }

    @Override // defpackage.P63
    public final float w(long j, Object obj) {
        return Float.intBitsToFloat(((Unsafe) this.O).getInt(obj, j));
    }

    @Override // defpackage.P63
    public final void x(Object obj, long j, boolean z) {
        if (S63.g) {
            S63.b(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            S63.c(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.P63
    public final void y(Object obj, long j, byte b) {
        if (S63.g) {
            S63.b(obj, j, b);
        } else {
            S63.c(obj, j, b);
        }
    }

    @Override // defpackage.P63
    public final void z(Object obj, long j, double d) {
        ((Unsafe) this.O).putLong(obj, j, Double.doubleToLongBits(d));
    }
}
