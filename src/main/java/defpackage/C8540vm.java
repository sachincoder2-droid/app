package defpackage;

import android.util.Range;
import android.util.Size;

/* JADX INFO: renamed from: vm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8540vm {
    public static final Range e = new Range(0, 0);
    public final Size a;
    public final W30 b;
    public final Range c;
    public final LQ d;

    public C8540vm(Size size, W30 w30, Range range, LQ lq) {
        this.a = size;
        this.b = w30;
        this.c = range;
        this.d = lq;
    }

    public final C5410k52 a() {
        C5410k52 c5410k52 = new C5410k52();
        c5410k52.O = this.a;
        c5410k52.P = this.b;
        c5410k52.Q = this.c;
        c5410k52.R = this.d;
        return c5410k52;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8540vm)) {
            return false;
        }
        C8540vm c8540vm = (C8540vm) obj;
        if (this.a.equals(c8540vm.a) && this.b.equals(c8540vm.b) && this.c.equals(c8540vm.c)) {
            LQ lq = c8540vm.d;
            LQ lq2 = this.d;
            if (lq2 == null) {
                if (lq == null) {
                    return true;
                }
            } else if (lq2.equals(lq)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        LQ lq = this.d;
        return iHashCode ^ (lq == null ? 0 : lq.hashCode());
    }

    public final String toString() {
        return "StreamSpec{resolution=" + this.a + ", dynamicRange=" + this.b + ", expectedFrameRateRange=" + this.c + ", implementationOptions=" + this.d + "}";
    }
}
