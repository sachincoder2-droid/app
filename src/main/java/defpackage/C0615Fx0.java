package defpackage;

/* JADX INFO: renamed from: Fx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0615Fx0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;

    public C0615Fx0(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
    }

    public final String a() {
        String string = AbstractC5868ln2.s0(this.f).toString();
        if (!AbstractC8011tn2.o(string)) {
            return string;
        }
        String str = this.c;
        int iHashCode = str.hashCode();
        if (iHashCode != -1960875454) {
            if (iHashCode != -1249537483) {
                if (iHashCode == -1033557701 && str.equals("nvidia")) {
                    return "black-forest-labs/flux.1-dev";
                }
            } else if (str.equals("gemini")) {
                return "gemini-2.5-flash-image";
            }
        } else if (str.equals("pollinations")) {
            return "flux";
        }
        return "gpt-image-1";
    }

    public final boolean b() {
        String str = this.c;
        int iHashCode = str.hashCode();
        String str2 = this.e;
        if (iHashCode != -1960875454) {
            if (iHashCode != -1249537483) {
                if (iHashCode == -1033557701 && str.equals("nvidia")) {
                    if (AbstractC8011tn2.o(str2)) {
                        return false;
                    }
                }
            } else if (str.equals("gemini")) {
                if (AbstractC8011tn2.o(str2)) {
                    return false;
                }
            }
            return true;
        }
        if (str.equals("pollinations")) {
            return false;
        }
        if (!(!AbstractC8011tn2.o(this.d)) || !(!AbstractC8011tn2.o(str2))) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0615Fx0)) {
            return false;
        }
        C0615Fx0 c0615Fx0 = (C0615Fx0) obj;
        return AbstractC2894ag3.b(this.a, c0615Fx0.a) && AbstractC2894ag3.b(this.b, c0615Fx0.b) && AbstractC2894ag3.b(this.c, c0615Fx0.c) && AbstractC2894ag3.b(this.d, c0615Fx0.d) && AbstractC2894ag3.b(this.e, c0615Fx0.e) && AbstractC2894ag3.b(this.f, c0615Fx0.f) && this.g == c0615Fx0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageProvider(id=");
        sb.append(this.a);
        sb.append(", tag=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", baseUrl=");
        sb.append(this.d);
        sb.append(", apiKey=");
        sb.append(this.e);
        sb.append(", model=");
        sb.append(this.f);
        sb.append(", enabled=");
        return PU1.e(sb, this.g, ")");
    }
}
