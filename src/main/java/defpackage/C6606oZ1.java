package defpackage;

/* JADX INFO: renamed from: oZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6606oZ1 {
    public final int a;
    public final int b;

    public C6606oZ1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6606oZ1)) {
            return false;
        }
        C6606oZ1 c6606oZ1 = (C6606oZ1) obj;
        return this.a == c6606oZ1.a && this.b == c6606oZ1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Window(fromMin=");
        sb.append(this.a);
        sb.append(", toMin=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
