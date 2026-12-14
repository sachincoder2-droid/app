package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class VH2 extends XH2 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VH2(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // defpackage.XH2
    public final boolean c(Object obj, long j) {
        switch (this.b) {
            case 0:
                if (YH2.g) {
                    if (YH2.h(obj, j) == 0) {
                        return false;
                    }
                } else if (YH2.i(obj, j) == 0) {
                    return false;
                }
                return true;
            default:
                if (YH2.g) {
                    if (YH2.h(obj, j) == 0) {
                        return false;
                    }
                } else if (YH2.i(obj, j) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // defpackage.XH2
    public final byte d(Object obj, long j) {
        switch (this.b) {
            case 0:
                return YH2.g ? YH2.h(obj, j) : YH2.i(obj, j);
            default:
                return YH2.g ? YH2.h(obj, j) : YH2.i(obj, j);
        }
    }

    @Override // defpackage.XH2
    public final double e(Object obj, long j) {
        switch (this.b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(h(obj, j));
    }

    @Override // defpackage.XH2
    public final float f(Object obj, long j) {
        switch (this.b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(g(obj, j));
    }

    @Override // defpackage.XH2
    public final void k(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!YH2.g) {
                    YH2.p(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    YH2.o(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!YH2.g) {
                    YH2.p(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    YH2.o(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // defpackage.XH2
    public final void l(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!YH2.g) {
                    YH2.p(obj, j, b);
                } else {
                    YH2.o(obj, j, b);
                }
                break;
            default:
                if (!YH2.g) {
                    YH2.p(obj, j, b);
                } else {
                    YH2.o(obj, j, b);
                }
                break;
        }
    }

    @Override // defpackage.XH2
    public final void m(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                p(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                p(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // defpackage.XH2
    public final void n(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                o(obj, j, Float.floatToIntBits(f));
                break;
            default:
                o(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // defpackage.XH2
    public final boolean s() {
        switch (this.b) {
        }
        return false;
    }
}
