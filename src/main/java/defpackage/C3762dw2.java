package defpackage;

/* JADX INFO: renamed from: dw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3762dw2 {
    public final String a;
    public final String b;

    public C3762dw2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3762dw2)) {
            return false;
        }
        C3762dw2 c3762dw2 = (C3762dw2) obj;
        return AbstractC2894ag3.b(this.a, c3762dw2.a) && AbstractC2894ag3.b(this.b, c3762dw2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chat(id=");
        sb.append(this.a);
        sb.append(", name=");
        return NK.h(sb, this.b, ")");
    }
}
