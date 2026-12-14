package defpackage;

/* JADX INFO: renamed from: sL2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7622sL2 {
    public final int a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;
    public final long h;

    public C7622sL2(int i, String str, boolean z, boolean z2, int i2, String str2, long j, long j2) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = i2;
        this.f = str2;
        this.g = j;
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7622sL2)) {
            return false;
        }
        C7622sL2 c7622sL2 = (C7622sL2) obj;
        return this.a == c7622sL2.a && AbstractC2894ag3.b(this.b, c7622sL2.b) && this.c == c7622sL2.c && this.d == c7622sL2.d && this.e == c7622sL2.e && AbstractC2894ag3.b(this.f, c7622sL2.f) && this.g == c7622sL2.g && this.h == c7622sL2.h;
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.e, AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31), 31, this.c), 31, this.d), 31);
        String str = this.f;
        return Long.hashCode(this.h) + PU1.b(this.g, (iQ + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Close(code=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", afterSetup=");
        sb.append(this.c);
        sb.append(", coverageSent=");
        sb.append(this.d);
        sb.append(", frames=");
        sb.append(this.e);
        sb.append(", lastTurnKind=");
        sb.append(this.f);
        sb.append(", sinceTurnMs=");
        sb.append(this.g);
        sb.append(", at=");
        return AbstractC3708dj.i(this.h, ")", sb);
    }
}
