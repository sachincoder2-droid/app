package defpackage;

/* JADX INFO: renamed from: yS0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9256yS0 extends AbstractC7188qi3 {
    public final int b;

    public C9256yS0(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9256yS0) && this.b == ((C9256yS0) obj).b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b);
    }

    public final String toString() {
        return "Rules(why=" + AbstractC7896tN0.r(this.b) + ")";
    }
}
