package defpackage;

/* JADX INFO: renamed from: Ht2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0809Ht2 extends R73 {
    public final int a;
    public final int b;

    public C0809Ht2(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0809Ht2)) {
            return false;
        }
        C0809Ht2 c0809Ht2 = (C0809Ht2) obj;
        return this.a == c0809Ht2.a && this.b == c0809Ht2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(versionMin=");
        sb.append(this.a);
        sb.append(", versionMax=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
