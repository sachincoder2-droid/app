package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WZ {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public WZ(int i, boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WZ)) {
            return false;
        }
        WZ wz = (WZ) obj;
        return this.a == wz.a && this.b == wz.b && this.c == wz.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC7055qD2.i(AbstractC0707Gu0.j(1, AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31, this.c);
    }

    public WZ(int i) {
        this(1, true, true, (i & 4) != 0);
    }
}
