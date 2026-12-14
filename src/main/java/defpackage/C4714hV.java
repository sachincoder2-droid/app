package defpackage;

/* JADX INFO: renamed from: hV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4714hV {
    public final String a;
    public final String b;

    public C4714hV(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4714hV)) {
            return false;
        }
        C4714hV c4714hV = (C4714hV) obj;
        return AbstractC2894ag3.b(this.a, c4714hV.a) && AbstractC2894ag3.b(this.b, c4714hV.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CountryOption(dialCode=");
        sb.append(this.a);
        sb.append(", label=");
        return NK.h(sb, this.b, ")");
    }
}
