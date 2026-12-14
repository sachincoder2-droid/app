package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DL1 {
    public final String a;
    public final String b;
    public final long c;

    public DL1(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DL1)) {
            return false;
        }
        DL1 dl1 = (DL1) obj;
        return AbstractC2894ag3.b(this.a, dl1.a) && AbstractC2894ag3.b(this.b, dl1.b) && this.c == dl1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Past(value=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
