package defpackage;

/* JADX INFO: renamed from: rK2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7350rK2 implements InterfaceC8422vK2 {
    public final String a;
    public final String b;

    public C7350rK2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7350rK2)) {
            return false;
        }
        C7350rK2 c7350rK2 = (C7350rK2) obj;
        return AbstractC2894ag3.b(this.a, c7350rK2.a) && AbstractC2894ag3.b(this.b, c7350rK2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BuildFailed(url=");
        sb.append(this.a);
        sb.append(", log=");
        return NK.h(sb, this.b, ")");
    }
}
