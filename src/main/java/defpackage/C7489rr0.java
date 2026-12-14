package defpackage;

/* JADX INFO: renamed from: rr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7489rr0 implements InterfaceC7757sr0 {
    public final String a;

    public C7489rr0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7489rr0) && AbstractC2894ag3.b(this.a, ((C7489rr0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Ok(state="), this.a, ")");
    }
}
