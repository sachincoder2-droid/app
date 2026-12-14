package defpackage;

/* JADX INFO: renamed from: Ye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2513Ye extends Ta3 {
    public final boolean a;

    public C2513Ye(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2513Ye) && this.a == ((C2513Ye) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "Announce(withheld=" + this.a + ")";
    }
}
