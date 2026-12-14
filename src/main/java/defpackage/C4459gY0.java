package defpackage;

/* JADX INFO: renamed from: gY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4459gY0 extends AbstractC6065mY0 {
    public final String a;
    public final int b;
    public final String c;

    public C4459gY0(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4459gY0)) {
            return false;
        }
        C4459gY0 c4459gY0 = (C4459gY0) obj;
        return AbstractC2894ag3.b(this.a, c4459gY0.a) && this.b == c4459gY0.b && AbstractC2894ag3.b(this.c, c4459gY0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Failed(game=");
        sb.append(this.a);
        sb.append(", why=");
        switch (this.b) {
            case 1:
                str = "UNSUPPORTED";
                break;
            case 2:
                str = "GAME";
                break;
            case 3:
                str = "IN_ROOM";
                break;
            case 4:
                str = "OFFLINE";
                break;
            case 5:
                str = "NO_ANSWER";
                break;
            case 6:
                str = "DROPPED";
                break;
            case 7:
                str = "RATE_LIMITED";
                break;
            case 8:
                str = "LICENCE";
                break;
            case 9:
                str = "REFUSED";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", detail=");
        return NK.h(sb, this.c, ")");
    }

    public /* synthetic */ C4459gY0(String str, int i) {
        this(str, i, "");
    }
}
