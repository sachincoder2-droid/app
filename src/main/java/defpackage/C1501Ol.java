package defpackage;

/* JADX INFO: renamed from: Ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1501Ol {
    public final Object a;

    public C1501Ol(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1501Ol)) {
            return false;
        }
        return this.a.equals(((C1501Ol) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "Identifier{value=" + this.a + "}";
    }
}
