package defpackage;

/* JADX INFO: renamed from: iQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4965iQ2 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public C4965iQ2(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4965iQ2)) {
            return false;
        }
        C4965iQ2 c4965iQ2 = (C4965iQ2) obj;
        return this.a == c4965iQ2.a && this.b == c4965iQ2.b && this.c == c4965iQ2.c && this.d == c4965iQ2.d && this.e == c4965iQ2.e && this.f == c4965iQ2.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Facts(hotwordOn=");
        sb.append(this.a);
        sb.append(", modelsHeld=");
        sb.append(this.b);
        sb.append(", micGranted=");
        sb.append(this.c);
        sb.append(", batteryExempt=");
        sb.append(this.d);
        sb.append(", autostartScreen=");
        sb.append(this.e);
        sb.append(", assistantCard=");
        return PU1.e(sb, this.f, ")");
    }
}
