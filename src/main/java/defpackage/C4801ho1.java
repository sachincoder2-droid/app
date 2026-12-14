package defpackage;

/* JADX INFO: renamed from: ho1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4801ho1 {
    public final boolean a;
    public final String b;
    public final boolean c;
    public final String d;

    public C4801ho1(String str, String str2, boolean z, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4801ho1)) {
            return false;
        }
        C4801ho1 c4801ho1 = (C4801ho1) obj;
        return this.a == c4801ho1.a && AbstractC2894ag3.b(this.b, c4801ho1.b) && this.c == c4801ho1.c && AbstractC2894ag3.b(this.d, c4801ho1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC7055qD2.i(AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotesDelivery(ok=");
        sb.append(this.a);
        sb.append(", app=");
        sb.append(this.b);
        sb.append(", watched=");
        sb.append(this.c);
        sb.append(", detail=");
        return NK.h(sb, this.d, ")");
    }
}
