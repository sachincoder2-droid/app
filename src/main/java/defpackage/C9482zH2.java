package defpackage;

/* JADX INFO: renamed from: zH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9482zH2 extends AH2 {
    public final int a;

    public C9482zH2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9482zH2) && this.a == ((C9482zH2) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "Unreachable(cause=" + AbstractC7055qD2.y(this.a) + ")";
    }
}
