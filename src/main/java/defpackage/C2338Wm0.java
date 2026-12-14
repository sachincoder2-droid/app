package defpackage;

/* JADX INFO: renamed from: Wm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2338Wm0 {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof C2338Wm0) {
            return this.a == ((C2338Wm0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "GridItemSpan(packedValue=" + this.a + ')';
    }
}
