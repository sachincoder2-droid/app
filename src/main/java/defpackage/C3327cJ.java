package defpackage;

/* JADX INFO: renamed from: cJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3327cJ implements InterfaceC4130fJ {
    public final String a;

    public C3327cJ(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3327cJ) && AbstractC2894ag3.b(this.a, ((C3327cJ) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Answer(text="), this.a, ")");
    }
}
