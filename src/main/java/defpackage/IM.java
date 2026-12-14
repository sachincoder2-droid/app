package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IM implements InterfaceC7578sA2 {
    public final long a;

    public IM(long j) {
        this.a = j;
        if (j == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.".toString());
        }
    }

    @Override // defpackage.InterfaceC7578sA2
    public final long a() {
        return this.a;
    }

    @Override // defpackage.InterfaceC7578sA2
    public final AbstractC8032tt b() {
        return null;
    }

    @Override // defpackage.InterfaceC7578sA2
    public final float c() {
        return C8427vM.d(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IM) && C8427vM.c(this.a, ((IM) obj).a);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C8427vM.i(this.a)) + ')';
    }
}
