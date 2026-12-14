package defpackage;

/* JADX INFO: renamed from: pS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6847pS2 extends AbstractC7382rS2 {
    public final String a;
    public final boolean b;
    public final String c;

    public C6847pS2(String str, String str2, boolean z) {
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6847pS2)) {
            return false;
        }
        C6847pS2 c6847pS2 = (C6847pS2) obj;
        return AbstractC2894ag3.b(this.a, c6847pS2.a) && this.b == c6847pS2.b && AbstractC2894ag3.b(this.c, c6847pS2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(text=");
        sb.append(this.a);
        sb.append(", truncated=");
        sb.append(this.b);
        sb.append(", contentType=");
        return NK.h(sb, this.c, ")");
    }
}
