package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DN0 implements InterfaceC1067Kg0 {
    public final float a;

    public DN0(float f) {
        this.a = f;
    }

    @Override // defpackage.InterfaceC1067Kg0
    public final float a(float f) {
        return f / this.a;
    }

    @Override // defpackage.InterfaceC1067Kg0
    public final float b(float f) {
        return f * this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DN0) && Float.compare(this.a, ((DN0) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC6494o8.m(new StringBuilder("LinearFontScaleConverter(fontScale="), this.a, ')');
    }
}
