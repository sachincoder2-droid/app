package defpackage;

/* JADX INFO: renamed from: f6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4074f6 extends AbstractC5144j6 {
    public final EnumC4878i6 a;

    public C4074f6(EnumC4878i6 enumC4878i6) {
        this.a = enumC4878i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4074f6) && this.a == ((C4074f6) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotReady(why=" + this.a + ")";
    }
}
