package defpackage;

/* JADX INFO: renamed from: gb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4473gb1 {
    public final String a;
    public final String b;
    public final String c;

    public C4473gb1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4473gb1)) {
            return false;
        }
        C4473gb1 c4473gb1 = (C4473gb1) obj;
        return AbstractC2894ag3.b(this.a, c4473gb1.a) && AbstractC2894ag3.b(this.b, c4473gb1.b) && AbstractC2894ag3.b(this.c, c4473gb1.c);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Call(action=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", value=");
        return NK.h(sb, this.c, ")");
    }
}
