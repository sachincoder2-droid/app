package defpackage;

/* JADX INFO: renamed from: vt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8568vt implements InterfaceC7578sA2 {
    public final AbstractC9449z92 a;
    public final float b;

    public C8568vt(AbstractC9449z92 abstractC9449z92, float f) {
        this.a = abstractC9449z92;
        this.b = f;
    }

    @Override // defpackage.InterfaceC7578sA2
    public final long a() {
        int i = C8427vM.i;
        return C8427vM.h;
    }

    @Override // defpackage.InterfaceC7578sA2
    public final AbstractC8032tt b() {
        return this.a;
    }

    @Override // defpackage.InterfaceC7578sA2
    public final float c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8568vt)) {
            return false;
        }
        C8568vt c8568vt = (C8568vt) obj;
        return AbstractC2894ag3.b(this.a, c8568vt.a) && Float.compare(this.b, c8568vt.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.a);
        sb.append(", alpha=");
        return AbstractC6494o8.m(sb, this.b, ')');
    }
}
