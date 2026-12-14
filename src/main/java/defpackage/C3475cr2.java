package defpackage;

/* JADX INFO: renamed from: cr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3475cr2 {
    public final int a;
    public final int b;
    public final int c;

    public C3475cr2(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3475cr2)) {
            return false;
        }
        C3475cr2 c3475cr2 = (C3475cr2) obj;
        return this.a == c3475cr2.a && this.b == c3475cr2.b && this.c == c3475cr2.c;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.c) + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Token(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", kind=");
        switch (this.c) {
            case 1:
                str = "KEYWORD";
                break;
            case 2:
                str = "TYPE";
                break;
            case 3:
                str = "STRING";
                break;
            case 4:
                str = "NUMBER";
                break;
            case 5:
                str = "COMMENT";
                break;
            case 6:
                str = "TAG";
                break;
            case 7:
                str = "ATTR";
                break;
            case 8:
                str = "HEADING";
                break;
            case 9:
                str = "CODE";
                break;
            case 10:
                str = "PUNCT";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
