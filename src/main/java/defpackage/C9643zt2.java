package defpackage;

/* JADX INFO: renamed from: zt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9643zt2 extends P73 {
    public final int b;

    public C9643zt2(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9643zt2) && this.b == ((C9643zt2) obj).b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b);
    }

    public final String toString() {
        return "CannotReceive(why=" + AbstractC2951au1.m(this.b) + ")";
    }
}
