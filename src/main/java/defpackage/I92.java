package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class I92 {
    public static final C7204qm2 a = new C7204qm2(K52.d0);

    public static final E92 a(int i, C7639sQ c7639sQ) {
        H92 h92 = (H92) c7639sQ.l(a);
        switch (AbstractC0094Ax.C(i)) {
            case 0:
                return h92.e;
            case 1:
                return b(h92.e);
            case 2:
                return h92.a;
            case 3:
                return b(h92.a);
            case 4:
                return RW1.a;
            case 5:
                return h92.d;
            case 6:
                QW1 qw1 = h92.d;
                float f = (float) 0.0d;
                return QW1.a(qw1, new L10(f), null, new L10(f), 6);
            case 7:
                return b(h92.d);
            case 8:
                return h92.c;
            case 9:
                return AbstractC5416k63.a;
            case 10:
                return h92.b;
            default:
                throw new C6288nN();
        }
    }

    public static final QW1 b(QW1 qw1) {
        float f = (float) 0.0d;
        return QW1.a(qw1, null, new L10(f), new L10(f), 3);
    }
}
