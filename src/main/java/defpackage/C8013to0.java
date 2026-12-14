package defpackage;

/* JADX INFO: renamed from: to0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8013to0 {
    public final String a;
    public final String b;

    public C8013to0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8013to0)) {
            return false;
        }
        C8013to0 c8013to0 = (C8013to0) obj;
        return AbstractC2894ag3.b(this.a, c8013to0.a) && AbstractC2894ag3.b(this.b, c8013to0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GzGameChoice(key=");
        sb.append(this.a);
        sb.append(", label=");
        return NK.h(sb, this.b, ")");
    }
}
