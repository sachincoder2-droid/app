package defpackage;

/* JADX INFO: renamed from: Wu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2371Wu1 {
    public final int a;
    public final int b;

    public AbstractC2371Wu1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public abstract void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ);

    public String b(int i) {
        return "IntParameter(" + i + ')';
    }

    public String c(int i) {
        return "ObjectParameter(" + i + ')';
    }

    public final String toString() {
        String strB = DQ1.a(getClass()).b();
        return strB == null ? "" : strB;
    }

    public /* synthetic */ AbstractC2371Wu1(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
