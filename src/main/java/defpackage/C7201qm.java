package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: qm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7201qm {
    public final long a;
    public final long b;
    public final Set c;

    public C7201qm(long j, long j2, Set set) {
        this.a = j;
        this.b = j2;
        this.c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7201qm)) {
            return false;
        }
        C7201qm c7201qm = (C7201qm) obj;
        return this.a == c7201qm.a && this.b == c7201qm.b && this.c.equals(c7201qm.c);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.b;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.a + ", maxAllowedDelay=" + this.b + ", flags=" + this.c + "}";
    }
}
