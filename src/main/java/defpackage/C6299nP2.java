package defpackage;

/* JADX INFO: renamed from: nP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6299nP2 {
    public final boolean a;
    public final boolean b;

    public C6299nP2(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6299nP2)) {
            return false;
        }
        C6299nP2 c6299nP2 = (C6299nP2) obj;
        return this.a == c6299nP2.a && this.b == c6299nP2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Change(voice=" + this.a + ", sight=" + this.b + ")";
    }
}
