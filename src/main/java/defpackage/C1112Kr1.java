package defpackage;

/* JADX INFO: renamed from: Kr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1112Kr1 implements InterfaceC1215Lr1 {
    public final String a;

    public C1112Kr1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1112Kr1) && AbstractC2894ag3.b(this.a, ((C1112Kr1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unavailable(reason="), this.a, ")");
    }
}
