package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class T10 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public T10(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final String a() {
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = true;
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
                z = false;
            } else if (!z) {
                sb.append(' ');
                z = true;
            }
        }
        return AbstractC6494o8.l(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T10)) {
            return false;
        }
        T10 t10 = (T10) obj;
        return AbstractC2894ag3.b(this.a, t10.a) && AbstractC2894ag3.b(this.b, t10.b) && AbstractC2894ag3.b(this.c, t10.c) && AbstractC2894ag3.b(this.d, t10.d) && AbstractC2894ag3.b(this.e, t10.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(recipient=");
        sb.append(this.a);
        sb.append(", about=");
        sb.append(this.b);
        sb.append(", tone=");
        sb.append(this.c);
        sb.append(", length=");
        sb.append(this.d);
        sb.append(", language=");
        return NK.h(sb, this.e, ")");
    }
}
