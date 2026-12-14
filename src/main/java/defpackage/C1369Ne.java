package defpackage;

/* JADX INFO: renamed from: Ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1369Ne {
    public final boolean a;

    public C1369Ne(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1369Ne) && this.a == ((C1369Ne) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "Open(sameVersionThere=" + this.a + ")";
    }
}
