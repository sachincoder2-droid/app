package defpackage;

/* JADX INFO: renamed from: Mn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1302Mn0 extends AbstractC1718Qn0 {
    public final int a;

    public C1302Mn0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1302Mn0) && this.a == ((C1302Mn0) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Downloading(pct="), this.a, ")");
    }
}
