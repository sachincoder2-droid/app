package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: gK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4404gK1 extends AbstractC0979Jk0 {
    private static final C4404gK1 DEFAULT_INSTANCE;
    private static volatile InterfaceC0204By1 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private LU0 preferences_ = LU0.P;

    static {
        C4404gK1 c4404gK1 = new C4404gK1();
        DEFAULT_INSTANCE = c4404gK1;
        AbstractC0979Jk0.m(C4404gK1.class, c4404gK1);
    }

    public static LU0 o(C4404gK1 c4404gK1) {
        LU0 lu0 = c4404gK1.preferences_;
        if (!lu0.O) {
            c4404gK1.preferences_ = lu0.b();
        }
        return c4404gK1.preferences_;
    }

    public static C3868eK1 q() {
        return (C3868eK1) ((AbstractC0771Hk0) DEFAULT_INSTANCE.f(5));
    }

    public static C4404gK1 r(InputStream inputStream) {
        AbstractC5212jM c4946iM;
        C4404gK1 c4404gK1 = DEFAULT_INSTANCE;
        if (inputStream == null) {
            byte[] bArr = AbstractC7049qC0.b;
            int length = bArr.length;
            c4946iM = new C4678hM(bArr, 0, length, false);
            try {
                c4946iM.i(length);
            } catch (C9196yD0 e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            c4946iM = new C4946iM(inputStream);
        }
        R80 r80A = R80.a();
        AbstractC0979Jk0 abstractC0979Jk0L = c4404gK1.l();
        try {
            AM1 am1 = AM1.c;
            am1.getClass();
            GZ1 gz1A = am1.a(abstractC0979Jk0L.getClass());
            C1961Sw c1961Sw = (C1961Sw) c4946iM.R;
            if (c1961Sw == null) {
                c1961Sw = new C1961Sw(c4946iM);
            }
            gz1A.a(abstractC0979Jk0L, c1961Sw, r80A);
            gz1A.makeImmutable(abstractC0979Jk0L);
            if (AbstractC0979Jk0.i(abstractC0979Jk0L, true)) {
                return (C4404gK1) abstractC0979Jk0L;
            }
            throw new C9196yD0(new QG2().getMessage());
        } catch (QG2 e2) {
            throw new C9196yD0(e2.getMessage());
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof C9196yD0) {
                throw ((C9196yD0) e3.getCause());
            }
            throw e3;
        } catch (C9196yD0 e4) {
            if (e4.O) {
                throw new C9196yD0(e4.getMessage(), e4);
            }
            throw e4;
        } catch (IOException e5) {
            if (e5.getCause() instanceof C9196yD0) {
                throw ((C9196yD0) e5.getCause());
            }
            throw new C9196yD0(e5.getMessage(), e5);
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
                return new TN1(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", AbstractC4136fK1.a});
            case 3:
                return new C4404gK1();
            case 4:
                return new C3868eK1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0204By1 c0875Ik0 = PARSER;
                if (c0875Ik0 == null) {
                    synchronized (C4404gK1.class) {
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

    public final Map p() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
