package defpackage;

/* JADX INFO: renamed from: dJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3595dJ implements InterfaceC4130fJ {
    public final String a;
    public final String b;

    public C3595dJ(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3595dJ)) {
            return false;
        }
        C3595dJ c3595dJ = (C3595dJ) obj;
        return AbstractC2894ag3.b(this.a, c3595dJ.a) && AbstractC2894ag3.b(this.b, c3595dJ.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Build(request=");
        sb.append(this.a);
        sb.append(", said=");
        return NK.h(sb, this.b, ")");
    }
}
