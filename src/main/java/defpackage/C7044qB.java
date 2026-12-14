package defpackage;

/* JADX INFO: renamed from: qB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7044qB extends AbstractC9321yg3 {
    public final int a;

    public C7044qB(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7044qB) && this.a == ((C7044qB) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Rules(why=" + AbstractC1329Mu.t(this.a) + ")";
    }
}
