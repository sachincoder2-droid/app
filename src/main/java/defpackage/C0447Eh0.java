package defpackage;

/* JADX INFO: renamed from: Eh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0447Eh0 {
    public final boolean a;
    public final boolean b;

    public C0447Eh0(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0447Eh0)) {
            return false;
        }
        C0447Eh0 c0447Eh0 = (C0447Eh0) obj;
        return this.a == c0447Eh0.a && this.b == c0447Eh0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Net(online=" + this.a + ", metered=" + this.b + ")";
    }
}
