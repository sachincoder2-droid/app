package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DJ0 implements InterfaceC6462o12 {
    public static final YJ1 t = Ih3.g(MP.t0, C7872tH0.X);
    public final C8148uJ0 b;
    public float e;
    public HI0 h;
    public final C3332cK0 m;
    public final C9126xy1 r;
    public final C9126xy1 s;
    public final C8471vX a = new C8471vX(2, 0);
    public final C9126xy1 c = T03.h(FJ0.a, C8770wd3.X);
    public final C1703Qj1 d = new C1703Qj1();
    public final GX f = new GX(new C2650Zm0(this, 13));
    public final boolean g = true;
    public final AJ0 i = new AJ0(this, 0);
    public final C0990Jn j = new C0990Jn();
    public final a k = new a();
    public final RF0 l = new RF0(1);
    public final LS1 n = new LS1(this);
    public final ZJ0 o = new ZJ0();
    public final InterfaceC6123mk1 p = K73.c();
    public final InterfaceC6123mk1 q = K73.c();

    public DJ0(int i, int i2) {
        this.b = new C8148uJ0(i, i2, 0);
        this.m = new C3332cK0(new C3811e7(this, i, 4));
        Boolean bool = Boolean.FALSE;
        H53 h53 = H53.Y;
        this.r = T03.h(bool, h53);
        this.s = T03.h(bool, h53);
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean a() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean b() {
        return this.f.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC6462o12
    public final Object c(EnumC8802wk1 enumC8802wk1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        BJ0 bj0;
        DJ0 dj0;
        if (interfaceC4174fU instanceof BJ0) {
            bj0 = (BJ0) interfaceC4174fU;
            int i = bj0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                bj0.W = i - Integer.MIN_VALUE;
            } else {
                bj0 = new BJ0(this, interfaceC4174fU);
            }
        } else {
            bj0 = new BJ0(this, interfaceC4174fU);
        }
        Object obj = bj0.U;
        XU xu = XU.O;
        int i2 = bj0.W;
        if (i2 != 0) {
            if (i2 == 1) {
                interfaceC0555Fi0 = bj0.T;
                enumC8802wk1 = bj0.S;
                dj0 = bj0.R;
                Gg3.i(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        bj0.R = this;
        bj0.S = enumC8802wk1;
        bj0.T = interfaceC0555Fi0;
        bj0.W = 1;
        if (this.j.m(bj0) == xu) {
            return xu;
        }
        dj0 = this;
        GX gx = dj0.f;
        bj0.R = null;
        bj0.S = null;
        bj0.T = null;
        bj0.W = 2;
        if (gx.c(enumC8802wk1, interfaceC0555Fi0, bj0) == xu) {
            return xu;
        }
        return UG2.a;
    }

    @Override // defpackage.InterfaceC6462o12
    public final boolean d() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC6462o12
    public final float e(float f) {
        return this.f.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2  */
    public final void f(C7344rJ0 c7344rJ0, boolean z) {
        Object obj;
        int i;
        C7612sJ0[] c7612sJ0Arr;
        int i2;
        C7612sJ0[] c7612sJ0Arr2;
        this.e -= c7344rJ0.d;
        this.c.setValue(c7344rJ0);
        int i3 = 0;
        C7880tJ0 c7880tJ0 = c7344rJ0.a;
        this.s.setValue(Boolean.valueOf(((c7880tJ0 != null ? c7880tJ0.a : 0) == 0 && c7344rJ0.b == 0) ? false : true));
        this.r.setValue(Boolean.valueOf(c7344rJ0.c));
        C8148uJ0 c8148uJ0 = this.b;
        if (z) {
            int i4 = c7344rJ0.b;
            if (i4 >= 0.0f) {
                c8148uJ0.c.i(i4);
                return;
            }
            c8148uJ0.getClass();
            throw new IllegalStateException(("scrollOffset should be non-negative (" + i4 + ')').toString());
        }
        c8148uJ0.getClass();
        if (c7880tJ0 == null || (c7612sJ0Arr2 = c7880tJ0.b) == null) {
            obj = null;
        } else {
            C7612sJ0 c7612sJ0 = c7612sJ0Arr2.length == 0 ? null : c7612sJ0Arr2[0];
            if (c7612sJ0 != null) {
                obj = c7612sJ0.b;
            } else {
                obj = null;
            }
        }
        c8148uJ0.e = obj;
        if (c8148uJ0.d || c7344rJ0.j > 0) {
            c8148uJ0.d = true;
            int i5 = c7344rJ0.b;
            if (i5 < 0.0f) {
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i5 + ')').toString());
            }
            if (c7880tJ0 == null || (c7612sJ0Arr = c7880tJ0.b) == null) {
                i = 0;
            } else {
                C7612sJ0 c7612sJ1 = c7612sJ0Arr.length != 0 ? c7612sJ0Arr[0] : null;
                if (c7612sJ1 != null) {
                    i = c7612sJ1.a;
                } else {
                    i = 0;
                }
            }
            c8148uJ0.c(i, i5);
        }
        if (this.g) {
            C8471vX c8471vX = this.a;
            if (c8471vX.b != -1) {
                List list = c7344rJ0.g;
                if (!list.isEmpty()) {
                    boolean z2 = c8471vX.c;
                    EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.O;
                    EnumC1855Rv1 enumC1855Rv2 = c7344rJ0.k;
                    if (z2) {
                        C7612sJ0 c7612sJ2 = (C7612sJ0) AbstractC6552oM.R(list);
                        i2 = (enumC1855Rv2 == enumC1855Rv1 ? c7612sJ2.r : c7612sJ2.s) + 1;
                    } else {
                        C7612sJ0 c7612sJ3 = (C7612sJ0) AbstractC6552oM.I(list);
                        i2 = (enumC1855Rv2 == enumC1855Rv1 ? c7612sJ3.r : c7612sJ3.s) - 1;
                    }
                    if (c8471vX.b != i2) {
                        c8471vX.b = -1;
                        C8266uk1 c8266uk1 = (C8266uk1) c8471vX.d;
                        int i6 = c8266uk1.Q;
                        if (i6 > 0) {
                            Object[] objArr = c8266uk1.O;
                            do {
                                ((InterfaceC3065bK0) objArr[i3]).cancel();
                                i3++;
                            } while (i3 < i6);
                        }
                        c8266uk1.h();
                    }
                }
            }
        }
    }

    public final C7344rJ0 g() {
        return (C7344rJ0) this.c.getValue();
    }

    public final void h(float f, C7344rJ0 c7344rJ0) {
        int i;
        int i2;
        int i3;
        int i4;
        Object obj;
        int i5;
        if (this.g) {
            C8471vX c8471vX = this.a;
            c8471vX.getClass();
            if (!c7344rJ0.g.isEmpty()) {
                boolean z = f < 0.0f;
                EnumC1855Rv1 enumC1855Rv1 = EnumC1855Rv1.O;
                EnumC1855Rv1 enumC1855Rv2 = c7344rJ0.k;
                List list = c7344rJ0.g;
                if (z) {
                    C7612sJ0 c7612sJ0 = (C7612sJ0) AbstractC6552oM.R(list);
                    i = (enumC1855Rv2 == enumC1855Rv1 ? c7612sJ0.r : c7612sJ0.s) + 1;
                    i2 = ((C7612sJ0) AbstractC6552oM.R(list)).a + 1;
                } else {
                    C7612sJ0 c7612sJ1 = (C7612sJ0) AbstractC6552oM.I(list);
                    i = (enumC1855Rv2 == enumC1855Rv1 ? c7612sJ1.r : c7612sJ1.s) - 1;
                    i2 = ((C7612sJ0) AbstractC6552oM.I(list)).a - 1;
                }
                if (i2 < 0 || i2 >= c7344rJ0.j) {
                    return;
                }
                int i6 = c8471vX.b;
                C8266uk1 c8266uk1 = (C8266uk1) c8471vX.d;
                if (i != i6) {
                    if (c8471vX.c != z && (i5 = c8266uk1.Q) > 0) {
                        Object[] objArr = c8266uk1.O;
                        int i7 = 0;
                        do {
                            ((InterfaceC3065bK0) objArr[i7]).cancel();
                            i7++;
                        } while (i7 < i5);
                    }
                    c8471vX.c = z;
                    c8471vX.b = i;
                    c8266uk1.h();
                    LS1 ls1 = this.n;
                    ls1.getClass();
                    ArrayList arrayList = new ArrayList();
                    DJ0 dj0 = (DJ0) ls1.O;
                    AbstractC0133Bg2 abstractC0133Bg2B = E03.b();
                    InterfaceC0139Bi0 interfaceC0139Bi0F = abstractC0133Bg2B != null ? abstractC0133Bg2B.f() : null;
                    AbstractC0133Bg2 abstractC0133Bg2C = E03.c(abstractC0133Bg2B);
                    try {
                        List list2 = (List) ((C7344rJ0) dj0.c.getValue()).f.k(Integer.valueOf(i));
                        int i8 = 0;
                        for (int size = list2.size(); i8 < size; size = size) {
                            C5911ly1 c5911ly1 = (C5911ly1) list2.get(i8);
                            List list3 = list2;
                            C3332cK0 c3332cK0 = dj0.m;
                            DJ0 dj1 = dj0;
                            int iIntValue = ((Number) c5911ly1.O).intValue();
                            long j = ((C5772lS) c5911ly1.P).a;
                            C2231Vl1 c2231Vl1 = c3332cK0.c;
                            if (c2231Vl1 != null) {
                                C6010mK1 c6010mK1 = new C6010mK1(c2231Vl1, iIntValue, j, c3332cK0.b);
                                ((InterfaceC6546oK1) c2231Vl1.R).a(c6010mK1);
                                obj = c6010mK1;
                            } else {
                                obj = R30.a;
                            }
                            arrayList.add(obj);
                            i8++;
                            list2 = list3;
                            dj0 = dj1;
                        }
                        E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                        c8266uk1.e(c8266uk1.Q, arrayList);
                    } catch (Throwable th) {
                        E03.f(abstractC0133Bg2B, abstractC0133Bg2C, interfaceC0139Bi0F);
                        throw th;
                    }
                }
                if (!z) {
                    if (c7344rJ0.h - AbstractC3434ch3.d((C7612sJ0) AbstractC6552oM.I(list), enumC1855Rv2) >= f || (i3 = c8266uk1.Q) <= 0) {
                        return;
                    }
                    Object[] objArr2 = c8266uk1.O;
                    int i9 = 0;
                    do {
                        ((InterfaceC3065bK0) objArr2[i9]).a();
                        i9++;
                    } while (i9 < i3);
                    return;
                }
                C7612sJ0 c7612sJ2 = (C7612sJ0) AbstractC6552oM.R(list);
                if (((AbstractC3434ch3.d(c7612sJ2, enumC1855Rv2) + ((int) (enumC1855Rv2 == enumC1855Rv1 ? c7612sJ2.p & 4294967295L : c7612sJ2.p >> 32))) + c7344rJ0.m) - c7344rJ0.i >= (-f) || (i4 = c8266uk1.Q) <= 0) {
                    return;
                }
                Object[] objArr3 = c8266uk1.O;
                int i10 = 0;
                do {
                    ((InterfaceC3065bK0) objArr3[i10]).a();
                    i10++;
                } while (i10 < i4);
            }
        }
    }
}
