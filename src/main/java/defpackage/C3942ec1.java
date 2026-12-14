package defpackage;

import java.util.List;

/* JADX INFO: renamed from: ec1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3942ec1 implements InterfaceC6084mc1 {
    public final String a;
    public final List b;

    public C3942ec1(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3942ec1)) {
            return false;
        }
        C3942ec1 c3942ec1 = (C3942ec1) obj;
        return AbstractC2894ag3.b(this.a, c3942ec1.a) && AbstractC2894ag3.b(this.b, c3942ec1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NameTaken(name=" + this.a + ", suggestions=" + this.b + ")";
    }
}
