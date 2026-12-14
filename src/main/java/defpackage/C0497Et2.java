package defpackage;

/* JADX INFO: renamed from: Et2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0497Et2 extends R73 {
    public final int a;

    public C0497Et2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0497Et2) && this.a == ((C0497Et2) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "CannotReceive(why=" + AbstractC2951au1.m(this.a) + ")";
    }
}
