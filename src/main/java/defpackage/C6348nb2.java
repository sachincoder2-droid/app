package defpackage;

/* JADX INFO: renamed from: nb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6348nb2 implements InterfaceC6884pb2 {
    public final int a;

    public C6348nb2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6348nb2) && this.a == ((C6348nb2) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Unreachable(cause=" + AbstractC6494o8.u(this.a) + ")";
    }
}
