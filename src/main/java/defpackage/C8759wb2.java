package defpackage;

/* JADX INFO: renamed from: wb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8759wb2 implements InterfaceC9027xb2 {
    public final String a;
    public final String b;

    public C8759wb2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8759wb2)) {
            return false;
        }
        C8759wb2 c8759wb2 = (C8759wb2) obj;
        return AbstractC2894ag3.b(this.a, c8759wb2.a) && AbstractC2894ag3.b(this.b, c8759wb2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Running(project=");
        sb.append(this.a);
        sb.append(", name=");
        return NK.h(sb, this.b, ")");
    }
}
