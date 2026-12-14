package defpackage;

/* JADX INFO: renamed from: iv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5096iv2 extends AbstractC6168mv2 {
    public final int a;

    public C5096iv2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5096iv2) && this.a == ((C5096iv2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Preparing(fileCount="), this.a, ")");
    }
}
