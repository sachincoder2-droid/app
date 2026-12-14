package defpackage;

/* JADX INFO: renamed from: zh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9591zh0 {
    public final EnumC0135Bh0 a;
    public final String b;

    public /* synthetic */ C9591zh0(EnumC0135Bh0 enumC0135Bh0) {
        this(enumC0135Bh0, "");
    }

    public final String a() {
        EnumC0135Bh0 enumC0135Bh0 = EnumC0135Bh0.X;
        EnumC0135Bh0 enumC0135Bh1 = this.a;
        if (enumC0135Bh1 == enumC0135Bh0) {
            String str = this.b;
            if (str.length() > 0) {
                return AbstractC3708dj.j(str, " kholne wala kaam");
            }
        }
        return enumC0135Bh1.P;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9591zh0)) {
            return false;
        }
        C9591zh0 c9591zh0 = (C9591zh0) obj;
        return this.a == c9591zh0.a && AbstractC2894ag3.b(this.b, c9591zh0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ask(thing=");
        sb.append(this.a);
        sb.append(", app=");
        return NK.h(sb, this.b, ")");
    }

    public C9591zh0(EnumC0135Bh0 enumC0135Bh0, String str) {
        this.a = enumC0135Bh0;
        this.b = str;
    }
}
