package defpackage;

import androidx.compose.foundation.gestures.a;

/* JADX INFO: renamed from: y12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9141y12 {
    public InterfaceC6462o12 a;
    public InterfaceC0820Hw1 b;
    public C6060mX c;
    public EnumC1855Rv1 d;
    public boolean e;
    public C1923Sm1 f;
    public int g = 1;
    public T02 h = a.a;
    public final C8337v12 i = new C8337v12(this);
    public final C8006tm1 j = new C8006tm1(this, 22);

    public C9141y12(InterfaceC6462o12 interfaceC6462o12, InterfaceC0820Hw1 interfaceC0820Hw1, C6060mX c6060mX, EnumC1855Rv1 enumC1855Rv1, boolean z, C1923Sm1 c1923Sm1) {
        this.a = interfaceC6462o12;
        this.b = interfaceC0820Hw1;
        this.c = c6060mX;
        this.d = enumC1855Rv1;
        this.e = z;
        this.f = c1923Sm1;
    }

    public static final long a(C9141y12 c9141y12, T02 t02, long j, int i) {
        C2235Vm1 c2235Vm1 = c9141y12.f.a;
        C2235Vm1 c2235Vm2 = null;
        C2235Vm1 c2235Vm3 = (c2235Vm1 == null || !c2235Vm1.a0) ? null : (C2235Vm1) Wb3.b(c2235Vm1);
        long jS = 0;
        long jS0 = c2235Vm3 != null ? c2235Vm3.s0(i, j) : 0L;
        long jH = C1935Sp1.h(j, jS0);
        long jD = c9141y12.d(c9141y12.g(t02.a(c9141y12.f(c9141y12.d(C1935Sp1.a(jH, 0.0f, c9141y12.d == EnumC1855Rv1.P ? 1 : 2))))));
        long jH2 = C1935Sp1.h(jH, jD);
        C2235Vm1 c2235Vm4 = c9141y12.f.a;
        if (c2235Vm4 != null && c2235Vm4.a0) {
            c2235Vm2 = (C2235Vm1) Wb3.b(c2235Vm4);
        }
        C2235Vm1 c2235Vm5 = c2235Vm2;
        if (c2235Vm5 != null) {
            jS = c2235Vm5.S(i, jD, jH2);
        }
        return C1935Sp1.i(C1935Sp1.i(jS0, jD), jS);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, InterfaceC4174fU interfaceC4174fU) {
        C7533s12 c7533s12;
        C5498kQ1 c5498kQ1;
        if (interfaceC4174fU instanceof C7533s12) {
            c7533s12 = (C7533s12) interfaceC4174fU;
            int i = c7533s12.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7533s12.U = i - Integer.MIN_VALUE;
            } else {
                c7533s12 = new C7533s12(this, interfaceC4174fU);
            }
        } else {
            c7533s12 = new C7533s12(this, interfaceC4174fU);
        }
        Object obj = c7533s12.S;
        Object obj2 = XU.O;
        int i2 = c7533s12.U;
        if (i2 == 0) {
            Gg3.i(obj);
            C5498kQ1 c5498kQ2 = new C5498kQ1();
            c5498kQ2.O = j;
            EnumC8802wk1 enumC8802wk1 = EnumC8802wk1.O;
            InterfaceC0555Fi0 c8069u12 = new C8069u12(this, c5498kQ2, j, null);
            c7533s12.R = c5498kQ2;
            c7533s12.U = 1;
            if (e(enumC8802wk1, c8069u12, c7533s12) == obj2) {
                return obj2;
            }
            c5498kQ1 = c5498kQ2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5498kQ1 = c7533s12.R;
            Gg3.i(obj);
        }
        return new C5475kK2(c5498kQ1.O);
    }

    public final float c(float f) {
        return this.e ? f * (-1) : f;
    }

    public final long d(long j) {
        return this.e ? C1935Sp1.j(-1.0f, j) : j;
    }

    public final Object e(EnumC8802wk1 enumC8802wk1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        Object objC = this.a.c(enumC8802wk1, new C8873x12(this, interfaceC0555Fi0, null), interfaceC4174fU);
        return objC == XU.O ? objC : UG2.a;
    }

    public final float f(long j) {
        return this.d == EnumC1855Rv1.P ? C1935Sp1.e(j) : C1935Sp1.f(j);
    }

    public final long g(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        return this.d == EnumC1855Rv1.P ? R73.a(f, 0.0f) : R73.a(0.0f, f);
    }
}
