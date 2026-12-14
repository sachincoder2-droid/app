package defpackage;

/* JADX INFO: renamed from: nr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6420nr2 {
    public final String a;
    public final int b;
    public final int c;

    public C6420nr2(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6420nr2)) {
            return false;
        }
        C6420nr2 c6420nr2 = (C6420nr2) obj;
        return AbstractC2894ag3.b(this.a, c6420nr2.a) && this.b == c6420nr2.b && this.c == c6420nr2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemIdInfo(workSpecId=");
        sb.append(this.a);
        sb.append(", generation=");
        sb.append(this.b);
        sb.append(", systemId=");
        return AbstractC3708dj.k(sb, this.c, ')');
    }
}
