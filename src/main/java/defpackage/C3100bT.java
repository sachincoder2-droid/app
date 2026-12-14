package defpackage;

/* JADX INFO: renamed from: bT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3100bT extends AbstractC9331yi3 {
    public final XS a;

    public C3100bT(XS xs) {
        this.a = xs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3100bT) && AbstractC2894ag3.b(this.a, ((C3100bT) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "One(item=" + this.a + ")";
    }
}
