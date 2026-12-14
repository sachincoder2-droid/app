package defpackage;

/* JADX INFO: renamed from: Wf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2312Wf2 extends AbstractC7797t03 {
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final C4513gj1 h;
    public final C7739sm2 i;
    public final boolean j;

    public C2312Wf2(String str, int i, String str2, String str3, String str4, C4513gj1 c4513gj1, C7739sm2 c7739sm2, boolean z) {
        this.c = str;
        this.d = i;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = c4513gj1;
        this.i = c7739sm2;
        this.j = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2312Wf2)) {
            return false;
        }
        C2312Wf2 c2312Wf2 = (C2312Wf2) obj;
        return AbstractC2894ag3.b(this.c, c2312Wf2.c) && this.d == c2312Wf2.d && AbstractC2894ag3.b(this.e, c2312Wf2.e) && AbstractC2894ag3.b(this.f, c2312Wf2.f) && AbstractC2894ag3.b(this.g, c2312Wf2.g) && AbstractC2894ag3.b(this.h, c2312Wf2.h) && AbstractC2894ag3.b(this.i, c2312Wf2.i) && this.j == c2312Wf2.j;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.d, this.c.hashCode() * 31, 31), this.e, 31), this.f, 31), this.g, 31);
        C4513gj1 c4513gj1 = this.h;
        return Boolean.hashCode(this.j) + ((this.i.hashCode() + ((iD + (c4513gj1 == null ? 0 : c4513gj1.hashCode())) * 31)) * 31);
    }

    public final int i() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(roomId=");
        sb.append(this.c);
        sb.append(", seq=");
        sb.append(this.d);
        sb.append(", moveJson=");
        sb.append(this.e);
        sb.append(", hash=");
        sb.append(this.f);
        sb.append(", turn=");
        sb.append(this.g);
        sb.append(", end=");
        sb.append(this.h);
        sb.append(", step=");
        sb.append(this.i);
        sb.append(", byMaya=");
        return PU1.e(sb, this.j, ")");
    }
}
