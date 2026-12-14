package defpackage;

/* JADX INFO: renamed from: aJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2792aJ {
    public final String a;
    public final String b;
    public final String c;

    public C2792aJ(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2792aJ)) {
            return false;
        }
        C2792aJ c2792aJ = (C2792aJ) obj;
        return AbstractC2894ag3.b(this.a, c2792aJ.a) && AbstractC2894ag3.b(this.b, c2792aJ.b) && AbstractC2894ag3.b(this.c, c2792aJ.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Attachment(name=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", imageB64=");
        return NK.h(sb, this.c, ")");
    }
}
