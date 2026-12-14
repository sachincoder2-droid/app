package defpackage;

/* JADX INFO: renamed from: sH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7605sH1 extends AbstractC3944ec3 {
    public final String a;
    public final String b;
    public final String c;

    public C7605sH1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7605sH1)) {
            return false;
        }
        C7605sH1 c7605sH1 = (C7605sH1) obj;
        return AbstractC2894ag3.b(this.a, c7605sH1.a) && AbstractC2894ag3.b(this.b, c7605sH1.b) && AbstractC2894ag3.b(this.c, c7605sH1.c);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InviteStatusChanged(invite=");
        sb.append(this.a);
        sb.append(", status=");
        sb.append(this.b);
        sb.append(", room=");
        return NK.h(sb, this.c, ")");
    }
}
