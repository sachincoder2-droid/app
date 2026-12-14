package defpackage;

/* JADX INFO: renamed from: tS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7915tS {
    public final String a;
    public final String b;
    public final String c;

    public C7915tS(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7915tS)) {
            return false;
        }
        C7915tS c7915tS = (C7915tS) obj;
        return AbstractC2894ag3.b(this.a, c7915tS.a) && AbstractC2894ag3.b(this.b, c7915tS.b) && AbstractC2894ag3.b(this.c, c7915tS.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(name=");
        sb.append(this.a);
        sb.append(", address=");
        sb.append(this.b);
        sb.append(", label=");
        return NK.h(sb, this.c, ")");
    }
}
