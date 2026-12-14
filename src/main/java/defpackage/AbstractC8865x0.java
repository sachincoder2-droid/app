package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;

/* JADX INFO: renamed from: x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8865x0 {
    public AbstractC9133y0[] O;
    public int P;
    public int Q;
    public C6676oo2 R;

    public final AbstractC9133y0 c() {
        AbstractC9133y0 abstractC9133y0D;
        C6676oo2 c6676oo2;
        synchronized (this) {
            try {
                AbstractC9133y0[] abstractC9133y0ArrE = this.O;
                if (abstractC9133y0ArrE == null) {
                    abstractC9133y0ArrE = e();
                    this.O = abstractC9133y0ArrE;
                } else if (this.P >= abstractC9133y0ArrE.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(abstractC9133y0ArrE, abstractC9133y0ArrE.length * 2);
                    this.O = (AbstractC9133y0[]) objArrCopyOf;
                    abstractC9133y0ArrE = (AbstractC9133y0[]) objArrCopyOf;
                }
                int i = this.Q;
                do {
                    abstractC9133y0D = abstractC9133y0ArrE[i];
                    if (abstractC9133y0D == null) {
                        abstractC9133y0D = d();
                        abstractC9133y0ArrE[i] = abstractC9133y0D;
                    }
                    i++;
                    if (i >= abstractC9133y0ArrE.length) {
                        i = 0;
                    }
                } while (!abstractC9133y0D.a(this));
                this.Q = i;
                this.P++;
                c6676oo2 = this.R;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c6676oo2 != null) {
            c6676oo2.x(1);
        }
        return abstractC9133y0D;
    }

    public abstract AbstractC9133y0 d();

    public abstract AbstractC9133y0[] e();

    public final void f(AbstractC9133y0 abstractC9133y0) {
        C6676oo2 c6676oo2;
        int i;
        InterfaceC4174fU[] interfaceC4174fUArrB;
        synchronized (this) {
            try {
                int i2 = this.P - 1;
                this.P = i2;
                c6676oo2 = this.R;
                if (i2 == 0) {
                    this.Q = 0;
                }
                interfaceC4174fUArrB = abstractC9133y0.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC4174fU interfaceC4174fU : interfaceC4174fUArrB) {
            if (interfaceC4174fU != null) {
                interfaceC4174fU.l(UG2.a);
            }
        }
        if (c6676oo2 != null) {
            c6676oo2.x(-1);
        }
    }

    public final C6676oo2 g() {
        C6676oo2 c6676oo2;
        synchronized (this) {
            c6676oo2 = this.R;
            if (c6676oo2 == null) {
                int i = this.P;
                c6676oo2 = new C6676oo2(1, Reader.READ_DONE, 2);
                c6676oo2.n(Integer.valueOf(i));
                this.R = c6676oo2;
            }
        }
        return c6676oo2;
    }
}
