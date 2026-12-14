package defpackage;

/* JADX INFO: renamed from: Xf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2416Xf2 extends AbstractC7797t03 {
    public final int c;

    public C2416Xf2(int i) {
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2416Xf2) && this.c == ((C2416Xf2) obj).c;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.c);
    }

    public final String toString() {
        return "Refused(why=" + AbstractC2868ab2.j(this.c) + ")";
    }
}
