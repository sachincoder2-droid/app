package defpackage;

/* JADX INFO: renamed from: wE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8666wE2 extends AbstractC9470zE2 {
    public final EnumC0323Dc0 a;
    public final String b;
    public final String c;

    public C8666wE2(EnumC0323Dc0 enumC0323Dc0, String str, String str2) {
        this.a = enumC0323Dc0;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8666wE2)) {
            return false;
        }
        C8666wE2 c8666wE2 = (C8666wE2) obj;
        return this.a == c8666wE2.a && AbstractC2894ag3.b(this.b, c8666wE2.b) && AbstractC2894ag3.b(this.c, c8666wE2.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(why=");
        sb.append(this.a);
        sb.append(", fileId=");
        sb.append(this.b);
        sb.append(", detail=");
        return NK.h(sb, this.c, ")");
    }

    public /* synthetic */ C8666wE2(EnumC0323Dc0 enumC0323Dc0, String str, String str2, int i) {
        this(enumC0323Dc0, (i & 2) != 0 ? null : str, (i & 4) != 0 ? "" : str2);
    }
}
