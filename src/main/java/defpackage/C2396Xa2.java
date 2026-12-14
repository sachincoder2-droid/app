package defpackage;

/* JADX INFO: renamed from: Xa2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2396Xa2 implements InterfaceC2604Za2 {
    public final String a;

    public C2396Xa2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2396Xa2) && AbstractC2894ag3.b(this.a, ((C2396Xa2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(words="), this.a, ")");
    }
}
