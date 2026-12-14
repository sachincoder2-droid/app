package defpackage;

import android.util.Rational;
import android.util.Size;
import androidx.security.crypto.MasterKey;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ww0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8849ww0 implements PI2 {
    public final /* synthetic */ int a;
    public final C2911ak1 b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8849ww0(int i) {
        this(C2911ak1.g(), 0);
        this.a = i;
        switch (i) {
            case 1:
                this(C2911ak1.g(), 1);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.P80
    public final InterfaceC1080Kj1 a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.PI2
    public final QI2 b() {
        switch (this.a) {
            case 0:
                return new C0091Aw0(C7239qv1.e(this.b));
            default:
                return new IK1(C7239qv1.e(this.b));
        }
    }

    public C9653zw0 c() {
        Object objH;
        Integer num;
        C0358Dl c0358Dl = C0091Aw0.S;
        C2911ak1 c2911ak1 = this.b;
        c2911ak1.getClass();
        Object objH2 = null;
        try {
            objH = c2911ak1.h(c0358Dl);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        Integer num2 = (Integer) objH;
        if (num2 != null) {
            c2911ak1.p(InterfaceC9657zx0.k, num2);
        } else {
            c2911ak1.p(InterfaceC9657zx0.k, Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE));
        }
        C0091Aw0 c0091Aw0 = new C0091Aw0(C7239qv1.e(c2911ak1));
        InterfaceC0199Bx0.v(c0091Aw0);
        C9653zw0 c9653zw0 = new C9653zw0(c0091Aw0);
        try {
            objH2 = c2911ak1.h(InterfaceC0199Bx0.q);
        } catch (IllegalArgumentException unused2) {
        }
        Size size = (Size) objH2;
        if (size != null) {
            c9653zw0.q = new Rational(size.getWidth(), size.getHeight());
        }
        C0358Dl c0358Dl2 = JD0.w;
        Object objE = AbstractC3162bg3.e();
        try {
            objE = c2911ak1.h(c0358Dl2);
        } catch (IllegalArgumentException unused3) {
        }
        Re3.e((Executor) objE, "The IO executor can't be null");
        C0358Dl c0358Dl3 = C0091Aw0.Q;
        if (!c2911ak1.O.containsKey(c0358Dl3) || ((num = (Integer) c2911ak1.h(c0358Dl3)) != null && (num.intValue() == 0 || num.intValue() == 1 || num.intValue() == 2))) {
            return c9653zw0;
        }
        throw new IllegalArgumentException("The flash mode is not allowed to set: " + num);
    }

    public HK1 d() {
        IK1 ik1 = new IK1(C7239qv1.e(this.b));
        InterfaceC0199Bx0.v(ik1);
        HK1 hk1 = new HK1(ik1);
        hk1.n = HK1.t;
        return hk1;
    }

    public C8849ww0(C2911ak1 c2911ak1, int i) {
        Object objH;
        Object objH2;
        this.a = i;
        switch (i) {
            case 1:
                this.b = c2911ak1;
                Object objH3 = null;
                try {
                    objH = c2911ak1.h(InterfaceC1960Sv2.B);
                    break;
                } catch (IllegalArgumentException unused) {
                    objH = null;
                }
                Class cls = (Class) objH;
                if (cls != null && !cls.equals(HK1.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                C0358Dl c0358Dl = InterfaceC1960Sv2.B;
                C2911ak1 c2911ak2 = this.b;
                c2911ak2.p(c0358Dl, HK1.class);
                try {
                    objH3 = c2911ak2.h(InterfaceC1960Sv2.A);
                    break;
                } catch (IllegalArgumentException unused2) {
                }
                if (objH3 == null) {
                    this.b.p(InterfaceC1960Sv2.A, HK1.class.getCanonicalName() + "-" + UUID.randomUUID());
                }
                c2911ak1.p(InterfaceC0199Bx0.p, 2);
                return;
            default:
                this.b = c2911ak1;
                Object objH4 = null;
                try {
                    objH2 = c2911ak1.h(InterfaceC1960Sv2.B);
                    break;
                } catch (IllegalArgumentException unused3) {
                    objH2 = null;
                }
                Class cls2 = (Class) objH2;
                if (cls2 != null && !cls2.equals(C9653zw0.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
                }
                C0358Dl c0358Dl2 = InterfaceC1960Sv2.B;
                C2911ak1 c2911ak3 = this.b;
                c2911ak3.p(c0358Dl2, C9653zw0.class);
                try {
                    objH4 = c2911ak3.h(InterfaceC1960Sv2.A);
                    break;
                } catch (IllegalArgumentException unused4) {
                }
                if (objH4 == null) {
                    this.b.p(InterfaceC1960Sv2.A, C9653zw0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }
}
