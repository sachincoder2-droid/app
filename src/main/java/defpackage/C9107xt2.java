package defpackage;

/* JADX INFO: renamed from: xt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9107xt2 extends N73 {
    public final int b;

    public C9107xt2(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9107xt2) && this.b == ((C9107xt2) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Unknown(sw="), this.b, ")");
    }
}
