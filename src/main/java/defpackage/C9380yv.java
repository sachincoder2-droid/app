package defpackage;

/* JADX INFO: renamed from: yv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9380yv extends Df3 {
    public final C9112xv b;

    public C9380yv(C9112xv c9112xv) {
        this.b = c9112xv;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9380yv) && AbstractC2894ag3.b(this.b, ((C9380yv) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Drop(seen=" + this.b + ")";
    }
}
