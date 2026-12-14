package defpackage;

/* JADX INFO: renamed from: aR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2825aR0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public /* synthetic */ C2825aR0(boolean z) {
        this(z, false, false, false, false, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2825aR0)) {
            return false;
        }
        C2825aR0 c2825aR0 = (C2825aR0) obj;
        return this.a == c2825aR0.a && this.b == c2825aR0.b && this.c == c2825aR0.c && this.d == c2825aR0.d && this.e == c2825aR0.e && this.f == c2825aR0.f && this.g == c2825aR0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Evidence(enabled=");
        sb.append(this.a);
        sb.append(", locked=");
        sb.append(this.b);
        sb.append(", inAppSession=");
        sb.append(this.c);
        sb.append(", uiUnlockedRecently=");
        sb.append(this.d);
        sb.append(", voiceOwner=");
        sb.append(this.e);
        sb.append(", fingerRecently=");
        sb.append(this.f);
        sb.append(", ownersScheduledRun=");
        return PU1.e(sb, this.g, ")");
    }

    public C2825aR0(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
    }
}
