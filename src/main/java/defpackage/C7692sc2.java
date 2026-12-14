package defpackage;

/* JADX INFO: renamed from: sc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7692sc2 {
    public final boolean a;
    public final int b;
    public final String c;

    public C7692sc2(String str, int i, boolean z) {
        this.a = z;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7692sc2)) {
            return false;
        }
        C7692sc2 c7692sc2 = (C7692sc2) obj;
        return this.a == c7692sc2.a && this.b == c7692sc2.b && AbstractC2894ag3.b(this.c, c7692sc2.c);
    }

    public final int hashCode() {
        int iJ = AbstractC0707Gu0.j(this.b, Boolean.hashCode(this.a) * 31, 31);
        String str = this.c;
        return iJ + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Decision(sleep=");
        sb.append(this.a);
        sb.append(", why=");
        switch (this.b) {
            case 1:
                str = "ASKED";
                break;
            case 2:
                str = "TYPED";
                break;
            case 3:
                str = "ASKED_EARLIER";
                break;
            case 4:
                str = "ANSWERED_HER";
                break;
            case 5:
                str = "APP_ENDING";
                break;
            case 6:
                str = "WEAK_ONLY";
                break;
            case 7:
                str = "OTHER_WORDS";
                break;
            case 8:
                str = "NOISE";
                break;
            case 9:
                str = "NO_WORDS";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", words=");
        return NK.h(sb, this.c, ")");
    }
}
