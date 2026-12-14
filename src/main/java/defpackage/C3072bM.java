package defpackage;

/* JADX INFO: renamed from: bM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3072bM implements InterfaceC3874eM {
    public final String a;

    public C3072bM(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3072bM) && AbstractC2894ag3.b(this.a, ((C3072bM) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Ok(text="), this.a, ")");
    }
}
