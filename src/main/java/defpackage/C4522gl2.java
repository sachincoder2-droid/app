package defpackage;

import android.content.Context;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: gl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4522gl2 {
    public final Context a;
    public volatile InterfaceC8130uE2 b;
    public volatile int d;
    public volatile String e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile long h;
    public volatile List c = Q50.O;
    public volatile InterfaceC0035Ai0 i = K52.p0;
    public final C0772Hk1 j = AbstractC9162y53.a();
    public final C2053Tt k = Og3.a(Reader.READ_DONE, 0, 6);
    public final C3184bl2 l = new C3184bl2(this, 0);

    public C4522gl2(Context context) {
        this.a = context;
    }

    public static Object c(C4522gl2 c4522gl2, long j, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C3986el2(c4522gl2, K52.o0, j, interfaceC0555Fi0, null), interfaceC4174fU);
    }

    public final void a() {
        synchronized (this) {
            this.g = true;
            b();
        }
        this.k.b(null);
    }

    public final void b() {
        try {
            InterfaceC8130uE2 interfaceC8130uE2 = this.b;
            if (interfaceC8130uE2 != null) {
                interfaceC8130uE2.close();
            }
        } catch (Throwable unused) {
        }
        this.b = null;
    }

    public final boolean d() {
        Object nu1;
        synchronized (this) {
            try {
                if (this.g) {
                    return false;
                }
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) AbstractC6552oM.L(this.d, this.c);
                if (interfaceC0035Ai0 == null) {
                    return false;
                }
                InterfaceC8130uE2 interfaceC8130uE2 = (InterfaceC8130uE2) interfaceC0035Ai0.a();
                this.b = interfaceC8130uE2;
                try {
                    interfaceC8130uE2.c();
                    nu1 = UG2.a;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Throwable thA = OU1.a(nu1);
                if (thA != null) {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("STANDBY ears start threw " + thA.getClass().getSimpleName() + " - next provider");
                }
                if (!(nu1 instanceof NU1)) {
                    return true;
                }
                this.d++;
                b();
                return d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
