package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GY1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public GY1(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GY1)) {
            return false;
        }
        GY1 gy1 = (GY1) obj;
        return AbstractC2894ag3.b(this.a, gy1.a) && AbstractC2894ag3.b(this.b, gy1.b) && AbstractC2894ag3.b(this.c, gy1.c) && AbstractC2894ag3.b(this.d, gy1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Scene(time=");
        sb.append(this.a);
        sb.append(", visual=");
        sb.append(this.b);
        sb.append(", onScreen=");
        sb.append(this.c);
        sb.append(", voiceover=");
        return NK.h(sb, this.d, ")");
    }
}
