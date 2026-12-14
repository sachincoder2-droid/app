package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: pm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6933pm {
    public final KI2 a;
    public final Map b;

    public C6933pm(KI2 ki2, HashMap map) {
        this.a = ki2;
        this.b = map;
    }

    public final long a(EnumC3337cL1 enumC3337cL1, long j, int i) {
        long jA = j - this.a.a();
        C7201qm c7201qm = (C7201qm) this.b.get(enumC3337cL1);
        long j2 = c7201qm.a;
        int i2 = i - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j2 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j2 > 1 ? j2 : 2L) * ((long) i2)))), jA), c7201qm.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6933pm)) {
            return false;
        }
        C6933pm c6933pm = (C6933pm) obj;
        return this.a.equals(c6933pm.a) && this.b.equals(c6933pm.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
