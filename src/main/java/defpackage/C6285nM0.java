package defpackage;

/* JADX INFO: renamed from: nM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6285nM0 {
    public final boolean a;
    public final boolean b;

    public C6285nM0(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6285nM0)) {
            return false;
        }
        C6285nM0 c6285nM0 = (C6285nM0) obj;
        return this.a == c6285nM0.a && this.b == c6285nM0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Allowed(rating=" + this.a + ", mode=" + this.b + ")";
    }
}
