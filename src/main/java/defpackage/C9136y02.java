package defpackage;

/* JADX INFO: renamed from: y02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9136y02 {
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;

    public C9136y02(int i, String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder("TOPIC: ");
        sb.append(this.a);
        sb.append("\nLENGTH: ");
        int i = this.c;
        sb.append(i);
        sb.append(" minutes (~");
        sb.append(AbstractC9316yf3.i(i, 1, 30) * 140);
        sb.append(" spoken words)\n");
        String str = this.b;
        if (!AbstractC8011tn2.o(str)) {
            sb.append("AUDIENCE / STYLE: ");
            sb.append(str);
            sb.append('\n');
        }
        String str2 = this.d;
        if (!AbstractC8011tn2.o(str2)) {
            sb.append("TONE: ");
            sb.append(str2);
            sb.append('\n');
        }
        sb.append("LANGUAGE: ");
        sb.append(this.e);
        sb.append('\n');
        String str3 = this.f;
        if (!AbstractC8011tn2.o(str3)) {
            sb.append("ALSO ASKED FOR: ");
            sb.append(str3);
            sb.append('\n');
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9136y02)) {
            return false;
        }
        C9136y02 c9136y02 = (C9136y02) obj;
        return AbstractC2894ag3.b(this.a, c9136y02.a) && AbstractC2894ag3.b(this.b, c9136y02.b) && this.c == c9136y02.c && AbstractC2894ag3.b(this.d, c9136y02.d) && AbstractC2894ag3.b(this.e, c9136y02.e) && AbstractC2894ag3.b(this.f, c9136y02.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScriptBrief(topic=");
        sb.append(this.a);
        sb.append(", audience=");
        sb.append(this.b);
        sb.append(", minutes=");
        sb.append(this.c);
        sb.append(", tone=");
        sb.append(this.d);
        sb.append(", language=");
        sb.append(this.e);
        sb.append(", extra=");
        return NK.h(sb, this.f, ")");
    }
}
