package defpackage;

/* JADX INFO: renamed from: mZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6070mZ1 {
    public final int a;
    public final int b;
    public final boolean c;

    public C6070mZ1(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6070mZ1)) {
            return false;
        }
        C6070mZ1 c6070mZ1 = (C6070mZ1) obj;
        return this.a == c6070mZ1.a && this.b == c6070mZ1.b && this.c == c6070mZ1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Clock(hour=");
        sb.append(this.a);
        sb.append(", minute=");
        sb.append(this.b);
        sb.append(", explicit=");
        return PU1.e(sb, this.c, ")");
    }
}
