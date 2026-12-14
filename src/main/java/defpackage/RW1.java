package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class RW1 {
    public static final QW1 a = a();

    public static final QW1 a() {
        C5974mB1 c5974mB1 = new C5974mB1(50);
        return new QW1(c5974mB1, c5974mB1, c5974mB1, c5974mB1);
    }

    public static final QW1 b(float f) {
        L10 l10 = new L10(f);
        return new QW1(l10, l10, l10, l10);
    }

    public static final QW1 c(float f, float f2, float f3, float f4) {
        return new QW1(new L10(f), new L10(f2), new L10(f3), new L10(f4));
    }
}
