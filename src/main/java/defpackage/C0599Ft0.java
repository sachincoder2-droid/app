package defpackage;

/* JADX INFO: renamed from: Ft0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0599Ft0 {
    public final String a;
    public final boolean b;

    public C0599Ft0(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0599Ft0)) {
            return false;
        }
        C0599Ft0 c0599Ft0 = (C0599Ft0) obj;
        return AbstractC2894ag3.b(this.a, c0599Ft0.a) && this.b == c0599Ft0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Presence(id=" + this.a + ", online=" + this.b + ")";
    }
}
