package defpackage;

/* JADX INFO: renamed from: Tm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2028Tm2 {
    public final EnumC2132Um2 a;
    public final int b;
    public final int c;
    public final String d;

    public C2028Tm2(EnumC2132Um2 enumC2132Um2, int i, int i2, String str, int i3) {
        i2 = (i3 & 4) != 0 ? 0 : i2;
        str = (i3 & 8) != 0 ? null : str;
        this.a = enumC2132Um2;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2028Tm2)) {
            return false;
        }
        C2028Tm2 c2028Tm2 = (C2028Tm2) obj;
        return this.a == c2028Tm2.a && this.b == c2028Tm2.b && this.c == c2028Tm2.c && AbstractC2894ag3.b(this.d, c2028Tm2.d);
    }

    public final int hashCode() {
        EnumC2132Um2 enumC2132Um2 = this.a;
        int iHashCode = (enumC2132Um2 == null ? 0 : enumC2132Um2.hashCode()) * 31;
        int i = this.b;
        int iQ = AbstractC0707Gu0.q(this.c, (iHashCode + (i == 0 ? 0 : AbstractC0094Ax.C(i))) * 31, 31);
        String str = this.d;
        return iQ + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Reading(theme=");
        sb.append(this.a);
        sb.append(", skip=");
        switch (this.b) {
            case 1:
                str = "NO_WORDS";
                break;
            case 2:
                str = "NO_STORY_ASK";
                break;
            case 3:
                str = "REFUSED";
                break;
            case 4:
                str = "NO_THEME";
                break;
            case 5:
                str = "MIXED";
                break;
            case 6:
                str = "OTHER_WORDS";
                break;
            case 7:
                str = "ABOUT_DIFFERS";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", left=");
        sb.append(this.c);
        sb.append(", refusedBy=");
        return NK.h(sb, this.d, ")");
    }
}
