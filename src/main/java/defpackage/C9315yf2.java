package defpackage;

/* JADX INFO: renamed from: yf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9315yf2 extends AbstractC6726p03 {
    public final int b;

    public C9315yf2(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9315yf2) && this.b == ((C9315yf2) obj).b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b);
    }

    public final String toString() {
        return "Rules(why=" + AbstractC2868ab2.j(this.b) + ")";
    }
}
