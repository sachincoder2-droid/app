package defpackage;

/* JADX INFO: renamed from: nr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6419nr1 implements InterfaceC6955pr1 {
    public final C5347jr1 a;

    public C6419nr1(C5347jr1 c5347jr1) {
        this.a = c5347jr1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6419nr1) && AbstractC2894ag3.b(this.a, ((C6419nr1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(audio=" + this.a + ")";
    }
}
