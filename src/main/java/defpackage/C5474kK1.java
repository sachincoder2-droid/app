package defpackage;

/* JADX INFO: renamed from: kK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5474kK1 extends AbstractC0979Jk0 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C5474kK1 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC0204By1 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int bitField0_;
    private int valueCase_ = 0;
    private Object value_;

    static {
        C5474kK1 c5474kK1 = new C5474kK1();
        DEFAULT_INSTANCE = c5474kK1;
        AbstractC0979Jk0.m(C5474kK1.class, c5474kK1);
    }

    public static C5206jK1 G() {
        return (C5206jK1) ((AbstractC0771Hk0) DEFAULT_INSTANCE.f(5));
    }

    public static void o(C5474kK1 c5474kK1, long j) {
        c5474kK1.valueCase_ = 4;
        c5474kK1.value_ = Long.valueOf(j);
    }

    public static void p(C5474kK1 c5474kK1, String str) {
        c5474kK1.getClass();
        str.getClass();
        c5474kK1.valueCase_ = 5;
        c5474kK1.value_ = str;
    }

    public static void q(C5474kK1 c5474kK1, C4940iK1 c4940iK1) {
        c5474kK1.getClass();
        c5474kK1.value_ = c4940iK1;
        c5474kK1.valueCase_ = 6;
    }

    public static void r(C5474kK1 c5474kK1, double d) {
        c5474kK1.valueCase_ = 7;
        c5474kK1.value_ = Double.valueOf(d);
    }

    public static void s(C5474kK1 c5474kK1, C1745Qu c1745Qu) {
        c5474kK1.getClass();
        c5474kK1.valueCase_ = 8;
        c5474kK1.value_ = c1745Qu;
    }

    public static void t(C5474kK1 c5474kK1, boolean z) {
        c5474kK1.valueCase_ = 1;
        c5474kK1.value_ = Boolean.valueOf(z);
    }

    public static void u(C5474kK1 c5474kK1, float f) {
        c5474kK1.valueCase_ = 2;
        c5474kK1.value_ = Float.valueOf(f);
    }

    public static void v(C5474kK1 c5474kK1, int i) {
        c5474kK1.valueCase_ = 3;
        c5474kK1.value_ = Integer.valueOf(i);
    }

    public static C5474kK1 y() {
        return DEFAULT_INSTANCE;
    }

    public final float A() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int B() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long C() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public final String D() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final C4940iK1 E() {
        return this.valueCase_ == 6 ? (C4940iK1) this.value_ : C4940iK1.p();
    }

    public final int F() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    @Override // defpackage.AbstractC0979Jk0
    public final Object f(int i) {
        switch (AbstractC0094Ax.C(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new TN1(DEFAULT_INSTANCE, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001်\u0000\u0002ဴ\u0000\u0003့\u0000\u0004ဵ\u0000\u0005ျ\u0000\u0006ြ\u0000\u0007ဳ\u0000\bွ\u0000", new Object[]{"value_", "valueCase_", "bitField0_", C4940iK1.class});
            case 3:
                return new C5474kK1();
            case 4:
                return new C5206jK1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0204By1 c0875Ik0 = PARSER;
                if (c0875Ik0 == null) {
                    synchronized (C5474kK1.class) {
                        try {
                            c0875Ik0 = PARSER;
                            if (c0875Ik0 == null) {
                                c0875Ik0 = new C0875Ik0();
                                PARSER = c0875Ik0;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return c0875Ik0;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean w() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final C1745Qu x() {
        return this.valueCase_ == 8 ? (C1745Qu) this.value_ : C1745Qu.Q;
    }

    public final double z() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }
}
