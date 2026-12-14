package defpackage;

/* JADX INFO: renamed from: Fw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0610Fw {
    public final EnumC0714Gw a;
    public final String b;

    public C0610Fw(EnumC0714Gw enumC0714Gw, String str) {
        this.a = enumC0714Gw;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0610Fw)) {
            return false;
        }
        C0610Fw c0610Fw = (C0610Fw) obj;
        return this.a == c0610Fw.a && AbstractC2894ag3.b(this.b, c0610Fw.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Heard(wish=");
        sb.append(this.a);
        sb.append(", rest=");
        return NK.h(sb, this.b, ")");
    }
}
