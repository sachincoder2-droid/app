package defpackage;

/* JADX INFO: renamed from: gk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4517gk1 {
    public final C4249fk1 a;

    public final boolean equals(Object obj) {
        if (obj instanceof C4517gk1) {
            return AbstractC2894ag3.b(this.a, ((C4517gk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.a + ')';
    }
}
