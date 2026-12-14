package defpackage;

/* JADX INFO: renamed from: lH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5728lH {
    public final String a;
    public final String b;
    public final EnumC5192jH c;
    public final EnumC5996mH d;
    public final long e;
    public final String f;

    public C5728lH(String str, String str2, EnumC5192jH enumC5192jH, EnumC5996mH enumC5996mH, long j, String str3) {
        this.a = str;
        this.b = str2;
        this.c = enumC5192jH;
        this.d = enumC5996mH;
        this.e = j;
        this.f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5728lH)) {
            return false;
        }
        C5728lH c5728lH = (C5728lH) obj;
        return AbstractC2894ag3.b(this.a, c5728lH.a) && AbstractC2894ag3.b(this.b, c5728lH.b) && this.c == c5728lH.c && this.d == c5728lH.d && this.e == c5728lH.e && AbstractC2894ag3.b(this.f, c5728lH.f);
    }

    public final int hashCode() {
        int iB = PU1.b(this.e, (this.d.hashCode() + ((this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31)) * 31)) * 31, 31);
        String str = this.f;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(callId=");
        sb.append(this.a);
        sb.append(", tool=");
        sb.append(this.b);
        sb.append(", family=");
        sb.append(this.c);
        sb.append(", kind=");
        sb.append(this.d);
        sb.append(", at=");
        sb.append(this.e);
        sb.append(", detail=");
        return NK.h(sb, this.f, ")");
    }
}
