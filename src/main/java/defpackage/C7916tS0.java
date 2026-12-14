package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: tS0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7916tS0 {
    public static final C7916tS0 a = new C7916tS0();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public static final C0772Hk1 c = AbstractC9162y53.a();
    public static final C2544Yl2 d;
    public static final ZN1 e;
    public static final C2544Yl2 f;
    public static volatile int g;
    public static HT0 h;
    public static C2829aS0 i;
    public static FT0 j;
    public static int k;
    public static int l;
    public static long m;
    public static C8720wS0 n;
    public static long o;
    public static boolean p;
    public static long q;
    public static C2020Tk2 r;
    public static XW2 s;
    public static final XW2 t;
    public static final C8471vX u;
    public static C2020Tk2 v;
    public static volatile long w;
    public static volatile C5911ly1 x;

    static {
        C2544Yl2 c2544Yl2A = U63.a(new C3632dS0(false, null, false, 0, 0, -1, 0L, false, Q50.O, null, 0L, false, new GT0(0, 0), 0L));
        d = c2544Yl2A;
        e = new ZN1(c2544Yl2A);
        f = U63.a(0);
        i = new C2829aS0();
        l = -1;
        s = AbstractC9048xf3.a(1);
        t = AbstractC9048xf3.b(System.nanoTime());
        u = new C8471vX();
    }

    public static long a(C8720wS0 c8720wS0) {
        if (c8720wS0.b.c) {
            return 300L;
        }
        int i2 = c8720wS0.c;
        return (((long) (i2 == -1 ? 1 : c8720wS0.d - i2)) * 150) + (c8720wS0.e.isEmpty() ^ true ? 520L : 0L);
    }

    public static void d() {
        C2020Tk2 c2020Tk2 = r;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            r = AbstractC5030if3.f(b, null, 0, new C4703hS0(2, null), 3);
        }
    }

    public static Object h(AbstractC4710hU abstractC4710hU) {
        HT0 ht0 = h;
        UG2 ug2 = UG2.a;
        if (ht0 == null) {
            return ug2;
        }
        Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C5773lS0(ht0, i, null), abstractC4710hU);
        return objH == XU.O ? objH : ug2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(C8184uS0 c8184uS0, InterfaceC4174fU interfaceC4174fU) {
        C3899eS0 c3899eS0;
        C5911ly1 c5911ly1A;
        int i2;
        C8720wS0 c8720wS0;
        C7916tS0 c7916tS0;
        if (interfaceC4174fU instanceof C3899eS0) {
            c3899eS0 = (C3899eS0) interfaceC4174fU;
            int i3 = c3899eS0.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3899eS0.V = i3 - Integer.MIN_VALUE;
            } else {
                c3899eS0 = new C3899eS0(this, interfaceC4174fU);
            }
        } else {
            c3899eS0 = new C3899eS0(this, interfaceC4174fU);
        }
        Object obj = c3899eS0.T;
        XU xu = XU.O;
        int i4 = c3899eS0.V;
        if (i4 == 0) {
            Gg3.i(obj);
            C6313nT0 c6313nT0 = i.b;
            if (c6313nT0 == null || (c5911ly1A = c6313nT0.a.a(c8184uS0)) == null) {
                return null;
            }
            FT0 ft0 = (FT0) c5911ly1A.O;
            C8720wS0 c8720wS1 = (C8720wS0) c5911ly1A.P;
            n = c8720wS1;
            o++;
            if (c8720wS1.a == c6313nT0.b) {
                i2 = c8184uS0.c ? c6313nT0.e + 1 : 0;
            } else {
                i2 = c6313nT0.e;
            }
            if (ft0.e()) {
                j = ft0;
                int i5 = ft0.e == c6313nT0.b ? 1 : 0;
                GT0 gt0 = i.a;
                i = new C2829aS0(new GT0(gt0.a + 1, gt0.b + i5), null);
            } else {
                i = C2829aS0.a(i, C6313nT0.a(c6313nT0, ft0, 0, i2, 42));
            }
            int i6 = ft0.a;
            int i7 = c6313nT0.b;
            ArrayList arrayList = new ArrayList(i6);
            int i8 = 0;
            while (i8 < i6) {
                arrayList.add(i8 == i7 ? new XT0(1) : new XT0(2));
                i8++;
            }
            YT0 yt0 = new YT0(arrayList);
            String strJ = AbstractC4986iW.j(c8720wS1, ft0, yt0, c6313nT0.b, i2);
            if (strJ != null) {
                u.a(strJ, ft0.e());
                x = new C5911ly1(ft0, yt0);
                w = System.nanoTime();
                C2020Tk2 c2020Tk2 = v;
                if (c2020Tk2 == null || !c2020Tk2.c()) {
                    v = AbstractC5030if3.f(b, null, 0, new C7648sS0(2, null), 3);
                }
            }
            c3899eS0.R = this;
            c3899eS0.S = c8720wS1;
            c3899eS0.V = 1;
            if (h(c3899eS0) == xu) {
                return xu;
            }
            c8720wS0 = c8720wS1;
            c7916tS0 = this;
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8720wS0 c8720wS2 = (C8720wS0) c3899eS0.R;
                Gg3.i(obj);
                return c8720wS2;
            }
            c8720wS0 = c3899eS0.S;
            c7916tS0 = (C7916tS0) c3899eS0.R;
            Gg3.i(obj);
        }
        c7916tS0.j();
        long jA = a(c8720wS0) + 350;
        c3899eS0.R = c8720wS0;
        c3899eS0.S = null;
        c3899eS0.V = 2;
        return R03.b(jA, c3899eS0) == xu ? xu : c8720wS0;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b7 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0033, B:35:0x00ad, B:37:0x00b7, B:38:0x00bf), top: B:47:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Context context, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4167fS0 c4167fS0;
        C7916tS0 c7916tS0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C7916tS0 c7916tS1;
        HT0 ht0;
        C6313nT0 c6313nT0;
        if (interfaceC4174fU instanceof C4167fS0) {
            c4167fS0 = (C4167fS0) interfaceC4174fU;
            int i2 = c4167fS0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4167fS0.W = i2 - Integer.MIN_VALUE;
            } else {
                c4167fS0 = new C4167fS0(this, interfaceC4174fU);
            }
        } else {
            c4167fS0 = new C4167fS0(this, interfaceC4174fU);
        }
        Object obj = c4167fS0.U;
        XU xu = XU.O;
        int i3 = c4167fS0.W;
        UG2 ug2 = UG2.a;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                if (((C3632dS0) d.getValue()).a) {
                    return ug2;
                }
                c4167fS0.R = this;
                c4167fS0.S = context;
                C0772Hk1 c0772Hk1 = c;
                c4167fS0.T = c0772Hk1;
                c4167fS0.W = 1;
                if (c0772Hk1.d(c4167fS0, null) == xu) {
                    return xu;
                }
                c7916tS0 = this;
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ht0 = (HT0) c4167fS0.T;
                    interfaceC0460Ek2 = (InterfaceC0460Ek1) c4167fS0.S;
                    c7916tS1 = c4167fS0.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek2 = interfaceC0460Ek2;
                        C2829aS0 c2829aS0 = (C2829aS0) obj;
                        i = c2829aS0;
                        h = ht0;
                        c6313nT0 = c2829aS0.b;
                        if (c6313nT0 != null) {
                            s = AbstractC9048xf3.b(c6313nT0.d);
                        }
                        a.j();
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        c7916tS1.getClass();
                        d();
                        return ug2;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                InterfaceC0460Ek1 interfaceC0460Ek3 = (InterfaceC0460Ek1) c4167fS0.T;
                Context context2 = (Context) c4167fS0.S;
                c7916tS0 = c4167fS0.R;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek3;
                context = context2;
            }
            if (h != null) {
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                return ug2;
            }
            HT0 ht1 = new HT0(new File(context.getApplicationContext().getFilesDir(), "ludo.json"));
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C4435gS0 c4435gS0 = new C4435gS0(ht1, null);
            c4167fS0.R = c7916tS0;
            c4167fS0.S = interfaceC0460Ek1;
            c4167fS0.T = ht1;
            c4167fS0.W = 2;
            Object objH = AbstractC5030if3.h(executorC8203uX, c4435gS0, c4167fS0);
            if (objH == xu) {
                return xu;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
            c7916tS1 = c7916tS0;
            obj = objH;
            ht0 = ht1;
            C2829aS0 c2829aS1 = (C2829aS0) obj;
            i = c2829aS1;
            h = ht0;
            c6313nT0 = c2829aS1.b;
            if (c6313nT0 != null) {
                s = AbstractC9048xf3.b(c6313nT0.d);
            }
            a.j();
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            c7916tS1.getClass();
            d();
            return ug2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x008c A[Catch: all -> 0x008f, TRY_LEAVE, TryCatch #1 {all -> 0x008f, blocks: (B:32:0x0086, B:34:0x008c), top: B:42:0x0086 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final Object e(int i2, InterfaceC4174fU interfaceC4174fU, boolean z) {
        C4971iS0 c4971iS0;
        C7916tS0 c7916tS0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        ?? r9;
        C7916tS0 c7916tS1;
        boolean z2;
        C3364cS0 c3364cS0;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        if (interfaceC4174fU instanceof C4971iS0) {
            c4971iS0 = (C4971iS0) interfaceC4174fU;
            int i3 = c4971iS0.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4971iS0.X = i3 - Integer.MIN_VALUE;
            } else {
                c4971iS0 = new C4971iS0(this, interfaceC4174fU);
            }
        } else {
            c4971iS0 = new C4971iS0(this, interfaceC4174fU);
        }
        Object obj = c4971iS0.V;
        XU xu = XU.O;
        int i4 = c4971iS0.X;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    boolean z3 = c4971iS0.U;
                    i2 = c4971iS0.T;
                    InterfaceC0460Ek1 interfaceC0460Ek2 = c4971iS0.S;
                    c7916tS0 = c4971iS0.R;
                    Gg3.i(obj);
                    r9 = z3;
                    interfaceC0460Ek1 = interfaceC0460Ek2;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = c4971iS0.U;
                    InterfaceC0460Ek1 interfaceC0460Ek3 = c4971iS0.S;
                    c7916tS1 = c4971iS0.R;
                    Gg3.i(obj);
                    z = interfaceC0460Ek3;
                }
                c3364cS0 = (C3364cS0) obj;
                ((C0772Hk1) z).f(null);
                if (c3364cS0.a == 0) {
                    if (z2) {
                        try {
                            C9203yF c9203yF = C9203yF.a;
                            interfaceC0035Ai0 = C9203yF.y;
                            if (interfaceC0035Ai0 != null) {
                                interfaceC0035Ai0.a();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    c7916tS1.getClass();
                    d();
                }
                return c3364cS0;
            }
            Gg3.i(obj);
            C0772Hk1 c0772Hk1 = c;
            c4971iS0.R = this;
            c4971iS0.S = c0772Hk1;
            c4971iS0.T = i2;
            c4971iS0.U = z;
            c4971iS0.X = 1;
            if (c0772Hk1.d(c4971iS0, null) == xu) {
                return xu;
            }
            c7916tS0 = this;
            interfaceC0460Ek1 = c0772Hk1;
            r9 = z;
            C7916tS0 c7916tS2 = a;
            c4971iS0.R = c7916tS0;
            c4971iS0.S = interfaceC0460Ek1;
            c4971iS0.U = r9;
            c4971iS0.X = 2;
            Object objF = c7916tS2.f(i2, c4971iS0);
            if (objF == xu) {
                return xu;
            }
            c7916tS1 = c7916tS0;
            ?? r6 = r9;
            obj = objF;
            z2 = r6 == true ? 1 : 0;
            z = interfaceC0460Ek1;
            c3364cS0 = (C3364cS0) obj;
            ((C0772Hk1) z).f(null);
            if (c3364cS0.a == 0) {
                if (z2) {
                    C9203yF c9203yF2 = C9203yF.a;
                    interfaceC0035Ai0 = C9203yF.y;
                    if (interfaceC0035Ai0 != null) {
                        interfaceC0035Ai0.a();
                    }
                }
                c7916tS1.getClass();
                d();
            }
            return c3364cS0;
        } catch (Throwable th) {
            ((C0772Hk1) z).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f(int i2, InterfaceC4174fU interfaceC4174fU) {
        C5237jS0 c5237jS0;
        C6313nT0 c6313nT0;
        FT0 ft0;
        int i3;
        List list;
        FT0 ft1;
        if (interfaceC4174fU instanceof C5237jS0) {
            c5237jS0 = (C5237jS0) interfaceC4174fU;
            int i4 = c5237jS0.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c5237jS0.X = i4 - Integer.MIN_VALUE;
            } else {
                c5237jS0 = new C5237jS0(this, interfaceC4174fU);
            }
        } else {
            c5237jS0 = new C5237jS0(this, interfaceC4174fU);
        }
        Object obj = c5237jS0.V;
        Object obj2 = XU.O;
        int i5 = c5237jS0.X;
        if (i5 == 0) {
            Gg3.i(obj);
            C6313nT0 c6313nT1 = i.b;
            if (c6313nT1 == null) {
                return new C3364cS0(1, 0, null, null, null, 0, null, 126);
            }
            FT0 ft2 = c6313nT1.a;
            if (ft2.e()) {
                return new C3364cS0(2, 0, null, null, ft2, c6313nT1.b, null, 78);
            }
            int i6 = ft2.c;
            int i7 = c6313nT1.b;
            if (i6 != i7 || p) {
                return new C3364cS0(3, 0, null, null, ft2, i7, null, 78);
            }
            int i8 = c6313nT1.c;
            if (i8 == 0) {
                return new C3364cS0(4, 0, null, null, ft2, i7, null, 78);
            }
            List listH = ft2.h(i8);
            if (!listH.contains(new Integer(i2))) {
                return new C3364cS0(6, c6313nT1.c, listH, null, ft2, c6313nT1.b, null, 72);
            }
            C8184uS0 c8184uS0 = new C8184uS0(i8, i2, false);
            c5237jS0.R = c6313nT1;
            c5237jS0.S = ft2;
            c5237jS0.T = listH;
            c5237jS0.U = i8;
            c5237jS0.X = 1;
            Object objB = b(c8184uS0, c5237jS0);
            if (objB == obj2) {
                return obj2;
            }
            c6313nT0 = c6313nT1;
            ft0 = ft2;
            i3 = i8;
            list = listH;
            obj = objB;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i9 = c5237jS0.U;
            List list2 = (List) c5237jS0.T;
            FT0 ft3 = c5237jS0.S;
            c6313nT0 = c5237jS0.R;
            Gg3.i(obj);
            i3 = i9;
            list = list2;
            ft0 = ft3;
        }
        C8720wS0 c8720wS0 = (C8720wS0) obj;
        if (c8720wS0 == null) {
            return new C3364cS0(6, 0, null, null, ft0, c6313nT0.b, null, 78);
        }
        List listSingletonList = Collections.singletonList(c8720wS0);
        C6313nT0 c6313nT2 = i.b;
        if (c6313nT2 == null || (ft1 = c6313nT2.a) == null) {
            ft1 = j;
        }
        return new C3364cS0(0, i3, list, listSingletonList, ft1, c6313nT0.b, null, 65);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object g(int i2, ZR0 zr0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C5505kS0 c5505kS0;
        ZR0 zr1;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        int i3;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        int iIntValue;
        int i4;
        FT0 ft0;
        if (interfaceC4174fU instanceof C5505kS0) {
            c5505kS0 = (C5505kS0) interfaceC4174fU;
            int i5 = c5505kS0.W;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c5505kS0.W = i5 - Integer.MIN_VALUE;
            } else {
                c5505kS0 = new C5505kS0(this, interfaceC4174fU);
            }
        } else {
            c5505kS0 = new C5505kS0(this, interfaceC4174fU);
        }
        Object obj = c5505kS0.U;
        XU xu = XU.O;
        int i6 = c5505kS0.W;
        C7916tS0 c7916tS0 = a;
        try {
            if (i6 == 0) {
                Gg3.i(obj);
                zr1 = zr0;
                c5505kS0.S = zr1;
                C0772Hk1 c0772Hk1 = c;
                c5505kS0.T = c0772Hk1;
                c5505kS0.R = i2;
                c5505kS0.W = 1;
                if (c0772Hk1.d(c5505kS0, null) == xu) {
                    return xu;
                }
                interfaceC0460Ek1 = c0772Hk1;
                i3 = i2;
            } else {
                if (i6 != 1) {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i7 = c5505kS0.R;
                    FT0 ft1 = (FT0) c5505kS0.T;
                    interfaceC0460Ek2 = (InterfaceC0460Ek1) c5505kS0.S;
                    try {
                        Gg3.i(obj);
                        i4 = i7;
                        ft0 = ft1;
                        c7916tS0.j();
                        C3364cS0 c3364cS0 = new C3364cS0(0, 0, null, null, ft0, i4, null, 79);
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        d();
                        return c3364cS0;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                i3 = c5505kS0.R;
                interfaceC0460Ek1 = (InterfaceC0460Ek1) c5505kS0.T;
                ZR0 zr2 = (ZR0) c5505kS0.S;
                Gg3.i(obj);
                zr1 = zr2;
            }
            int i8 = AbstractC9316yf3.i(i3, 2, 4);
            Set set = FT0.g;
            List listF = C6718oz0.f(i8);
            if (zr1 != null) {
                Integer num = new Integer(listF.indexOf(zr1));
                if (num.intValue() < 0) {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
            } else {
                iIntValue = 0;
            }
            C2020Tk2 c2020Tk2 = r;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            long jNanoTime = System.nanoTime();
            s = AbstractC9048xf3.b(jNanoTime);
            FT0 ft0P = C6718oz0.p(i8);
            i = C2829aS0.a(i, new C6313nT0(ft0P, iIntValue, 0, jNanoTime, 0, System.currentTimeMillis()));
            j = null;
            k = 0;
            l = -1;
            n = null;
            p = false;
            u.b();
            c5505kS0.S = interfaceC0460Ek1;
            c5505kS0.T = ft0P;
            c5505kS0.R = iIntValue;
            c5505kS0.W = 2;
            if (h(c5505kS0) == xu) {
                return xu;
            }
            i4 = iIntValue;
            ft0 = ft0P;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            c7916tS0.j();
            C3364cS0 c3364cS1 = new C3364cS0(0, 0, null, null, ft0, i4, null, 79);
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            d();
            return c3364cS1;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0122 A[Catch: all -> 0x00ac, TryCatch #3 {all -> 0x00ac, blocks: (B:61:0x011c, B:63:0x0122, B:64:0x0132, B:34:0x0096, B:36:0x009c, B:39:0x00b0, B:41:0x00b8, B:42:0x00d3, B:44:0x00d9, B:47:0x00df, B:49:0x00e8, B:86:0x01b4), top: B:99:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0132 A[Catch: all -> 0x00ac, TRY_LEAVE, TryCatch #3 {all -> 0x00ac, blocks: (B:61:0x011c, B:63:0x0122, B:64:0x0132, B:34:0x0096, B:36:0x009c, B:39:0x00b0, B:41:0x00b8, B:42:0x00d3, B:44:0x00d9, B:47:0x00df, B:49:0x00e8, B:86:0x01b4), top: B:99:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0153 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0154  */
    /* JADX WARN: Code duplicated, block: B:70:0x0171 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0172  */
    /* JADX WARN: Code duplicated, block: B:74:0x017f A[Catch: all -> 0x0183, TryCatch #0 {all -> 0x0183, blocks: (B:72:0x017b, B:74:0x017f, B:77:0x0186, B:79:0x0194, B:84:0x019e, B:83:0x019b), top: B:93:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0194 A[Catch: all -> 0x0183, TryCatch #0 {all -> 0x0183, blocks: (B:72:0x017b, B:74:0x017f, B:77:0x0186, B:79:0x0194, B:84:0x019e, B:83:0x019b), top: B:93:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x019b A[Catch: all -> 0x0183, TryCatch #0 {all -> 0x0183, blocks: (B:72:0x017b, B:74:0x017f, B:77:0x0186, B:79:0x0194, B:84:0x019e, B:83:0x019b), top: B:93:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01d4  */
    public final Object i(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C6041mS0 c6041mS0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C7916tS0 c7916tS0;
        C6313nT0 c6313nT0;
        C3364cS0 c3364cS0;
        ArrayList arrayList;
        int i2;
        C7916tS0 c7916tS1;
        C6313nT0 c6313nT1;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        ArrayList arrayList2;
        C6313nT0 c6313nT2;
        C8184uS0 c8184uS0C;
        C8184uS0 c8184uS0;
        C6313nT0 c6313nT3;
        C6313nT0 c6313nT4;
        ArrayList arrayList3;
        InterfaceC0460Ek1 interfaceC0460Ek4;
        int i3;
        C3364cS0 c3364cS1;
        Object objB;
        int i4;
        C6313nT0 c6313nT5;
        ArrayList arrayList4;
        InterfaceC0460Ek1 interfaceC0460Ek5;
        C7916tS0 c7916tS2;
        C8720wS0 c8720wS0;
        C6313nT0 c6313nT6;
        FT0 ft0;
        if (interfaceC4174fU instanceof C6041mS0) {
            c6041mS0 = (C6041mS0) interfaceC4174fU;
            int i5 = c6041mS0.a0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c6041mS0.a0 = i5 - Integer.MIN_VALUE;
            } else {
                c6041mS0 = new C6041mS0(this, interfaceC4174fU);
            }
        } else {
            c6041mS0 = new C6041mS0(this, interfaceC4174fU);
        }
        Object obj = c6041mS0.Y;
        XU xu = XU.O;
        int i6 = c6041mS0.a0;
        C7916tS0 c7916tS3 = a;
        try {
            try {
                if (i6 == 0) {
                    Gg3.i(obj);
                    c6041mS0.R = this;
                    C0772Hk1 c0772Hk1 = c;
                    c6041mS0.S = c0772Hk1;
                    c6041mS0.a0 = 1;
                    if (c0772Hk1.d(c6041mS0, null) == xu) {
                        return xu;
                    }
                    interfaceC0460Ek2 = c0772Hk1;
                    c7916tS0 = this;
                } else {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            arrayList2 = c6041mS0.U;
                            c6313nT1 = c6041mS0.T;
                            interfaceC0460Ek3 = c6041mS0.S;
                            c7916tS1 = c6041mS0.R;
                            Gg3.i(obj);
                            c3364cS1 = (C3364cS0) obj;
                            if (c3364cS1.a != 0 || (true ^ c3364cS1.d.isEmpty())) {
                                c3364cS0 = c3364cS1;
                                interfaceC0460Ek2 = interfaceC0460Ek3;
                                c7916tS0 = c7916tS1;
                            } else {
                                i2 = c3364cS1.b;
                                c7916tS0 = c7916tS1;
                                arrayList = arrayList2;
                                interfaceC0460Ek2 = interfaceC0460Ek3;
                                c6313nT0 = c6313nT1;
                                c6313nT2 = i.b;
                                if (c6313nT2 == null) {
                                    c3364cS0 = new C3364cS0(1, 0, null, null, null, 0, null, 126);
                                } else {
                                    c8184uS0C = AbstractC6652oi3.c(c6313nT2.a, i2, s);
                                    c6041mS0.R = c7916tS0;
                                    c6041mS0.S = interfaceC0460Ek2;
                                    c6041mS0.T = c6313nT0;
                                    c6041mS0.U = arrayList;
                                    c6041mS0.V = c6313nT2;
                                    c6041mS0.W = c8184uS0C;
                                    c6041mS0.X = i2;
                                    c6041mS0.a0 = 3;
                                    if (R03.b(500L, c6041mS0) == xu) {
                                        return xu;
                                    }
                                    c8184uS0 = c8184uS0C;
                                    c6313nT3 = c6313nT2;
                                    c6313nT4 = c6313nT0;
                                    arrayList3 = arrayList;
                                    interfaceC0460Ek4 = interfaceC0460Ek2;
                                    i3 = i2;
                                    c6041mS0.R = c7916tS0;
                                    c6041mS0.S = interfaceC0460Ek4;
                                    c6041mS0.T = c6313nT4;
                                    c6041mS0.U = arrayList3;
                                    c6041mS0.V = c6313nT3;
                                    c6041mS0.W = null;
                                    c6041mS0.X = i3;
                                    c6041mS0.a0 = 4;
                                    objB = c7916tS3.b(c8184uS0, c6041mS0);
                                    if (objB == xu) {
                                        return xu;
                                    }
                                    i4 = i3;
                                    c6313nT5 = c6313nT3;
                                    arrayList4 = arrayList3;
                                    interfaceC0460Ek5 = interfaceC0460Ek4;
                                    c7916tS2 = c7916tS0;
                                    obj = objB;
                                    c8720wS0 = (C8720wS0) obj;
                                    if (c8720wS0 != null) {
                                        arrayList4.add(c8720wS0);
                                    }
                                    List listH = c6313nT5.a.h(i4);
                                    c6313nT6 = i.b;
                                    if (c6313nT6 != null) {
                                        ft0 = j;
                                    } else {
                                        ft0 = j;
                                    }
                                    interfaceC0460Ek2 = interfaceC0460Ek5;
                                    C7916tS0 c7916tS4 = c7916tS2;
                                    c3364cS0 = new C3364cS0(0, i4, listH, arrayList4, ft0, c6313nT4.b, null, 65);
                                    c7916tS0 = c7916tS4;
                                }
                            }
                            ((C0772Hk1) interfaceC0460Ek2).f(null);
                            if (c3364cS0.a == 0) {
                                c7916tS0.getClass();
                                d();
                            }
                            return c3364cS0;
                        }
                        if (i6 != 3) {
                            if (i6 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i7 = c6041mS0.X;
                            c6313nT5 = c6041mS0.V;
                            ArrayList arrayList5 = c6041mS0.U;
                            c6313nT4 = c6041mS0.T;
                            interfaceC0460Ek1 = c6041mS0.S;
                            c7916tS2 = c6041mS0.R;
                            try {
                                Gg3.i(obj);
                                interfaceC0460Ek5 = interfaceC0460Ek1;
                                arrayList4 = arrayList5;
                                i4 = i7;
                                try {
                                    c8720wS0 = (C8720wS0) obj;
                                    if (c8720wS0 != null) {
                                        arrayList4.add(c8720wS0);
                                    }
                                    List listH2 = c6313nT5.a.h(i4);
                                    c6313nT6 = i.b;
                                    if (c6313nT6 != null || (ft0 = c6313nT6.a) == null) {
                                        ft0 = j;
                                    }
                                    interfaceC0460Ek2 = interfaceC0460Ek5;
                                    C7916tS0 c7916tS5 = c7916tS2;
                                    c3364cS0 = new C3364cS0(0, i4, listH2, arrayList4, ft0, c6313nT4.b, null, 65);
                                    c7916tS0 = c7916tS5;
                                    ((C0772Hk1) interfaceC0460Ek2).f(null);
                                    if (c3364cS0.a == 0) {
                                        c7916tS0.getClass();
                                        d();
                                    }
                                    return c3364cS0;
                                } catch (Throwable th) {
                                    th = th;
                                    interfaceC0460Ek1 = interfaceC0460Ek5;
                                    ((C0772Hk1) interfaceC0460Ek1).f(null);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                ((C0772Hk1) interfaceC0460Ek1).f(null);
                                throw th;
                            }
                        }
                        i3 = c6041mS0.X;
                        c8184uS0 = c6041mS0.W;
                        c6313nT3 = c6041mS0.V;
                        arrayList3 = c6041mS0.U;
                        C6313nT0 c6313nT7 = c6041mS0.T;
                        interfaceC0460Ek4 = c6041mS0.S;
                        C7916tS0 c7916tS6 = c6041mS0.R;
                        Gg3.i(obj);
                        c6313nT4 = c6313nT7;
                        c7916tS0 = c7916tS6;
                        c6041mS0.R = c7916tS0;
                        c6041mS0.S = interfaceC0460Ek4;
                        c6041mS0.T = c6313nT4;
                        c6041mS0.U = arrayList3;
                        c6041mS0.V = c6313nT3;
                        c6041mS0.W = null;
                        c6041mS0.X = i3;
                        c6041mS0.a0 = 4;
                        objB = c7916tS3.b(c8184uS0, c6041mS0);
                        if (objB == xu) {
                            return xu;
                        }
                        i4 = i3;
                        c6313nT5 = c6313nT3;
                        arrayList4 = arrayList3;
                        interfaceC0460Ek5 = interfaceC0460Ek4;
                        c7916tS2 = c7916tS0;
                        obj = objB;
                        c8720wS0 = (C8720wS0) obj;
                        if (c8720wS0 != null) {
                            arrayList4.add(c8720wS0);
                        }
                        List listH3 = c6313nT5.a.h(i4);
                        c6313nT6 = i.b;
                        if (c6313nT6 != null) {
                            ft0 = j;
                        } else {
                            ft0 = j;
                        }
                        interfaceC0460Ek2 = interfaceC0460Ek5;
                        C7916tS0 c7916tS7 = c7916tS2;
                        c3364cS0 = new C3364cS0(0, i4, listH3, arrayList4, ft0, c6313nT4.b, null, 65);
                        c7916tS0 = c7916tS7;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        if (c3364cS0.a == 0) {
                            c7916tS0.getClass();
                            d();
                        }
                        return c3364cS0;
                    }
                    interfaceC0460Ek2 = c6041mS0.S;
                    C7916tS0 c7916tS8 = c6041mS0.R;
                    Gg3.i(obj);
                    c7916tS0 = c7916tS8;
                }
                c6313nT0 = i.b;
                if (c6313nT0 == null) {
                    c3364cS0 = new C3364cS0(1, 0, null, null, null, 0, null, 126);
                } else {
                    FT0 ft1 = c6313nT0.a;
                    if (ft1.e()) {
                        c3364cS0 = new C3364cS0(2, 0, null, null, ft1, c6313nT0.b, null, 78);
                    } else {
                        int i8 = ft1.c;
                        int i9 = c6313nT0.b;
                        if (i8 != i9 || p) {
                            c3364cS0 = new C3364cS0(3, 0, null, null, ft1, i9, null, 78);
                        } else {
                            arrayList = new ArrayList();
                            i2 = c6313nT0.c;
                            if (i2 == 0) {
                                c6041mS0.R = c7916tS0;
                                c6041mS0.S = interfaceC0460Ek2;
                                c6041mS0.T = c6313nT0;
                                c6041mS0.U = arrayList;
                                c6041mS0.a0 = 2;
                                Object objM = c7916tS3.m(c6041mS0);
                                if (objM == xu) {
                                    return xu;
                                }
                                c7916tS1 = c7916tS0;
                                obj = objM;
                                c6313nT1 = c6313nT0;
                                interfaceC0460Ek3 = interfaceC0460Ek2;
                                arrayList2 = arrayList;
                                c3364cS1 = (C3364cS0) obj;
                                if (c3364cS1.a != 0) {
                                    i2 = c3364cS1.b;
                                    c7916tS0 = c7916tS1;
                                    arrayList = arrayList2;
                                    interfaceC0460Ek2 = interfaceC0460Ek3;
                                    c6313nT0 = c6313nT1;
                                    c6313nT2 = i.b;
                                    if (c6313nT2 == null) {
                                        c3364cS0 = new C3364cS0(1, 0, null, null, null, 0, null, 126);
                                    } else {
                                        c8184uS0C = AbstractC6652oi3.c(c6313nT2.a, i2, s);
                                        c6041mS0.R = c7916tS0;
                                        c6041mS0.S = interfaceC0460Ek2;
                                        c6041mS0.T = c6313nT0;
                                        c6041mS0.U = arrayList;
                                        c6041mS0.V = c6313nT2;
                                        c6041mS0.W = c8184uS0C;
                                        c6041mS0.X = i2;
                                        c6041mS0.a0 = 3;
                                        if (R03.b(500L, c6041mS0) == xu) {
                                            return xu;
                                        }
                                        c8184uS0 = c8184uS0C;
                                        c6313nT3 = c6313nT2;
                                        c6313nT4 = c6313nT0;
                                        arrayList3 = arrayList;
                                        interfaceC0460Ek4 = interfaceC0460Ek2;
                                        i3 = i2;
                                        c6041mS0.R = c7916tS0;
                                        c6041mS0.S = interfaceC0460Ek4;
                                        c6041mS0.T = c6313nT4;
                                        c6041mS0.U = arrayList3;
                                        c6041mS0.V = c6313nT3;
                                        c6041mS0.W = null;
                                        c6041mS0.X = i3;
                                        c6041mS0.a0 = 4;
                                        objB = c7916tS3.b(c8184uS0, c6041mS0);
                                        if (objB == xu) {
                                            return xu;
                                        }
                                        i4 = i3;
                                        c6313nT5 = c6313nT3;
                                        arrayList4 = arrayList3;
                                        interfaceC0460Ek5 = interfaceC0460Ek4;
                                        c7916tS2 = c7916tS0;
                                        obj = objB;
                                        c8720wS0 = (C8720wS0) obj;
                                        if (c8720wS0 != null) {
                                            arrayList4.add(c8720wS0);
                                        }
                                        List listH4 = c6313nT5.a.h(i4);
                                        c6313nT6 = i.b;
                                        if (c6313nT6 != null) {
                                            ft0 = j;
                                        } else {
                                            ft0 = j;
                                        }
                                        interfaceC0460Ek2 = interfaceC0460Ek5;
                                        C7916tS0 c7916tS9 = c7916tS2;
                                        c3364cS0 = new C3364cS0(0, i4, listH4, arrayList4, ft0, c6313nT4.b, null, 65);
                                        c7916tS0 = c7916tS9;
                                    }
                                }
                                c3364cS0 = c3364cS1;
                                interfaceC0460Ek2 = interfaceC0460Ek3;
                                c7916tS0 = c7916tS1;
                            } else {
                                c6313nT2 = i.b;
                                if (c6313nT2 == null) {
                                    c3364cS0 = new C3364cS0(1, 0, null, null, null, 0, null, 126);
                                } else {
                                    c8184uS0C = AbstractC6652oi3.c(c6313nT2.a, i2, s);
                                    c6041mS0.R = c7916tS0;
                                    c6041mS0.S = interfaceC0460Ek2;
                                    c6041mS0.T = c6313nT0;
                                    c6041mS0.U = arrayList;
                                    c6041mS0.V = c6313nT2;
                                    c6041mS0.W = c8184uS0C;
                                    c6041mS0.X = i2;
                                    c6041mS0.a0 = 3;
                                    if (R03.b(500L, c6041mS0) == xu) {
                                        return xu;
                                    }
                                    c8184uS0 = c8184uS0C;
                                    c6313nT3 = c6313nT2;
                                    c6313nT4 = c6313nT0;
                                    arrayList3 = arrayList;
                                    interfaceC0460Ek4 = interfaceC0460Ek2;
                                    i3 = i2;
                                    c6041mS0.R = c7916tS0;
                                    c6041mS0.S = interfaceC0460Ek4;
                                    c6041mS0.T = c6313nT4;
                                    c6041mS0.U = arrayList3;
                                    c6041mS0.V = c6313nT3;
                                    c6041mS0.W = null;
                                    c6041mS0.X = i3;
                                    c6041mS0.a0 = 4;
                                    objB = c7916tS3.b(c8184uS0, c6041mS0);
                                    if (objB == xu) {
                                        return xu;
                                    }
                                    i4 = i3;
                                    c6313nT5 = c6313nT3;
                                    arrayList4 = arrayList3;
                                    interfaceC0460Ek5 = interfaceC0460Ek4;
                                    c7916tS2 = c7916tS0;
                                    obj = objB;
                                    c8720wS0 = (C8720wS0) obj;
                                    if (c8720wS0 != null) {
                                        arrayList4.add(c8720wS0);
                                    }
                                    List listH5 = c6313nT5.a.h(i4);
                                    c6313nT6 = i.b;
                                    if (c6313nT6 != null) {
                                        ft0 = j;
                                    } else {
                                        ft0 = j;
                                    }
                                    interfaceC0460Ek2 = interfaceC0460Ek5;
                                    C7916tS0 c7916tS10 = c7916tS2;
                                    c3364cS0 = new C3364cS0(0, i4, listH5, arrayList4, ft0, c6313nT4.b, null, 65);
                                    c7916tS0 = c7916tS10;
                                }
                            }
                        }
                    }
                }
                ((C0772Hk1) interfaceC0460Ek2).f(null);
                if (c3364cS0.a == 0) {
                    c7916tS0.getClass();
                    d();
                }
                return c3364cS0;
            } catch (Throwable th3) {
                th = th3;
                interfaceC0460Ek1 = interfaceC0460Ek2;
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            interfaceC0460Ek1 = interfaceC0460Ek4;
        }
    }

    public final synchronized void j() {
        FT0 ft0;
        int i2;
        try {
            C6313nT0 c6313nT0 = i.b;
            if (c6313nT0 == null || (ft0 = c6313nT0.a) == null) {
                ft0 = j;
            }
            FT0 ft1 = ft0;
            boolean z = (c6313nT0 == null || c6313nT0.a.e() || c6313nT0.a.c != c6313nT0.b || c6313nT0.c == 0 || p) ? false : true;
            q++;
            C2544Yl2 c2544Yl2 = d;
            boolean z2 = c6313nT0 != null;
            int i3 = c6313nT0 != null ? c6313nT0.b : ((C3632dS0) c2544Yl2.getValue()).d;
            if (c6313nT0 == null || (i2 = c6313nT0.c) == 0) {
                i2 = k;
            }
            C3632dS0 c3632dS0 = new C3632dS0(true, ft1, z2, i3, i2, (c6313nT0 == null || c6313nT0.c == 0) ? l : c6313nT0.b, m, z, z ? c6313nT0.a.h(c6313nT0.c) : Q50.O, n, o, p, i.a, q);
            c2544Yl2.getClass();
            c2544Yl2.j(null, c3632dS0);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object k(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C6309nS0 c6309nS0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C6313nT0 c6313nT0;
        C3364cS0 c3364cS0;
        if (interfaceC4174fU instanceof C6309nS0) {
            c6309nS0 = (C6309nS0) interfaceC4174fU;
            int i2 = c6309nS0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6309nS0.V = i2 - Integer.MIN_VALUE;
            } else {
                c6309nS0 = new C6309nS0(this, interfaceC4174fU);
            }
        } else {
            c6309nS0 = new C6309nS0(this, interfaceC4174fU);
        }
        Object obj = c6309nS0.T;
        XU xu = XU.O;
        int i3 = c6309nS0.V;
        C7916tS0 c7916tS0 = a;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                C0772Hk1 c0772Hk1 = c;
                c6309nS0.R = c0772Hk1;
                c6309nS0.V = 1;
                if (c0772Hk1.d(c6309nS0, null) == xu) {
                    return xu;
                }
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6313nT0 = c6309nS0.S;
                    interfaceC0460Ek2 = c6309nS0.R;
                    try {
                        Gg3.i(obj);
                        c7916tS0.j();
                        c3364cS0 = new C3364cS0(0, 0, null, null, c6313nT0.a, c6313nT0.b, null, 79);
                        interfaceC0460Ek1 = interfaceC0460Ek2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return c3364cS0;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                interfaceC0460Ek1 = c6309nS0.R;
                Gg3.i(obj);
            }
            C6313nT0 c6313nT1 = i.b;
            if (c6313nT1 == null) {
                c3364cS0 = new C3364cS0(1, 0, null, null, null, 0, null, 126);
            } else {
                C2020Tk2 c2020Tk2 = r;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                p = false;
                j = c6313nT1.a;
                GT0 gt0 = i.a;
                i = new C2829aS0(new GT0(gt0.a + 1, gt0.b), null);
                u.b();
                c6309nS0.R = interfaceC0460Ek1;
                c6309nS0.S = c6313nT1;
                c6309nS0.V = 2;
                if (h(c6309nS0) == xu) {
                    return xu;
                }
                c6313nT0 = c6313nT1;
                interfaceC0460Ek2 = interfaceC0460Ek1;
                c7916tS0.j();
                c3364cS0 = new C3364cS0(0, 0, null, null, c6313nT0.a, c6313nT0.b, null, 79);
                interfaceC0460Ek1 = interfaceC0460Ek2;
            }
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return c3364cS0;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C6577oS0 c6577oS0;
        C7916tS0 c7916tS0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Throwable th;
        C7916tS0 c7916tS1;
        C3364cS0 c3364cS0;
        if (interfaceC4174fU instanceof C6577oS0) {
            c6577oS0 = (C6577oS0) interfaceC4174fU;
            int i2 = c6577oS0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6577oS0.V = i2 - Integer.MIN_VALUE;
            } else {
                c6577oS0 = new C6577oS0(this, interfaceC4174fU);
            }
        } else {
            c6577oS0 = new C6577oS0(this, interfaceC4174fU);
        }
        Object obj = c6577oS0.T;
        XU xu = XU.O;
        int i3 = c6577oS0.V;
        try {
            if (i3 == 0) {
                Gg3.i(obj);
                c6577oS0.R = this;
                C0772Hk1 c0772Hk1 = c;
                c6577oS0.S = c0772Hk1;
                c6577oS0.V = 1;
                if (c0772Hk1.d(c6577oS0, null) == xu) {
                    return xu;
                }
                c7916tS0 = this;
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = c6577oS0.S;
                    c7916tS1 = c6577oS0.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek2 = interfaceC0460Ek2;
                        c3364cS0 = (C3364cS0) obj;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        if (c3364cS0.a == 0) {
                            c7916tS1.getClass();
                            d();
                        }
                        return c3364cS0;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                InterfaceC0460Ek1 interfaceC0460Ek3 = c6577oS0.S;
                c7916tS0 = c6577oS0.R;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek3;
            }
            C7916tS0 c7916tS2 = a;
            c6577oS0.R = c7916tS0;
            c6577oS0.S = interfaceC0460Ek1;
            c6577oS0.V = 2;
            Object objM = c7916tS2.m(c6577oS0);
            if (objM == xu) {
                return xu;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
            obj = objM;
            c7916tS1 = c7916tS0;
            c3364cS0 = (C3364cS0) obj;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            if (c3364cS0.a == 0) {
                c7916tS1.getClass();
                d();
            }
            return c3364cS0;
        } catch (Throwable th3) {
            interfaceC0460Ek2 = interfaceC0460Ek1;
            th = th3;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0140  */
    /* JADX WARN: Code duplicated, block: B:49:0x015d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0171 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x017a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0181  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object m(InterfaceC4174fU interfaceC4174fU) {
        C6845pS0 c6845pS0;
        C6313nT0 c6313nT0;
        FT0 ft0;
        int iG;
        C7916tS0 c7916tS0;
        FT0 ft1;
        C7916tS0 c7916tS1;
        C6313nT0 c6313nT1;
        List listH;
        C8184uS0 c8184uS0;
        Object objB;
        List list;
        int i2;
        C6313nT0 c6313nT2;
        FT0 ft2;
        C8720wS0 c8720wS0;
        C6313nT0 c6313nT3;
        FT0 ft3;
        if (interfaceC4174fU instanceof C6845pS0) {
            c6845pS0 = (C6845pS0) interfaceC4174fU;
            int i3 = c6845pS0.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6845pS0.Y = i3 - Integer.MIN_VALUE;
            } else {
                c6845pS0 = new C6845pS0(this, interfaceC4174fU);
            }
        } else {
            c6845pS0 = new C6845pS0(this, interfaceC4174fU);
        }
        Object obj = c6845pS0.W;
        XU xu = XU.O;
        int i4 = c6845pS0.Y;
        if (i4 != 0) {
            if (i4 == 1) {
                iG = c6845pS0.V;
                ft0 = (FT0) c6845pS0.T;
                C6313nT0 c6313nT4 = (C6313nT0) c6845pS0.S;
                c7916tS0 = (C7916tS0) c6845pS0.R;
                Gg3.i(obj);
                c6313nT0 = c6313nT4;
            } else if (i4 == 2) {
                iG = c6845pS0.V;
                ft1 = (FT0) c6845pS0.T;
                c6313nT1 = (C6313nT0) c6845pS0.S;
                c7916tS1 = (C7916tS0) c6845pS0.R;
                Gg3.i(obj);
                listH = ft1.h(iG);
                if (listH.size() > 1) {
                    p = false;
                    c7916tS1.j();
                    return new C3364cS0(0, iG, listH, null, ft1, c6313nT1.b, null, 73);
                }
                c6845pS0.R = c7916tS1;
                c6845pS0.S = c6313nT1;
                c6845pS0.T = ft1;
                c6845pS0.U = listH;
                c6845pS0.V = iG;
                c6845pS0.Y = 3;
                if (R03.b(500L, c6845pS0) == xu) {
                    return xu;
                }
                p = false;
                if (listH.isEmpty()) {
                    c8184uS0 = new C8184uS0(iG, -1, true);
                } else {
                    c8184uS0 = new C8184uS0(iG, ((Number) listH.get(0)).intValue(), false);
                }
                c6845pS0.R = c6313nT1;
                c6845pS0.S = ft1;
                c6845pS0.T = listH;
                c6845pS0.U = null;
                c6845pS0.V = iG;
                c6845pS0.Y = 4;
                objB = c7916tS1.b(c8184uS0, c6845pS0);
                if (objB == xu) {
                    return xu;
                }
                list = listH;
                obj = objB;
                i2 = iG;
                c6313nT2 = c6313nT1;
                ft2 = ft1;
            } else if (i4 == 3) {
                iG = c6845pS0.V;
                List list2 = (List) c6845pS0.U;
                ft1 = (FT0) c6845pS0.T;
                c6313nT1 = (C6313nT0) c6845pS0.S;
                c7916tS1 = (C7916tS0) c6845pS0.R;
                Gg3.i(obj);
                listH = list2;
                p = false;
                if (listH.isEmpty()) {
                    c8184uS0 = new C8184uS0(iG, -1, true);
                } else {
                    c8184uS0 = new C8184uS0(iG, ((Number) listH.get(0)).intValue(), false);
                }
                c6845pS0.R = c6313nT1;
                c6845pS0.S = ft1;
                c6845pS0.T = listH;
                c6845pS0.U = null;
                c6845pS0.V = iG;
                c6845pS0.Y = 4;
                objB = c7916tS1.b(c8184uS0, c6845pS0);
                if (objB == xu) {
                    return xu;
                }
                list = listH;
                obj = objB;
                i2 = iG;
                c6313nT2 = c6313nT1;
                ft2 = ft1;
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = c6845pS0.V;
                List list3 = (List) c6845pS0.T;
                FT0 ft4 = (FT0) c6845pS0.S;
                c6313nT2 = (C6313nT0) c6845pS0.R;
                Gg3.i(obj);
                list = list3;
                ft2 = ft4;
                i2 = i5;
            }
            c8720wS0 = (C8720wS0) obj;
            if (c8720wS0 == null) {
                return new C3364cS0(6, 0, null, null, ft2, c6313nT2.b, null, 78);
            }
            List listSingletonList = Collections.singletonList(c8720wS0);
            c6313nT3 = i.b;
            if (c6313nT3 != null || (ft3 = c6313nT3.a) == null) {
                ft3 = j;
            }
            return new C3364cS0(0, i2, list, listSingletonList, ft3, c6313nT2.b, null, 65);
        }
        Gg3.i(obj);
        c6313nT0 = i.b;
        if (c6313nT0 == null) {
            return new C3364cS0(1, 0, null, null, null, 0, null, 126);
        }
        ft0 = c6313nT0.a;
        if (ft0.e()) {
            return new C3364cS0(2, 0, null, null, ft0, c6313nT0.b, null, 78);
        }
        int i6 = ft0.c;
        int i7 = c6313nT0.b;
        if (i6 != i7 || p) {
            return new C3364cS0(3, 0, null, null, ft0, i7, null, 78);
        }
        int i8 = c6313nT0.c;
        if (i8 != 0) {
            return new C3364cS0(5, i8, ft0.h(i8), null, ft0, c6313nT0.b, null, 72);
        }
        iG = t.g(1, 7);
        k = iG;
        l = c6313nT0.b;
        m++;
        i = C2829aS0.a(i, C6313nT0.a(c6313nT0, null, iG, 0, 59));
        c6845pS0.R = this;
        c6845pS0.S = c6313nT0;
        c6845pS0.T = ft0;
        c6845pS0.V = iG;
        c6845pS0.Y = 1;
        if (h(c6845pS0) == xu) {
            return xu;
        }
        c7916tS0 = this;
        p = true;
        c7916tS0.j();
        c6845pS0.R = c7916tS0;
        c6845pS0.S = c6313nT0;
        c6845pS0.T = ft0;
        c6845pS0.V = iG;
        c6845pS0.Y = 2;
        if (R03.b(850L, c6845pS0) == xu) {
            return xu;
        }
        ft1 = ft0;
        c7916tS1 = c7916tS0;
        c6313nT1 = c6313nT0;
        listH = ft1.h(iG);
        if (listH.size() > 1) {
            p = false;
            c7916tS1.j();
            return new C3364cS0(0, iG, listH, null, ft1, c6313nT1.b, null, 73);
        }
        c6845pS0.R = c7916tS1;
        c6845pS0.S = c6313nT1;
        c6845pS0.T = ft1;
        c6845pS0.U = listH;
        c6845pS0.V = iG;
        c6845pS0.Y = 3;
        if (R03.b(500L, c6845pS0) == xu) {
            return xu;
        }
        p = false;
        if (listH.isEmpty()) {
            c8184uS0 = new C8184uS0(iG, -1, true);
        } else {
            c8184uS0 = new C8184uS0(iG, ((Number) listH.get(0)).intValue(), false);
        }
        c6845pS0.R = c6313nT1;
        c6845pS0.S = ft1;
        c6845pS0.T = listH;
        c6845pS0.U = null;
        c6845pS0.V = iG;
        c6845pS0.Y = 4;
        objB = c7916tS1.b(c8184uS0, c6845pS0);
        if (objB == xu) {
            return xu;
        }
        list = listH;
        obj = objB;
        i2 = iG;
        c6313nT2 = c6313nT1;
        ft2 = ft1;
        c8720wS0 = (C8720wS0) obj;
        if (c8720wS0 == null) {
            return new C3364cS0(6, 0, null, null, ft2, c6313nT2.b, null, 78);
        }
        List listSingletonList2 = Collections.singletonList(c8720wS0);
        c6313nT3 = i.b;
        if (c6313nT3 != null) {
            ft3 = j;
        } else {
            ft3 = j;
        }
        return new C3364cS0(0, i2, list, listSingletonList2, ft3, c6313nT2.b, null, 65);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x017e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object n(InterfaceC4174fU interfaceC4174fU, Integer num, String str) throws Throwable {
        C7113qS0 c7113qS0;
        String str2;
        Integer num2;
        C7916tS0 c7916tS0;
        C0772Hk1 c0772Hk1;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        C3364cS0 c3364cS0;
        C7916tS0 c7916tS1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        if (interfaceC4174fU instanceof C7113qS0) {
            c7113qS0 = (C7113qS0) interfaceC4174fU;
            int i2 = c7113qS0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7113qS0.X = i2 - Integer.MIN_VALUE;
            } else {
                c7113qS0 = new C7113qS0(this, interfaceC4174fU);
            }
        } else {
            c7113qS0 = new C7113qS0(this, interfaceC4174fU);
        }
        Object objF = c7113qS0.V;
        XU xu = XU.O;
        int i3 = c7113qS0.X;
        try {
            if (i3 == 0) {
                Gg3.i(objF);
                c7113qS0.R = this;
                str2 = str;
                c7113qS0.S = str2;
                num2 = num;
                c7113qS0.T = num2;
                C0772Hk1 c0772Hk2 = c;
                c7113qS0.U = c0772Hk2;
                c7113qS0.X = 1;
                if (c0772Hk2.d(c7113qS0, null) == xu) {
                    return xu;
                }
                c7916tS0 = this;
                c0772Hk1 = c0772Hk2;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) c7113qS0.S;
                    c7916tS1 = c7113qS0.R;
                    try {
                        Gg3.i(objF);
                        interfaceC0460Ek1 = interfaceC0460Ek1;
                        c3364cS0 = (C3364cS0) objF;
                        c7916tS0 = c7916tS1;
                        interfaceC0460Ek2 = interfaceC0460Ek1;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        if (c3364cS0.a == 0) {
                            u.b();
                            c7916tS0.getClass();
                            d();
                        }
                        return c3364cS0;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                C0772Hk1 c0772Hk3 = c7113qS0.U;
                Integer num3 = c7113qS0.T;
                String str3 = (String) c7113qS0.S;
                c7916tS0 = c7113qS0.R;
                Gg3.i(objF);
                str2 = str3;
                c0772Hk1 = c0772Hk3;
                num2 = num3;
            }
            C6313nT0 c6313nT0 = i.b;
            if (c6313nT0 == null) {
                c3364cS0 = new C3364cS0(1, 0, null, null, null, 0, null, 126);
                interfaceC0460Ek2 = c0772Hk1;
            } else {
                int i4 = c6313nT0.c;
                FT0 ft0 = c6313nT0.a;
                if (ft0.e()) {
                    c3364cS0 = new C3364cS0(2, 0, null, null, ft0, c6313nT0.b, null, 78);
                    interfaceC0460Ek2 = c0772Hk1;
                } else {
                    int i5 = ft0.c;
                    int i6 = c6313nT0.b;
                    if (i5 != i6 || p) {
                        c3364cS0 = new C3364cS0(3, 0, null, null, ft0, i6, null, 78);
                        interfaceC0460Ek2 = c0772Hk1;
                    } else if (i4 == 0) {
                        c3364cS0 = new C3364cS0(4, 0, null, null, ft0, i6, null, 78);
                        interfaceC0460Ek2 = c0772Hk1;
                    } else {
                        List listH = ft0.h(i4);
                        List list = ET0.a;
                        AbstractC8292ur abstractC8292urA = ET0.a(str2, ft0, c6313nT0.b, i4, listH);
                        if (!(abstractC8292urA instanceof DT0) && !(abstractC8292urA instanceof BT0) && num2 != null && new ZB0(1, 4, 1).e(num2.intValue())) {
                            abstractC8292urA = listH.contains(new Integer(num2.intValue() - 1)) ? new DT0(num2.intValue() - 1) : new BT0(num2.intValue() - 1);
                        }
                        if (abstractC8292urA instanceof DT0) {
                            C7916tS0 c7916tS2 = a;
                            int i7 = ((DT0) abstractC8292urA).e;
                            c7113qS0.R = c7916tS0;
                            c7113qS0.S = c0772Hk1;
                            c7113qS0.T = null;
                            c7113qS0.U = null;
                            c7113qS0.X = 2;
                            objF = c7916tS2.f(i7, c7113qS0);
                            if (objF == xu) {
                                return xu;
                            }
                            interfaceC0460Ek1 = c0772Hk1;
                            c7916tS1 = c7916tS0;
                            c3364cS0 = (C3364cS0) objF;
                            c7916tS0 = c7916tS1;
                            interfaceC0460Ek2 = interfaceC0460Ek1;
                        } else {
                            c3364cS0 = new C3364cS0(6, c6313nT0.c, listH, null, ft0, c6313nT0.b, abstractC8292urA, 8);
                            interfaceC0460Ek2 = c0772Hk1;
                        }
                    }
                }
            }
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            if (c3364cS0.a == 0) {
                u.b();
                c7916tS0.getClass();
                d();
            }
            return c3364cS0;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek1 = c0772Hk1;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(InterfaceC4174fU interfaceC4174fU) {
        C7380rS0 c7380rS0;
        C0772Hk1 c0772Hk1;
        if (interfaceC4174fU instanceof C7380rS0) {
            c7380rS0 = (C7380rS0) interfaceC4174fU;
            int i2 = c7380rS0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7380rS0.U = i2 - Integer.MIN_VALUE;
            } else {
                c7380rS0 = new C7380rS0(this, interfaceC4174fU);
            }
        } else {
            c7380rS0 = new C7380rS0(this, interfaceC4174fU);
        }
        Object obj = c7380rS0.S;
        XU xu = XU.O;
        int i3 = c7380rS0.U;
        if (i3 == 0) {
            Gg3.i(obj);
            C0772Hk1 c0772Hk2 = c;
            c7380rS0.R = c0772Hk2;
            c7380rS0.U = 1;
            if (c0772Hk2.d(c7380rS0, null) == xu) {
                return xu;
            }
            c0772Hk1 = c0772Hk2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0772Hk1 = c7380rS0.R;
            Gg3.i(obj);
        }
        try {
            return (C3632dS0) d.getValue();
        } finally {
            c0772Hk1.f(null);
        }
    }
}
