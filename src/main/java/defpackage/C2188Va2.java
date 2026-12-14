package defpackage;

/* JADX INFO: renamed from: Va2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2188Va2 implements InterfaceC2604Za2 {
    public final String a;

    public C2188Va2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2188Va2) && AbstractC2894ag3.b(this.a, ((C2188Va2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("CouldNotAsk(words="), this.a, ")");
    }
}
