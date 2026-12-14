package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EB2 {
    public final String a;
    public final int b;
    public final String c;

    public EB2(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EB2)) {
            return false;
        }
        EB2 eb2 = (EB2) obj;
        return AbstractC2894ag3.b(this.a, eb2.a) && this.b == eb2.b && AbstractC2894ag3.b(this.c, eb2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Entry(name=");
        sb.append(this.a);
        sb.append(", reason=");
        switch (this.b) {
            case 1:
                str = "SAFETY";
                break;
            case 2:
                str = "STOP_VERB";
                break;
            case 3:
                str = "PERSONA";
                break;
            case 4:
                str = "MULTILINE";
                break;
            case 5:
                str = "COMPOSABLE";
                break;
            case 6:
                str = "DAILY";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", note=");
        return NK.h(sb, this.c, ")");
    }
}
