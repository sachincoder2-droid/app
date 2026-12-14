package defpackage;

/* JADX INFO: renamed from: tt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8035tt2 extends N73 {
    public final int b;

    public C8035tt2(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8035tt2) && this.b == ((C8035tt2) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Malformed(sw="), this.b, ")");
    }
}
