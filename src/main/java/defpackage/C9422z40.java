package defpackage;

/* JADX INFO: renamed from: z40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9422z40 extends S53 {
    public final int c;

    public C9422z40(int i) {
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9422z40) && this.c == ((C9422z40) obj).c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Ambiguous(hits="), this.c, ")");
    }
}
