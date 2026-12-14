package defpackage;

/* JADX INFO: renamed from: jT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5241jT0 extends AbstractC9331yi3 {
    public final int a;

    public C5241jT0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5241jT0) && this.a == ((C5241jT0) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Refused(why=" + AbstractC7896tN0.r(this.a) + ")";
    }
}
