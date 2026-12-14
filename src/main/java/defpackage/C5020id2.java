package defpackage;

/* JADX INFO: renamed from: id2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5020id2 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;

    public C5020id2(int i, String str, String str2, String str3, String str4, String str5, boolean z) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = z;
    }

    public static C5020id2 a(C5020id2 c5020id2, String str, String str2, boolean z, int i) {
        String str3 = c5020id2.a;
        int i2 = c5020id2.b;
        String str4 = c5020id2.c;
        if ((i & 8) != 0) {
            str = c5020id2.d;
        }
        String str5 = str;
        String str6 = c5020id2.e;
        if ((i & 32) != 0) {
            str2 = c5020id2.f;
        }
        String str7 = str2;
        if ((i & 64) != 0) {
            z = c5020id2.g;
        }
        c5020id2.getClass();
        return new C5020id2(i2, str3, str4, str5, str6, str7, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5020id2)) {
            return false;
        }
        C5020id2 c5020id2 = (C5020id2) obj;
        return AbstractC2894ag3.b(this.a, c5020id2.a) && this.b == c5020id2.b && AbstractC2894ag3.b(this.c, c5020id2.c) && AbstractC2894ag3.b(this.d, c5020id2.d) && AbstractC2894ag3.b(this.e, c5020id2.e) && AbstractC2894ag3.b(this.f, c5020id2.f) && this.g == c5020id2.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmartChannel(deviceId=");
        sb.append(this.a);
        sb.append(", ch=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", label=");
        sb.append(this.d);
        sb.append(", room=");
        sb.append(this.e);
        sb.append(", lastState=");
        sb.append(this.f);
        sb.append(", enabled=");
        return PU1.e(sb, this.g, ")");
    }

    public /* synthetic */ C5020id2(int i, int i2, String str, String str2, String str3) {
        this(i, str, str2, "", "", (i2 & 32) != 0 ? "off" : str3, false);
    }
}
