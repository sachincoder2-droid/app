package defpackage;

/* JADX INFO: renamed from: ml, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6125ml extends AbstractC5550kc3 {
    public final int a;

    public C6125ml(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6125ml) && this.a == ((C6125ml) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Skip(reason=" + AbstractC3708dj.t(this.a) + ")";
    }
}
