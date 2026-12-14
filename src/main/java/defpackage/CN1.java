package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CN1 {
    public final long a;
    public final boolean b;

    public CN1(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CN1)) {
            return false;
        }
        CN1 cn1 = (CN1) obj;
        return this.a == cn1.a && this.b == cn1.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Verdict(cooldownMs=" + this.a + ", daily=" + this.b + ")";
    }
}
