package defpackage;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: Nm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1403Nm1 extends C5855lk1 {
    public final C5855lk1 o;
    public boolean p;

    public C1403Nm1(int i, C0549Fg2 c0549Fg2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, C5855lk1 c5855lk1) {
        super(i, c0549Fg2, interfaceC0139Bi0, interfaceC0139Bi1);
        this.o = c5855lk1;
        c5855lk1.k();
    }

    @Override // defpackage.C5855lk1, defpackage.AbstractC0133Bg2
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // defpackage.C5855lk1
    public final G03 v() {
        C5855lk1 c5855lk1 = this.o;
        if (c5855lk1.m || c5855lk1.c) {
            return new C0237Cg2();
        }
        C5319jk1 c5319jk1 = this.h;
        int i = this.b;
        HashMap mapC = c5319jk1 != null ? AbstractC0757Hg2.c(c5855lk1, this, c5855lk1.e()) : null;
        Object obj = AbstractC0757Hg2.b;
        synchronized (obj) {
            try {
                AbstractC0757Hg2.d(this);
                if (c5319jk1 == null || c5319jk1.d == 0) {
                    a();
                } else {
                    G03 g03Y = y(this.o.d(), mapC, this.o.e());
                    if (!g03Y.equals(C0341Dg2.b)) {
                        return g03Y;
                    }
                    C5319jk1 c5319jk1W = this.o.w();
                    if (c5319jk1W != null) {
                        c5319jk1W.i(c5319jk1);
                    } else {
                        this.o.A(c5319jk1);
                        this.h = null;
                    }
                }
                if (this.o.d() < i) {
                    this.o.u();
                }
                C5855lk1 c5855lk2 = this.o;
                c5855lk2.r(c5855lk2.e().e(i).d(this.j));
                this.o.z(i);
                C5855lk1 c5855lk3 = this.o;
                int i2 = this.d;
                this.d = -1;
                if (i2 >= 0) {
                    int[] iArr = c5855lk3.k;
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i2;
                    c5855lk3.k = iArrCopyOf;
                } else {
                    c5855lk3.getClass();
                }
                C5855lk1 c5855lk4 = this.o;
                C0549Fg2 c0549Fg2 = this.j;
                c5855lk4.getClass();
                synchronized (obj) {
                    c5855lk4.j = c5855lk4.j.h(c0549Fg2);
                    C5855lk1 c5855lk5 = this.o;
                    int[] iArr2 = this.k;
                    c5855lk5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = c5855lk5.k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            iArr2 = iArrCopyOf2;
                        }
                        c5855lk5.k = iArr2;
                    }
                }
                this.m = true;
                if (!this.p) {
                    this.p = true;
                    this.o.l();
                }
                return C0341Dg2.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
