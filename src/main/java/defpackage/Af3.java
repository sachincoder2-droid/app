package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Af3 {
    public final EnumC9584zf3 a;
    public final Integer b;

    public /* synthetic */ Af3(RA0 ra0) {
        this.a = (EnumC9584zf3) ra0.P;
        this.b = (Integer) ra0.Q;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Af3)) {
            return false;
        }
        Af3 af3 = (Af3) obj;
        return I73.c(this.a, af3.a) && I73.c(this.b, af3.b) && I73.c(null, null) && I73.c(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
