package defpackage;

/* JADX INFO: renamed from: Vc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2196Vc2 implements InterfaceC2300Wc2 {
    public final String a;

    public C2196Vc2(String str) {
        this.a = str;
    }

    @Override // defpackage.InterfaceC2300Wc2
    public final String a() {
        return PU0.j(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2196Vc2) && AbstractC2894ag3.b(this.a, ((C2196Vc2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Word(roman="), this.a, ")");
    }
}
