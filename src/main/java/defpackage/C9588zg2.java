package defpackage;

/* JADX INFO: renamed from: zg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9588zg2 implements T30 {
    public final int a;

    public C9588zg2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C9588zg2) && ((C9588zg2) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a;
    }

    @Override // defpackage.InterfaceC9302yd
    public final InterfaceC4405gK2 a(UF2 uf2) {
        return new C3731dp(this.a);
    }
}
