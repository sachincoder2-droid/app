package defpackage;

/* JADX INFO: renamed from: mW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6056mW {
    public long a;
    public float b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6056mW)) {
            return false;
        }
        C6056mW c6056mW = (C6056mW) obj;
        return this.a == c6056mW.a && Float.compare(this.b, c6056mW.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointAtTime(time=");
        sb.append(this.a);
        sb.append(", dataPoint=");
        return AbstractC6494o8.m(sb, this.b, ')');
    }
}
