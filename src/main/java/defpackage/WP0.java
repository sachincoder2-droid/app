package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WP0 implements XP0 {
    public final int a;

    public WP0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WP0) && this.a == ((WP0) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Refused(why=" + AbstractC7896tN0.q(this.a) + ")";
    }
}
